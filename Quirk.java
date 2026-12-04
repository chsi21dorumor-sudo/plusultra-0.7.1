package com.plusultra.quirk;

import static com.plusultra.quirk.Arche.*;

import com.plusultra.config.PUConfig;
import com.plusultra.core.ModSounds;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.RandomSource;

/**
 * The Quirks a player can awaken. Each has 9 abilities in 3 pages of 3 (keys Z/X/C, page key R).
 * The third ability of every page is a "Plus Ultra" move: stronger, costlier, longer cooldown.
 * Abilities 4-9 of every Quirk are built from the archetypes in {@link Arche}.
 */
public enum Quirk {
    ONE_FOR_ALL("one_for_all", 0x7CFC00,
            new QuirkAbility("smash", 20, 30, Abilities::smash),
            new QuirkAbility("delaware_leap", 15, 60, Abilities::delawareLeap),
            new QuirkAbility("full_cowl", 60, 1200, Abilities::fullCowl),
            new QuirkAbility("manchester_smash", 28, 90, slam(1.3, 14, 4.5, 0x7CFC00, ModSounds.HEAVYPUNCH)),
            new QuirkAbility("st_louis_smash", 24, 70, dash(1.8, 10, 0x7CFC00, ModSounds.DASH)),
            new QuirkAbility("detroit_smash", 50, 600, punch(24, 0x7CFC00, ModSounds.HEAVYPUNCH, 3.2)),
            new QuirkAbility("blackwhip", 22, 80, proj(Vis.WHIP, 14, 6, 0x2C2C54, ModSounds.MUCHI, 1.0, slow(40, 1))),
            new QuirkAbility("delaware_smash", 26, 90, cone(Vis.WIND, 9, 7, 0xFFFFFF, ModSounds.TORNADO, 1.6)),
            new QuirkAbility("one_for_all_full_power", 85, 1800, nova(Vis.BOLT, 9, 26, 0x7CFC00, ModSounds.LIGHTNING_STRIKE, 2.5))),

    HALF_COLD_HALF_HOT("half_cold_half_hot", 0x7FDBFF,
            new QuirkAbility("flame_burst", 18, 40, Abilities::flameBurst),
            new QuirkAbility("ice_burst", 18, 40, Abilities::iceBurst),
            new QuirkAbility("flashfreeze_heatwave", 70, 1400, Abilities::flashfreezeHeatwave),
            new QuirkAbility("ice_wall", 24, 90, cone(Vis.ICE, 8, 4, 0x9FE8FF, ModSounds.ICE, 0.4, slow(80, 3))),
            new QuirkAbility("flare_burst", 24, 80, nova(Vis.BLAST, 4, 10, 0xFF5A1F, ModSounds.FIRE, 1.2)),
            new QuirkAbility("heaven_piercing_ice", 55, 700, beam(20, 18, 0x9FE8FF, ModSounds.ICE2, slow(100, 3))),
            new QuirkAbility("hellfire_dash", 26, 80, dash(1.8, 8, 0xFF5A1F, ModSounds.FIRE)),
            new QuirkAbility("glacier_trap", 32, 220, field(Vis.DOME, 7, 0x9FE8FF, ModSounds.FREEZE, slow(120, 4), weak(120, 1))),
            new QuirkAbility("twin_nova", 85, 1700, nova(Vis.DUAL, 11, 18, 0xFFFFFF, ModSounds.ICE2, 2.0, slow(80, 2)))),

    EXPLOSION("explosion", 0xFF8C1A,
            new QuirkAbility("blast", 15, 25, Abilities::blast),
            new QuirkAbility("blast_propulsion", 15, 50, Abilities::blastPropulsion),
            new QuirkAbility("howitzer_impact", 65, 1300, Abilities::howitzerImpact),
            new QuirkAbility("stun_grenade", 22, 90, nova(Vis.BLAST, 3.5, 7, 0xFFE08A, ModSounds.FLASHBANG_RING, 1.0, blind(60, 0), slow(40, 1))),
            new QuirkAbility("ap_shot", 30, 120, beam(18, 12, 0xFF8C1A, ModSounds.LASER)),
            new QuirkAbility("super_blast", 55, 650, nova(Vis.BLAST, 6, 18, 0xFF8C1A, ModSounds.HEAVYPUNCH, 2.2)),
            new QuirkAbility("blast_rush", 26, 90, dash(2.0, 9, 0xFF8C1A, ModSounds.DASH)),
            new QuirkAbility("cluster_bombs", 40, 260, nova(Vis.RAIN, 8, 8, 0xFF8C1A, ModSounds.ROCK, 1.0)),
            new QuirkAbility("gigantic_nuke", 90, 1900, nova(Vis.BLAST, 7, 28, 0xFF8C1A, ModSounds.HEAVYPUNCH, 3.0, blind(40, 0)))),

    HARDENING("hardening", 0xC0392B,
            new QuirkAbility("harden", 20, 300, Abilities::harden),
            new QuirkAbility("red_riot_punch", 15, 30, Abilities::redRiotPunch),
            new QuirkAbility("unbreakable", 60, 1500, Abilities::unbreakable),
            new QuirkAbility("hardening_dash", 24, 80, dash(1.5, 8, 0xC0392B, ModSounds.HEARDENING, resist(40, 1))),
            new QuirkAbility("spike_burst", 28, 100, nova(Vis.SHOCK, 5, 9, 0xC0392B, ModSounds.KINZOKU1, 1.5)),
            new QuirkAbility("unbreakable_charge", 50, 600, dash(2.2, 18, 0xC0392B, ModSounds.HEAVYPUNCH, resist(100, 2))),
            new QuirkAbility("stone_fist", 22, 60, punch(15, 0xC0392B, ModSounds.PUNCH, 1.8)),
            new QuirkAbility("iron_will", 30, 400, heal(8, 0xC0392B, ModSounds.HEARDENING, regen(100, 1), absorb(200, 1))),
            new QuirkAbility("absolute_hardness", 85, 1800, buff(0xC0392B, 300, ModSounds.KINZOKU1, resist(300, 3), strength(300, 1), absorb(300, 3)))),

    ZERO_GRAVITY("zero_gravity", 0xFFB6C1,
            new QuirkAbility("float", 20, 80, Abilities::floatTargets),
            new QuirkAbility("weightless", 15, 100, Abilities::weightless),
            new QuirkAbility("meteor_shower", 65, 1400, Abilities::meteorShower),
            new QuirkAbility("gravity_slam", 28, 100, slam(1.0, 10, 5, 0xFFB6C1, ModSounds.ROCK)),
            new QuirkAbility("zero_barrier", 30, 200, field(Vis.DOME, 6, 0xFFB6C1, ModSounds.EFFECT, levit(60, 0), slow(40, 1))),
            new QuirkAbility("gravity_release", 55, 700, nova(Vis.FIELD, 8, 12, 0xFFB6C1, ModSounds.EFFECT, 0.5, levit(100, 1))),
            new QuirkAbility("comet_homing", 24, 80, proj(Vis.BOLT, 18, 9, 0xFFB6C1, ModSounds.EFFECT, 0.8, levit(40, 0))),
            new QuirkAbility("nebula_pull", 30, 150, pull(Vis.TAPE, 9, 4, 0xFFB6C1, ModSounds.EFFECT, slow(40, 2))),
            new QuirkAbility("ultimate_gravity", 85, 1800, nova(Vis.RAIN, 10, 14, 0xFFB6C1, ModSounds.ROCK, 1.5))),

    ENGINE("engine", 0x3498DB,
            new QuirkAbility("recipro_burst", 20, 200, Abilities::reciproBurst),
            new QuirkAbility("engine_kick", 15, 40, Abilities::engineKick),
            new QuirkAbility("recipro_extend", 60, 1300, Abilities::reciproExtend),
            new QuirkAbility("overdrive_kick", 24, 70, dash(2.0, 9, 0x3498DB, ModSounds.HEAVYSWING)),
            new QuirkAbility("exhaust_burst", 24, 90, nova(Vis.SHOCK, 4, 7, 0x3498DB, ModSounds.DASH, 1.5)),
            new QuirkAbility("recipro_turbo", 55, 700, buff(0x3498DB, 200, ModSounds.DASH, speed(200, 4), strength(200, 1))),
            new QuirkAbility("engine_slam", 28, 100, slam(1.2, 11, 4, 0x3498DB, ModSounds.HEAVYPUNCH)),
            new QuirkAbility("lightning_sprint", 22, 100, dash(2.5, 7, 0x3498DB, ModSounds.DASH, speed(60, 3))),
            new QuirkAbility("full_throttle", 85, 1800, nova(Vis.BOLT, 8, 20, 0x3498DB, ModSounds.LIGHTNING_STRIKE, 2.0))),

    CREATION("creation", 0xE67E22,
            new QuirkAbility("forge_shield", 20, 300, MoreAbilities::forgeShield),
            new QuirkAbility("creation_cannon", 18, 50, MoreAbilities::creationCannon),
            new QuirkAbility("iron_guardians", 65, 1500, MoreAbilities::ironGuardians),
            new QuirkAbility("weapon_forge", 22, 70, proj(Vis.BOLT, 20, 8, 0xE67E22, ModSounds.KINZOKU1, 0.5)),
            new QuirkAbility("iron_wall", 28, 200, field(Vis.DOME, 5, 0xE67E22, ModSounds.KINZOKU1, slow(80, 3))),
            new QuirkAbility("giant_hammer", 55, 650, punch(24, 0xE67E22, ModSounds.HAMMER, 3.0)),
            new QuirkAbility("net_launcher", 26, 120, pull(Vis.TAPE, 10, 3, 0xE67E22, ModSounds.MUCHI_SWING, slow(60, 3))),
            new QuirkAbility("creation_barrage", 30, 140, cone(Vis.SHOCK, 12, 9, 0xE67E22, ModSounds.MACHINEGUN, 0.5)),
            new QuirkAbility("cannon_array", 90, 1900, nova(Vis.BLAST, 6, 22, 0xE67E22, ModSounds.LASER, 2.0))),

    INVISIBILITY("invisibility", 0xB0D0E8,
            new QuirkAbility("vanish", 20, 260, MoreAbilities::vanish),
            new QuirkAbility("light_bend_strike", 18, 80, MoreAbilities::lightBendStrike),
            new QuirkAbility("mirage", 60, 1400, MoreAbilities::mirage),
            new QuirkAbility("light_refract", 22, 80, proj(Vis.LIGHT, 16, 7, 0xB0D0E8, ModSounds.GLASS, 0.5, blind(40, 0))),
            new QuirkAbility("invisible_strike", 26, 100, dash(1.8, 10, 0xB0D0E8, ModSounds.SWING, invis(60, 0))),
            new QuirkAbility("total_blackout", 55, 700, field(Vis.DOME, 9, 0xB0D0E8, ModSounds.GLASS, blind(120, 0), slow(80, 1))),
            new QuirkAbility("mirror_image", 30, 300, buff(0xB0D0E8, 100, ModSounds.EFFECT, speed(100, 2), invis(100, 0))),
            new QuirkAbility("refraction_beam", 30, 150, beam(20, 12, 0xB0D0E8, ModSounds.LASER, blind(60, 0))),
            new QuirkAbility("phantom_assault", 80, 1600, dash(2.8, 20, 0xB0D0E8, ModSounds.SWING, invis(80, 0)))),

    FIERCE_WINGS("fierce_wings", 0xD9382A,
            new QuirkAbility("wind_gale", 15, 60, MoreAbilities::windGale),
            new QuirkAbility("feather_barrage", 20, 70, MoreAbilities::featherBarrage),
            new QuirkAbility("soar", 60, 1300, MoreAbilities::soar),
            new QuirkAbility("feather_slash", 20, 60, cone(Vis.WIND, 8, 8, 0xD9382A, ModSounds.WING, 1.0)),
            new QuirkAbility("dive_bomb", 28, 100, slam(1.6, 13, 4, 0xD9382A, ModSounds.WING)),
            new QuirkAbility("hawk_storm", 55, 700, nova(Vis.WIND, 9, 16, 0xD9382A, ModSounds.TORNADO, 2.0)),
            new QuirkAbility("wing_dash", 22, 80, dash(2.2, 9, 0xD9382A, ModSounds.WING)),
            new QuirkAbility("crimson_wave", 30, 140, cone(Vis.WIND, 12, 9, 0xD9382A, ModSounds.TORNADO, 1.0)),
            new QuirkAbility("fierce_tempest", 85, 1800, nova(Vis.RAIN, 10, 20, 0xD9382A, ModSounds.TORNADO, 2.0))),

    DARK_SHADOW("dark_shadow", 0x2C2C54,
            new QuirkAbility("shadow_jab", 15, 30, MoreAbilities::shadowJab),
            new QuirkAbility("shadow_veil", 20, 320, MoreAbilities::shadowVeil),
            new QuirkAbility("rampage", 65, 1500, MoreAbilities::rampage),
            new QuirkAbility("black_abyss", 30, 200, nova(Vis.SHADOW, 6, 10, 0x2C2C54, ModSounds.DECAY, 1.0, blind(60, 0))),
            new QuirkAbility("shadow_fang", 22, 70, proj(Vis.BOLT, 12, 9, 0x2C2C54, ModSounds.BITE, 0.5, wither(60, 0))),
            new QuirkAbility("dark_dominion", 55, 700, field(Vis.SHADOW, 10, 0x2C2C54, ModSounds.DECAY, blind(100, 0), weak(120, 1), slow(80, 2))),
            new QuirkAbility("tendril_whip", 22, 70, proj(Vis.WHIP, 14, 9, 0x2C2C54, ModSounds.MUCHI, 1.0, wither(40, 0))),
            new QuirkAbility("devour", 30, 160, pull(Vis.WHIP, 8, 7, 0x2C2C54, ModSounds.BITE_STRONG, weak(80, 1))),
            new QuirkAbility("shadow_tsunami", 85, 1800, nova(Vis.SHADOW, 11, 20, 0x2C2C54, ModSounds.BLOOD_1, 2.0, wither(100, 1)))),

    BLACK_WHIP("black_whip", 0x4A235A,
            new QuirkAbility("lash", 15, 35, MoreAbilities::lash),
            new QuirkAbility("tether_swing", 12, 50, MoreAbilities::tetherSwing),
            new QuirkAbility("constrict", 60, 1300, MoreAbilities::constrict),
            new QuirkAbility("whip_flurry", 22, 60, cone(Vis.WHIP, 7, 9, 0x4A235A, ModSounds.MUCHI_SWING, 1.0)),
            new QuirkAbility("snare_pull", 28, 140, pull(Vis.WHIP, 10, 5, 0x4A235A, ModSounds.MUCHI, slow(60, 3))),
            new QuirkAbility("whip_storm", 55, 700, nova(Vis.SHADOW, 8, 14, 0x4A235A, ModSounds.WHIP, 1.5, slow(60, 2))),
            new QuirkAbility("whip_dash", 22, 80, dash(2.0, 9, 0x4A235A, ModSounds.MUCHI_SWING)),
            new QuirkAbility("lasso_beam", 28, 120, beam(16, 11, 0x4A235A, ModSounds.WHIP, slow(40, 2))),
            new QuirkAbility("black_whip_annihilation", 85, 1800, pull(Vis.WHIP, 12, 16, 0x4A235A, ModSounds.WHIP, slow(120, 5), weak(120, 1)))),

    ACID("acid", 0xA6E22E,
            new QuirkAbility("acid_spit", 15, 35, MoreAbilities::acidSpit),
            new QuirkAbility("acid_pool", 22, 200, MoreAbilities::acidPool),
            new QuirkAbility("acid_flood", 65, 1500, MoreAbilities::acidFlood),
            new QuirkAbility("corrosive_beam", 24, 90, beam(14, 10, 0xA6E22E, ModSounds.WATER, poison(60, 1))),
            new QuirkAbility("acid_rain", 40, 260, nova(Vis.ACID, 7, 6, 0xA6E22E, ModSounds.WATER, 0.5, poison(80, 1))),
            new QuirkAbility("acid_armor", 55, 700, buff(0xA6E22E, 300, ModSounds.WATER, resist(300, 2), absorb(300, 2))),
            new QuirkAbility("acid_dash", 22, 90, dash(1.8, 8, 0xA6E22E, ModSounds.WATER, poison(60, 0))),
            new QuirkAbility("melt_pull", 26, 140, pull(Vis.TAPE, 9, 5, 0xA6E22E, ModSounds.WATER, poison(60, 1))),
            new QuirkAbility("acid_nova", 85, 1800, nova(Vis.ACID, 10, 18, 0xA6E22E, ModSounds.WATER, 1.5, poison(100, 2), weak(100, 1)))),

    EARPHONE_JACK("earphone_jack", 0xFF69B4,
            new QuirkAbility("heartbeat_pulse", 18, 45, MoreAbilities::heartbeatPulse),
            new QuirkAbility("sound_sense", 15, 400, MoreAbilities::soundSense),
            new QuirkAbility("heartbeat_fuzz", 65, 1400, MoreAbilities::heartbeatFuzz),
            new QuirkAbility("sonic_jab", 22, 60, cone(Vis.SOUND, 6, 8, 0xFF69B4, ModSounds.ONPA, 1.0)),
            new QuirkAbility("bass_beam", 28, 100, beam(16, 11, 0xFF69B4, ModSounds.ONPA, nausea(60, 0))),
            new QuirkAbility("sound_barrier", 55, 700, buff(0xFF69B4, 200, ModSounds.ONPA, resist(200, 2), absorb(200, 2))),
            new QuirkAbility("resonance_wave", 30, 140, nova(Vis.SOUND, 7, 8, 0xFF69B4, ModSounds.ONPA, 1.5, nausea(80, 0))),
            new QuirkAbility("echo_slash", 24, 90, dash(1.8, 9, 0xFF69B4, ModSounds.ONPA)),
            new QuirkAbility("apocalypse_bass", 85, 1800, nova(Vis.RIPPLE, 11, 20, 0xFF69B4, ModSounds.ONPA, 2.5, nausea(120, 1), weak(100, 1)))),

    TAPE("tape", 0xD0D0D0,
            new QuirkAbility("tape_shot", 15, 40, MoreAbilities::tapeShot),
            new QuirkAbility("tape_swing", 12, 50, MoreAbilities::tapeSwing),
            new QuirkAbility("tape_cocoon", 60, 1400, MoreAbilities::tapeCocoon),
            new QuirkAbility("tape_barrage", 24, 90, cone(Vis.TAPE, 9, 6, 0xD0D0D0, ModSounds.HAJIKU, 0.5, slow(40, 2))),
            new QuirkAbility("sticky_trap", 28, 180, field(Vis.DOME, 6, 0xD0D0D0, ModSounds.MUCHI_SWING, slow(100, 4))),
            new QuirkAbility("tape_bind", 55, 700, pull(Vis.TAPE, 11, 8, 0xD0D0D0, ModSounds.MUCHI_SWING, slow(120, 5), weak(100, 1))),
            new QuirkAbility("tape_dash", 20, 80, dash(2.0, 7, 0xD0D0D0, ModSounds.DASH)),
            new QuirkAbility("tape_lasso", 26, 100, proj(Vis.TAPE, 16, 7, 0xD0D0D0, ModSounds.HAJIKU, 0.5, slow(60, 3))),
            new QuirkAbility("tape_fortress", 80, 1700, buff(0xD0D0D0, 300, ModSounds.MUCHI_SWING, resist(300, 3), absorb(300, 3)))),

    FA_JIN("fa_jin", 0xD35400,
            new QuirkAbility("kinetic_store", 18, 200, buff(0xD35400, 200, ModSounds.CHARGE, resist(200, 1), strength(200, 1))),
            new QuirkAbility("palm_strike", 15, 35, punch(10, 0xD35400, ModSounds.PUNCH, 2.0)),
            new QuirkAbility("release_burst", 50, 600, nova(Vis.SHOCK, 7, 18, 0xD35400, ModSounds.HEAVYPUNCH, 3.0)),
            new QuirkAbility("rebound", 22, 100, nova(Vis.SHOCK, 4.5, 8, 0xD35400, ModSounds.PUNCH, 2.5)),
            new QuirkAbility("shock_step", 20, 70, dash(2.0, 9, 0xD35400, ModSounds.DASH)),
            new QuirkAbility("resonant_quake", 50, 700, slam(1.4, 18, 6, 0xD35400, ModSounds.HEAVYPUNCH)),
            new QuirkAbility("fa_jin_barrage", 28, 120, cone(Vis.SHOCK, 6, 12, 0xD35400, ModSounds.PUNCH, 2.0)),
            new QuirkAbility("kinetic_overflow", 32, 300, buff(0xD35400, 150, ModSounds.CHARGE, strength(150, 2), speed(150, 2))),
            new QuirkAbility("full_power_release", 85, 1800, nova(Vis.BLAST, 8, 30, 0xD35400, ModSounds.HEAVYPUNCH, 3.5))),

    ALL_FOR_ONE("all_for_one", 0x8E44AD,
            new QuirkAbility("air_cannon", 20, 50, cone(Vis.WIND, 10, 9, 0x8E44AD, ModSounds.TORNADO, 2.0)),
            new QuirkAbility("magnetism", 24, 120, pull(Vis.WHIP, 10, 4, 0x8E44AD, ModSounds.CHARGE, slow(40, 2))),
            new QuirkAbility("shock_absorb", 50, 600, buff(0x8E44AD, 200, ModSounds.KINZOKU1, resist(200, 3), absorb(200, 3))),
            new QuirkAbility("bounce", 22, 80, slam(1.5, 10, 4.5, 0x8E44AD, ModSounds.DASH)),
            new QuirkAbility("quirk_steal", 30, 300, nova(Vis.GATHER, 8, 6, 0x8E44AD, ModSounds.DECAY, 0.5, weak(120, 2), slow(80, 1))),
            new QuirkAbility("decay_touch", 55, 700, proj(Vis.BOLT, 10, 20, 0x8E44AD, ModSounds.DECAY, 1.0, wither(120, 2))),
            new QuirkAbility("pierce_tendrils", 26, 100, proj(Vis.WHIP, 14, 10, 0x8E44AD, ModSounds.MUCHI, 1.0, wither(60, 0))),
            new QuirkAbility("dark_aura", 30, 300, buff(0x8E44AD, 250, ModSounds.DECAY, strength(250, 2), resist(250, 1))),
            new QuirkAbility("all_for_one_apocalypse", 90, 1900, nova(Vis.SHADOW, 11, 28, 0x8E44AD, ModSounds.BLOOD_1, 3.0, wither(100, 1), weak(100, 1)))),

    GEARSHIFT("gearshift", 0x1ABC9C,
            new QuirkAbility("gear_up", 20, 200, buff(0x1ABC9C, 150, ModSounds.DASH, speed(150, 2), jump(150, 1))),
            new QuirkAbility("gear_kick", 18, 50, dash(1.8, 9, 0x1ABC9C, ModSounds.HEAVYSWING)),
            new QuirkAbility("overdrive", 50, 600, buff(0x1ABC9C, 250, ModSounds.CHARGE, speed(250, 4), strength(250, 2))),
            new QuirkAbility("shift_strike", 22, 80, punch(13, 0x1ABC9C, ModSounds.PUNCH, 2.0)),
            new QuirkAbility("clutch_burst", 24, 100, nova(Vis.SHOCK, 5, 9, 0x1ABC9C, ModSounds.DASH, 2.0)),
            new QuirkAbility("redline", 55, 700, dash(2.6, 20, 0x1ABC9C, ModSounds.HEAVYSWING, speed(80, 3))),
            new QuirkAbility("downshift_drift", 22, 90, cone(Vis.WIND, 8, 8, 0x1ABC9C, ModSounds.TORNADO, 1.5)),
            new QuirkAbility("turbo_slam", 30, 140, slam(1.4, 13, 5, 0x1ABC9C, ModSounds.HEAVYPUNCH)),
            new QuirkAbility("top_gear", 85, 1800, buff(0x1ABC9C, 400, ModSounds.LIGHTNING_STRIKE, speed(400, 5), strength(400, 2), resist(400, 1)))),

    DECAY("decay", 0x7F8C8D,
            new QuirkAbility("decay_touch", 18, 45, punch(11, 0x7F8C8D, ModSounds.DECAY, 0.5, wither(80, 1))),
            new QuirkAbility("five_finger_grip", 22, 80, pull(Vis.WHIP, 4.5, 8, 0x7F8C8D, ModSounds.DECAY, wither(100, 2))),
            new QuirkAbility("decay_wave", 50, 600, cone(Vis.CRUMBLE, 8, 18, 0x7F8C8D, ModSounds.DECAY, 1.5, wither(120, 2))),
            new QuirkAbility("disintegrate", 26, 110, beam(14, 14, 0x7F8C8D, ModSounds.DECAY, wither(100, 1))),
            new QuirkAbility("dust_cloud", 28, 200, nova(Vis.CRUMBLE, 6, 6, 0x7F8C8D, ModSounds.DECAY, 0.5, wither(120, 1), blind(60, 0))),
            new QuirkAbility("crumbling_ground", 55, 700, nova(Vis.CRUMBLE, 9, 16, 0x7F8C8D, ModSounds.ROCK, 1.5, slow(100, 3))),
            new QuirkAbility("decay_leap", 24, 90, slam(1.3, 11, 4, 0x7F8C8D, ModSounds.DECAY)),
            new QuirkAbility("withering_aura", 30, 300, field(Vis.DOME, 7, 0x7F8C8D, ModSounds.DECAY, wither(160, 1), weak(160, 1))),
            new QuirkAbility("total_decay", 90, 1900, nova(Vis.CRUMBLE, 12, 30, 0x7F8C8D, ModSounds.BLOOD_2, 3.0, wither(160, 2)))),

    OVERHAUL("overhaul", 0xA0522D,
            new QuirkAbility("disassemble", 18, 50, punch(11, 0xA0522D, ModSounds.PUNCH, 1.5)),
            new QuirkAbility("spike_eruption", 24, 90, cone(Vis.ICE, 9, 10, 0xA0522D, ModSounds.ROCK, 1.0)),
            new QuirkAbility("reassemble", 45, 600, heal(14, 0xA0522D, ModSounds.EFFECT, regen(160, 2), absorb(200, 2))),
            new QuirkAbility("earth_wall", 26, 200, field(Vis.DOME, 5, 0xA0522D, ModSounds.ROCK, slow(100, 3))),
            new QuirkAbility("matter_dispersal", 28, 120, beam(16, 12, 0xA0522D, ModSounds.DECAY, weak(60, 1))),
            new QuirkAbility("grand_eruption", 55, 700, nova(Vis.SHOCK, 9, 18, 0xA0522D, ModSounds.ROCK, 2.5)),
            new QuirkAbility("spear_throw", 22, 80, proj(Vis.BOLT, 18, 10, 0xA0522D, ModSounds.KINZOKU1, 0.5)),
            new QuirkAbility("fortress", 32, 300, buff(0xA0522D, 200, ModSounds.ROCK, resist(200, 3), absorb(200, 2))),
            new QuirkAbility("overhaul_cataclysm", 90, 1900, nova(Vis.RAIN, 11, 28, 0xA0522D, ModSounds.ROCK, 3.0, slow(120, 3)))),

    NEW_ORDER("new_order", 0xF1C40F,
            new QuirkAbility("rule_air_fist", 22, 60, cone(Vis.WIND, 8, 9, 0xF1C40F, ModSounds.TORNADO, 2.0)),
            new QuirkAbility("rule_laser_grasp", 24, 100, beam(16, 10, 0xF1C40F, ModSounds.LASER, slow(80, 3))),
            new QuirkAbility("rule_laser_keraunos", 50, 600, nova(Vis.BOLT, 8, 16, 0xF1C40F, ModSounds.LASER, 1.5)),
            new QuirkAbility("rule_no_move", 26, 160, field(Vis.GATHER, 6, 0xF1C40F, ModSounds.EFFECT, slow(60, 7))),
            new QuirkAbility("rule_no_fly", 24, 120, pull(Vis.TAPE, 10, 7, 0xF1C40F, ModSounds.EFFECT, slow(60, 2))),
            new QuirkAbility("rule_no_attack", 55, 700, field(Vis.DOME, 9, 0xF1C40F, ModSounds.EFFECT, weak(200, 3), slow(100, 2))),
            new QuirkAbility("order_beam", 22, 80, proj(Vis.LIGHT, 18, 9, 0xF1C40F, ModSounds.LASER, 0.5, weak(60, 1))),
            new QuirkAbility("decree_dash", 20, 90, dash(2.0, 8, 0xF1C40F, ModSounds.DASH, speed(60, 2))),
            new QuirkAbility("new_order_decree", 90, 1900, nova(Vis.DOME, 12, 22, 0xF1C40F, ModSounds.CHARGE, 2.0, slow(160, 4), weak(160, 2)))),

    BONE("bone", 0xECF0F1,
            new QuirkAbility("bone_spike", 15, 40, proj(Vis.BOLT, 14, 9, 0xECF0F1, ModSounds.NAIL, 0.5)),
            new QuirkAbility("bone_armor", 24, 220, buff(0xECF0F1, 200, ModSounds.KINZOKU1, resist(200, 2), absorb(200, 2))),
            new QuirkAbility("bone_eruption", 50, 600, cone(Vis.ICE, 9, 16, 0xECF0F1, ModSounds.ROCK, 1.5)),
            new QuirkAbility("skull_bash", 22, 70, punch(14, 0xECF0F1, ModSounds.PUNCH, 2.0)),
            new QuirkAbility("bone_cage", 28, 200, field(Vis.DOME, 5, 0xECF0F1, ModSounds.NAIL, slow(120, 5))),
            new QuirkAbility("marrow_regen", 45, 500, heal(12, 0xECF0F1, ModSounds.EFFECT, regen(160, 2))),
            new QuirkAbility("rib_barrage", 26, 100, cone(Vis.SHOCK, 8, 11, 0xECF0F1, ModSounds.MACHINEGUN, 0.5)),
            new QuirkAbility("bone_lance", 28, 130, beam(18, 13, 0xECF0F1, ModSounds.TSUKISASU)),
            new QuirkAbility("ossuary_storm", 85, 1800, nova(Vis.RAIN, 10, 24, 0xECF0F1, ModSounds.NAIL, 2.0, slow(80, 2)))),

    PLANT("plant", 0x2ECC71,
            new QuirkAbility("vine_whip", 15, 40, proj(Vis.WHIP, 13, 8, 0x2ECC71, ModSounds.MUCHI, 0.8, slow(40, 1))),
            new QuirkAbility("root_snare", 24, 160, field(Vis.DOME, 5, 0x2ECC71, ModSounds.WOOD, slow(120, 5))),
            new QuirkAbility("regrowth", 45, 600, heal(16, 0x2ECC71, ModSounds.EFFECT, regen(200, 2))),
            new QuirkAbility("thorn_burst", 26, 100, nova(Vis.SHOCK, 5, 9, 0x2ECC71, ModSounds.WOOD, 1.5, poison(60, 0))),
            new QuirkAbility("pollen_cloud", 26, 180, nova(Vis.ACID, 6, 4, 0x2ECC71, ModSounds.WIND1, 0.5, weak(120, 1), slow(80, 1))),
            new QuirkAbility("bloom_barrier", 50, 650, buff(0x2ECC71, 250, ModSounds.WOOD, resist(250, 2), absorb(250, 3))),
            new QuirkAbility("seed_shot", 20, 70, proj(Vis.BOLT, 16, 8, 0x2ECC71, ModSounds.WOOD, 0.5, poison(40, 0))),
            new QuirkAbility("strangler_vines", 30, 160, pull(Vis.WHIP, 9, 7, 0x2ECC71, ModSounds.MUCHI, slow(100, 4))),
            new QuirkAbility("overgrowth", 85, 1800, nova(Vis.ACID, 11, 22, 0x2ECC71, ModSounds.WOOD, 2.0, slow(160, 4), poison(100, 1)))),

    STAR("star", 0xFFD700,
            new QuirkAbility("star_beam", 16, 45, beam(18, 9, 0xFFD700, ModSounds.LASER)),
            new QuirkAbility("stardust_dash", 20, 70, dash(1.8, 8, 0xFFD700, ModSounds.DASH)),
            new QuirkAbility("supernova", 55, 700, nova(Vis.BLAST, 7, 20, 0xFFD700, ModSounds.FLASHBANG_RING, 2.5)),
            new QuirkAbility("shooting_star", 22, 80, proj(Vis.BOLT, 20, 10, 0xFFD700, ModSounds.LASER, 0.5, glow(100, 0))),
            new QuirkAbility("constellation_trap", 30, 200, field(Vis.DOME, 8, 0xFFD700, ModSounds.EFFECT, slow(100, 3), glow(160, 0))),
            new QuirkAbility("meteor_storm", 55, 700, nova(Vis.RAIN, 10, 16, 0xFFD700, ModSounds.ROCK, 2.0)),
            new QuirkAbility("gravity_well", 28, 150, pull(Vis.TAPE, 11, 5, 0xFFD700, ModSounds.CHARGE, slow(60, 2))),
            new QuirkAbility("comet_slam", 26, 110, slam(1.5, 12, 4.5, 0xFFD700, ModSounds.HEAVYPUNCH)),
            new QuirkAbility("big_bang", 90, 1900, nova(Vis.BLAST, 9, 30, 0xFFD700, ModSounds.FLASHBANG_RING, 3.5, blind(60, 0)))),

    TIME("time", 0x5DADE2,
            new QuirkAbility("slow_field", 20, 150, field(Vis.DOME, 7, 0x5DADE2, ModSounds.EFFECT, slow(100, 3), weak(80, 0))),
            new QuirkAbility("time_skip", 18, 100, blink(9, 0x5DADE2, ModSounds.EFFECT)),
            new QuirkAbility("time_stop", 55, 700, field(Vis.DOME, 9, 0x5DADE2, ModSounds.EFFECT, slow(60, 9), weak(60, 2), blind(40, 0))),
            new QuirkAbility("haste_surge", 22, 200, buff(0x5DADE2, 150, ModSounds.DASH, speed(150, 3), haste(150, 2))),
            new QuirkAbility("temporal_anchor", 12, 80, mark(0x5DADE2, ModSounds.EFFECT)),
            new QuirkAbility("rewind", 40, 400, recall(10, 0x5DADE2, ModSounds.EFFECT)),
            new QuirkAbility("aging_touch", 22, 90, punch(12, 0x5DADE2, ModSounds.DECAY, 0.5, weak(100, 1), slow(60, 1))),
            new QuirkAbility("chrono_dash", 20, 80, dash(2.2, 8, 0x5DADE2, ModSounds.DASH, speed(60, 2))),
            new QuirkAbility("time_collapse", 90, 1900, nova(Vis.RIPPLE, 11, 24, 0x5DADE2, ModSounds.CHARGE, 2.0, slow(160, 5), weak(160, 1))));

    public static final int ABILITY_COUNT = 9;

    private final String id;
    private final int color;
    private final QuirkAbility[] abilities;

    Quirk(String id, int color, QuirkAbility... abilities) {
        if (abilities.length != ABILITY_COUNT) {
            throw new IllegalStateException("Quirk " + id + " must have " + ABILITY_COUNT + " abilities");
        }
        this.id = id;
        this.color = color;
        this.abilities = abilities;
    }

    public String id() { return id; }
    public int color() { return color; }
    public QuirkAbility[] abilities() { return abilities; }

    /** Level needed to use ability {@code index} (0-8): 1, 1, Plus Ultra, then 7, 9, 11, 13, 15, 17. */
    public static int unlockLevel(int index) {
        return switch (index) {
            case 0, 1 -> 1;
            case 2 -> PUConfig.ULT_LEVEL.get();
            case 3 -> 7;
            case 4 -> 9;
            case 5 -> 11;
            case 6 -> 13;
            case 7 -> 15;
            default -> 17;
        };
    }

    public static Quirk byId(String id) {
        for (Quirk q : values()) if (q.id.equals(id)) return q;
        return null;
    }

    public static Quirk random(RandomSource rng) {
        Quirk[] all = values();
        return all[rng.nextInt(all.length)];
    }

    public static List<String> ids() {
        List<String> out = new ArrayList<>();
        for (Quirk q : values()) out.add(q.id);
        return out;
    }
}
