package com.plusultra.client.anim;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.particle.SpriteSet;

/** Sprite sets captured when the particle providers are registered. They stay valid across resource reloads. */
public final class FxSprites {
    public static SpriteSet GLOW;
    public static SpriteSet SPARK;
    public static SpriteSet FEATHER;
    public static SpriteSet TAPE;
    public static SpriteSet PUFF;

    /** Frame sets of the imported My Hero Craft effects, by family name. */
    public static final Map<String, SpriteSet> FAMILY = new HashMap<>();

    private FxSprites() {}
}
