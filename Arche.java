package com.plusultra.quirk;

import java.util.List;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Ability archetypes. Each factory returns a ready-to-use {@link QuirkAbility.Action}, so a whole ability
 * is one line of parameters: how hard it hits, what it inflicts, its colour, sound and visual style.
 * Damage scales with the caster's level and talents through the {@code power} the manager passes in.
 */
public final class Arche {
    private Arche() {}

    /** Which client animation an archetype plays. Each archetype only understands the styles that make sense for it. */
    public enum Vis {
        SHOCK, BOLT, BLAST, FIRE, WIND, ICE, DUAL, SHADOW, FIELD, RAIN, ACID, SOUND, RIPPLE, DOME, SMASH, GATHER, TAPE, WHIP, LIGHT, CRUMBLE
    }

    /** A potion effect to inflict. */
    public record Eff(Holder<MobEffect> effect, int ticks, int amp) {}

    private static Eff e(Holder<MobEffect> m, int t, int a) { return new Eff(m, t, a); }
    public static Eff slow(int t, int a) { return e(MobEffects.MOVEMENT_SLOWDOWN, t, a); }
    public static Eff weak(int t, int a) { return e(MobEffects.WEAKNESS, t, a); }
    public static Eff wither(int t, int a) { return e(MobEffects.WITHER, t, a); }
    public static Eff poison(int t, int a) { return e(MobEffects.POISON, t, a); }
    public static Eff blind(int t, int a) { return e(MobEffects.BLINDNESS, t, a); }
    public static Eff nausea(int t, int a) { return e(MobEffects.CONFUSION, t, a); }
    public static Eff levit(int t, int a) { return e(MobEffects.LEVITATION, t, a); }
    public static Eff glow(int t, int a) { return e(MobEffects.GLOWING, t, a); }
    public static Eff strength(int t, int a) { return e(MobEffects.DAMAGE_BOOST, t, a); }
    public static Eff speed(int t, int a) { return e(MobEffects.MOVEMENT_SPEED, t, a); }
    public static Eff resist(int t, int a) { return e(MobEffects.DAMAGE_RESISTANCE, t, a); }
    public static Eff regen(int t, int a) { return e(MobEffects.REGENERATION, t, a); }
    public static Eff absorb(int t, int a) { return e(MobEffects.ABSORPTION, t, a); }
    public static Eff jump(int t, int a) { return e(MobEffects.JUMP, t, a); }
    public static Eff haste(int t, int a) { return e(MobEffects.DIG_SPEED, t, a); }
    public static Eff invis(int t, int a) { return e(MobEffects.INVISIBILITY, t, a); }

    // ------------------------------------------------------------------ helpers

    private static void apply(LivingEntity target, Eff[] effs) {
        for (Eff x : effs) Abilities.effect(target, x.effect(), x.ticks(), x.amp());
    }

    private static void snd(ServerPlayer p, Supplier<SoundEvent> sound) {
        if (sound != null) Abilities.sound(p, sound.get(), 1.0f);
    }

    private static Vec3 center(LivingEntity t) {
        return t.getBoundingBox().getCenter();
    }

    private static void hit(ServerPlayer p, LivingEntity t, double dmg, double power, Eff[] effs) {
        if (dmg > 0) Abilities.hurt(p, t, dmg * power);
        apply(t, effs);
    }

    private static LivingEntity nearest(ServerPlayer p, double range, double cos) {
        LivingEntity best = null;
        double bestDist = Double.MAX_VALUE;
        for (LivingEntity t : Abilities.cone(p, range, cos)) {
            double d = t.distanceToSqr(p);
            if (d < bestDist) {
                bestDist = d;
                best = t;
            }
        }
        return best;
    }

    private static Vec3 away(LivingEntity t, Vec3 from) {
        Vec3 a = t.position().subtract(from);
        return a.lengthSqr() < 1e-4 ? new Vec3(0, 0, 1) : a.normalize();
    }

    private static double segmentDistance(Vec3 a, Vec3 b, Vec3 p) {
        Vec3 ab = b.subtract(a);
        double l2 = ab.lengthSqr();
        if (l2 < 1e-6) return p.distanceTo(a);
        double t = Math.max(0, Math.min(1, p.subtract(a).dot(ab) / l2));
        return p.distanceTo(a.add(ab.scale(t)));
    }

    // ------------------------------------------------------------------ visuals

    /** Layers an imported My Hero Craft frame animation over the ability, chosen by its visual style. */
    private static void mhc(ServerPlayer p, Vis vis, Vec3 at, double size, int rgb) {
        String family;
        int count;
        int tint = 0xFFFFFF;
        switch (vis) {
            case BLAST -> { family = "bomb"; count = 3; }
            case BOLT -> { family = "thunder"; count = 3; tint = rgb; }
            case SHOCK -> { family = "punch"; count = 2; tint = rgb; }
            case FIRE, DUAL -> { family = "flame"; count = 4; }
            case WIND -> { family = "zangeki"; count = 2; }
            case SHADOW -> { family = "gas"; count = 5; }
            case ACID -> { family = "smoke"; count = 4; tint = rgb; }
            case SOUND, RIPPLE -> { family = "voice"; count = 2; }
            case RAIN -> { family = "hibana"; count = 6; }
            case CRUMBLE -> { family = "hokai"; count = 6; tint = rgb; }
            case ICE, FIELD, DOME, GATHER, LIGHT -> { family = "light"; count = 4; tint = rgb; }
            case TAPE, WHIP -> { return; }
            default -> { family = "punch"; count = 1; tint = rgb; }
        }
        Fx.play(FxType.MHC_FX).a(at).f((float) Math.max(1.0, size)).m(Mhc.id(family)).n(count).rgb(tint).send(p);
    }

    private static void novaFx(ServerPlayer p, Vis vis, Vec3 c, double radius, int rgb, List<LivingEntity> hits) {
        float r = (float) radius;
        mhc(p, vis, c.add(0, 1, 0), Math.max(1.5, Math.min(5.0, radius * 0.5)), rgb);
        switch (vis) {
            case BLAST -> Fx.play(FxType.MHA_EXPLOSION).a(c).f(Math.min(r, 6f)).rgb(rgb).send(Abilities.level(p), c);
            case BOLT -> Fx.play(FxType.LIGHTNING_BURST).a(c.add(0, 1, 0)).f(r * 0.4f).rgb(rgb).n(8).send(p);
            case SHADOW -> Fx.play(FxType.SHADOW_ERUPT).a(c).f(r).rgb(rgb).send(p);
            case FIELD -> Fx.play(FxType.GRAVITY_FIELD).a(c.add(0, 1, 0)).f(r).rgb(rgb).targets(hits).send(p);
            case RAIN -> Fx.play(FxType.METEORS).a(c).f(r).rgb(rgb).send(p);
            case ACID -> Fx.play(FxType.ACID_POOL).a(c).f(r).rgb(rgb).n(60).m(0).send(p);
            case RIPPLE, SOUND -> Fx.play(FxType.RIPPLE).a(c).f(r).rgb(rgb).n(2).m(1).send(p);
            case DOME -> Fx.play(FxType.DOME).a(c).f(r).rgb(rgb).n(50).send(p);
            case DUAL -> Fx.play(FxType.DUAL_NOVA).a(c).f(r).send(p);
            case GATHER -> Fx.play(FxType.GATHER).a(c.add(0, 1, 0)).f(r * 0.5f).rgb(rgb).n(8).send(p);
            default -> {
                Fx.play(FxType.SHARDS).a(c.add(0, 1, 0)).f(r * 0.25f).rgb(rgb).send(p);
                Fx.play(FxType.RING_BURST).a(c).f(r).rgb(rgb).n(8).send(p);
            }
        }
    }

    private static void coneFx(ServerPlayer p, Vis vis, double range, int rgb) {
        Vec3 look = p.getLookAngle();
        Vec3 eye = p.getEyePosition();
        mhc(p, vis, eye.add(look.scale(range * 0.55)), 2.0, rgb);
        switch (vis) {
            case FIRE -> Fx.play(FxType.FLAME_JET).src(p).a(eye).b(look).f((float) range).rgb(rgb).m(0).send(p);
            case WIND -> Fx.play(FxType.FLAME_JET).src(p).a(eye).b(look).f((float) range).rgb(rgb).m(1).send(p);
            case ICE -> Fx.play(FxType.ICE_WAVE).a(p.position()).b(Abilities.flat(look)).f((float) range).rgb(rgb).send(p);
            case SOUND -> Fx.play(FxType.SOUND_WAVE).src(p).a(eye).b(look).f((float) range).rgb(rgb).n(8).send(p);
            case SHADOW -> Fx.play(FxType.SHADOW_ARM).src(p).a(eye.add(look.scale(range * 0.6))).rgb(rgb).n(7).send(p);
            case WHIP, TAPE -> Fx.play(FxType.STRAND).src(p).a(eye.add(look.scale(range * 0.8))).rgb(rgb).n(6)
                    .m(vis == Vis.TAPE ? 0 : 1).send(p);
            default -> Fx.play(FxType.SMASH).src(p).a(eye.add(look.scale(Math.min(range, 4.0) * 0.7))).b(look)
                    .rgb(rgb).f(1.2f).send(p);
        }
    }

    private static void projFx(ServerPlayer p, Vis vis, Vec3 from, Vec3 to, LivingEntity target, int rgb) {
        mhc(p, vis == Vis.BOLT || vis == Vis.LIGHT ? Vis.RAIN : vis, to, 1.3, rgb);
        switch (vis) {
            case TAPE, WHIP -> {
                int style = vis == Vis.TAPE ? 0 : 1;
                if (target != null) Fx.play(FxType.STRAND).src(p).targets(List.of(target)).rgb(rgb).n(8).m(style).send(p);
                else Fx.play(FxType.STRAND).src(p).a(to).rgb(rgb).n(6).m(style).send(p);
            }
            case ACID -> Fx.play(FxType.PROJECTILE).a(from).b(to).rgb(rgb).m(1).send(p);
            case LIGHT -> Fx.play(FxType.PROJECTILE).a(from).b(to).rgb(rgb).m(2).n(2).send(p);
            default -> Fx.play(FxType.PROJECTILE).a(from).b(to).rgb(rgb).m(0).send(p);
        }
    }

    // ------------------------------------------------------------------ archetypes

    /** Hits the nearest target in front of you with a travelling projectile (or a strand, for tape and whip styles). */
    public static QuirkAbility.Action proj(Vis vis, double range, double dmg, int rgb, Supplier<SoundEvent> sound,
                                           double knock, Eff... effs) {
        return (p, power) -> {
            LivingEntity t = nearest(p, range, 0.95);
            Vec3 from = p.getEyePosition().add(0, -0.3, 0);
            Vec3 to = t != null ? center(t) : p.pick(range, 1.0f, false).getLocation();
            projFx(p, vis, from, to, t, rgb);
            if (t != null) {
                hit(p, t, dmg, power, effs);
                if (knock > 0) Abilities.shove(t, Abilities.flat(p.getLookAngle()), knock, 0.25);
            }
            snd(p, sound);
        };
    }

    /** Everything in a cone in front of you. */
    public static QuirkAbility.Action cone(Vis vis, double range, double dmg, int rgb, Supplier<SoundEvent> sound,
                                           double knock, Eff... effs) {
        return (p, power) -> {
            Vec3 look = p.getLookAngle();
            for (LivingEntity t : Abilities.cone(p, range, 0.7)) {
                hit(p, t, dmg, power, effs);
                if (knock > 0) Abilities.shove(t, Abilities.flat(look), knock, 0.3);
            }
            coneFx(p, vis, range, rgb);
            snd(p, sound);
        };
    }

    /** Everything around you. */
    public static QuirkAbility.Action nova(Vis vis, double radius, double dmg, int rgb, Supplier<SoundEvent> sound,
                                           double knock, Eff... effs) {
        return (p, power) -> {
            Vec3 c = p.position();
            List<LivingEntity> hits = Abilities.around(p, c, radius);
            for (LivingEntity t : hits) {
                hit(p, t, dmg, power, effs);
                if (knock > 0) Abilities.shove(t, away(t, c), knock, 0.4);
            }
            novaFx(p, vis, c, radius, rgb, hits);
            snd(p, sound);
        };
    }

    /** A heavy melee punch with the full smash animation. */
    public static QuirkAbility.Action punch(double dmg, int rgb, Supplier<SoundEvent> sound, double knock, Eff... effs) {
        return (p, power) -> {
            Vec3 look = p.getLookAngle();
            Vec3 impact = p.getEyePosition().add(look.scale(2.6));
            for (LivingEntity t : Abilities.cone(p, 4.8, 0.6)) {
                hit(p, t, dmg, power, effs);
                Abilities.shove(t, Abilities.flat(look), knock, 0.45);
                impact = center(t);
            }
            Fx.play(FxType.SMASH).src(p).a(impact).b(look).rgb(rgb).f(1.0f + (float) Math.min(1.0, dmg / 30.0)).send(p);
            snd(p, sound);
        };
    }

    /** Dash forward, hitting everything you pass through. */
    public static QuirkAbility.Action dash(double speed, double dmg, int rgb, Supplier<SoundEvent> sound, Eff... effs) {
        return (p, power) -> {
            Vec3 look = p.getLookAngle();
            for (LivingEntity t : Abilities.cone(p, 5.5, 0.6)) {
                hit(p, t, dmg, power, effs);
                Abilities.shove(t, Abilities.flat(look), 1.2, 0.3);
            }
            Abilities.dash(p, speed, 0.15);
            Fx.play(FxType.SPEED_TRAIL).src(p).rgb(rgb).n(12).send(p);
            Fx.play(FxType.RING_BURST).a(p.position()).f(2f).rgb(rgb).n(6).send(p);
            snd(p, sound);
        };
    }

    /** Leap into the air, then slam down and hit everything around the landing spot. */
    public static QuirkAbility.Action slam(double lift, double dmg, double radius, int rgb, Supplier<SoundEvent> sound) {
        return (p, power) -> {
            Vec3 look = p.getLookAngle();
            p.setDeltaMovement(look.x * 0.8, lift, look.z * 0.8);
            p.hurtMarked = true;
            p.fallDistance = 0;
            Abilities.effect(p, MobEffects.SLOW_FALLING, 40, 0);
            Fx.play(FxType.LEAP).src(p).rgb(rgb).send(p);
            Scheduler.schedule(14, () -> {
                if (p.isRemoved() || !p.isAlive()) return;
                Vec3 c = p.position();
                List<LivingEntity> hits = Abilities.around(p, c, radius);
                for (LivingEntity t : hits) {
                    hit(p, t, dmg, power, new Eff[0]);
                    Abilities.shove(t, away(t, c), 1.4, 0.5);
                }
                novaFx(p, Vis.SHOCK, c, radius, rgb, hits);
                snd(p, sound);
            });
        };
    }

    /** Power up yourself. */
    public static QuirkAbility.Action buff(int rgb, int aura, Supplier<SoundEvent> sound, Eff... effs) {
        return (p, power) -> {
            apply(p, effs);
            Fx.play(FxType.RING_BURST).a(p.position()).f(2f).rgb(rgb).n(6).send(p);
            if (aura > 0) Fx.startAura(p, aura);
            snd(p, sound);
        };
    }

    /** Heal yourself. */
    public static QuirkAbility.Action heal(double amount, int rgb, Supplier<SoundEvent> sound, Eff... effs) {
        return (p, power) -> {
            p.heal((float) (amount * power));
            apply(p, effs);
            Fx.play(FxType.GATHER).a(p.position().add(0, 1, 0)).f(2f).rgb(rgb).n(8).send(p);
            Fx.play(FxType.RING_BURST).a(p.position()).f(2f).rgb(rgb).n(6).send(p);
            snd(p, sound);
        };
    }

    /** Drag everything nearby toward you with strands. */
    public static QuirkAbility.Action pull(Vis vis, double radius, double dmg, int rgb, Supplier<SoundEvent> sound,
                                           Eff... effs) {
        return (p, power) -> {
            List<LivingEntity> hits = Abilities.around(p, p.position(), radius);
            for (LivingEntity t : hits) {
                hit(p, t, dmg, power, effs);
                Abilities.shove(t, away(t, p.position()).scale(-1), 1.1, 0.25);
            }
            Fx.play(FxType.STRAND).src(p).targets(hits).rgb(rgb).n(14).m(vis == Vis.TAPE ? 0 : 2).send(p);
            snd(p, sound);
        };
    }

    /** Afflict every enemy in an area without damaging them. */
    public static QuirkAbility.Action field(Vis vis, double radius, int rgb, Supplier<SoundEvent> sound, Eff... effs) {
        return (p, power) -> {
            Vec3 c = p.position();
            List<LivingEntity> hits = Abilities.around(p, c, radius);
            for (LivingEntity t : hits) apply(t, effs);
            novaFx(p, vis, c, radius, rgb, hits);
            snd(p, sound);
        };
    }

    /** Teleport forward. */
    public static QuirkAbility.Action blink(double dist, int rgb, Supplier<SoundEvent> sound, Eff... selfEffs) {
        return (p, power) -> {
            Vec3 look = p.getLookAngle();
            Vec3 end = p.pick(dist, 1.0f, false).getLocation().subtract(look.scale(0.7));
            Fx.play(FxType.SHIMMER).src(p).rgb(rgb).n(14).send(p);
            p.connection.teleport(end.x, end.y - p.getEyeHeight(), end.z, p.getYRot(), p.getXRot());
            p.fallDistance = 0;
            apply(p, selfEffs);
            Fx.play(FxType.RING_BURST).a(end).f(2f).rgb(rgb).n(6).send(Abilities.level(p), end);
            snd(p, sound);
        };
    }

    /** A piercing beam: hits everything along a line. */
    public static QuirkAbility.Action beam(double range, double dmg, int rgb, Supplier<SoundEvent> sound, Eff... effs) {
        return (p, power) -> {
            Vec3 from = p.getEyePosition();
            Vec3 to = from.add(p.getLookAngle().scale(range));
            AABB box = new AABB(from, to).inflate(1.5);
            for (LivingEntity t : p.level().getEntitiesOfClass(LivingEntity.class, box, x -> Abilities.canHit(p, x))) {
                if (segmentDistance(from, to, center(t)) <= 1.2) hit(p, t, dmg, power, effs);
            }
            Vec3 end = p.pick(range, 1.0f, false).getLocation();
            Fx.play(FxType.PROJECTILE).a(from.add(0, -0.3, 0)).b(end).rgb(rgb).m(0).n(3).send(p);
            mhc(p, Vis.BOLT, end, 1.5, rgb);
            snd(p, sound);
        };
    }

    /** Remember where you are standing (the Time Quirk's Temporal Anchor). */
    public static QuirkAbility.Action mark(int rgb, Supplier<SoundEvent> sound) {
        return (p, power) -> {
            PlayerData d = PlayerData.get(p);
            d.hasMark = true;
            d.markX = p.getX();
            d.markY = p.getY();
            d.markZ = p.getZ();
            d.markDim = p.level().dimension().location().toString();
            Fx.play(FxType.DOME).a(p.position()).f(2.5f).rgb(rgb).n(40).send(p);
            snd(p, sound);
        };
    }

    /** Return to your Temporal Anchor and recover some health. */
    public static QuirkAbility.Action recall(double healAmount, int rgb, Supplier<SoundEvent> sound) {
        return (p, power) -> {
            PlayerData d = PlayerData.get(p);
            if (!d.hasMark || !d.markDim.equals(p.level().dimension().location().toString())) {
                p.displayClientMessage(net.minecraft.network.chat.Component.literal(
                        "No Temporal Anchor set in this dimension."), true);
                return;
            }
            Fx.play(FxType.SHIMMER).src(p).rgb(rgb).n(14).send(p);
            p.connection.teleport(d.markX, d.markY, d.markZ, p.getYRot(), p.getXRot());
            p.fallDistance = 0;
            p.heal((float) (healAmount * power));
            d.hasMark = false;
            Fx.play(FxType.RING_BURST).a(new Vec3(d.markX, d.markY, d.markZ)).f(3f).rgb(rgb).n(8)
                    .send(Abilities.level(p), p.position());
            snd(p, sound);
        };
    }
}
