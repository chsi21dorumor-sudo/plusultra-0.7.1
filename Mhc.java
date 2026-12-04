package com.plusultra.quirk;

/**
 * The My Hero Craft animated effect families that were imported as particle frames.
 * The array order is the id that goes over the network, so only ever append.
 */
public final class Mhc {
    public static final String[] FAMILIES = {"bomb", "flame", "punch", "thunder", "voice", "zangeki",
            "hokai", "gas", "hibana", "cluster", "light", "smoke"};
    /** Ticks each effect plays for. */
    public static final int[] LIFE = {14, 16, 10, 8, 10, 9, 14, 24, 10, 10, 12, 22};
    /** Sprite half-width per unit of requested size. */
    public static final float[] SCALE = {1.0f, 0.9f, 0.9f, 1.4f, 1.1f, 1.2f, 0.7f, 0.8f, 0.8f, 1.0f, 0.6f, 0.8f};

    private Mhc() {}

    public static int id(String family) {
        for (int i = 0; i < FAMILIES.length; i++) if (FAMILIES[i].equals(family)) return i;
        return -1;
    }

    public static String name(int id) {
        return id >= 0 && id < FAMILIES.length ? FAMILIES[id] : "punch";
    }
}
