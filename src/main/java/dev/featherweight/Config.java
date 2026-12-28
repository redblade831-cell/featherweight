package dev.featherweight;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

/** Settings from config/featherweight.properties. Restart the game after editing. */
public final class Config {
    public static final int ITEM_DISTANCE;
    public static final int XP_ORB_DISTANCE;
    public static final int ITEM_FRAME_DISTANCE;
    public static final int ARMOR_STAND_DISTANCE;
    public static final int PARTICLES_PER_TICK;
    public static final int UNFOCUSED_FPS;

    static {
        Path file = FabricLoader.getInstance().getConfigDir().resolve("featherweight.properties");
        Properties p = new Properties();
        if (Files.exists(file)) {
            try (Reader in = Files.newBufferedReader(file)) {
                p.load(in);
            } catch (IOException | IllegalArgumentException e) {
                System.err.println("[Featherweight] Could not read config, using defaults: " + e);
            }
        }
        ITEM_DISTANCE = read(p, "item_distance", 32);
        XP_ORB_DISTANCE = read(p, "xp_orb_distance", 24);
        ITEM_FRAME_DISTANCE = read(p, "item_frame_distance", 48);
        ARMOR_STAND_DISTANCE = read(p, "armor_stand_distance", 48);
        PARTICLES_PER_TICK = read(p, "particles_per_tick", 250);
        UNFOCUSED_FPS = read(p, "unfocused_fps", 15);
        if (!Files.exists(file)) {
            try (Writer out = Files.newBufferedWriter(file)) {
                p.store(out, "Featherweight. Distances are in blocks. 0 turns a feature off.");
            } catch (IOException e) {
                System.err.println("[Featherweight] Could not write config: " + e);
            }
        }
    }

    private static int read(Properties p, String key, int fallback) {
        int value = fallback;
        try {
            value = Math.max(0, Integer.parseInt(p.getProperty(key, "").trim()));
        } catch (NumberFormatException ignored) {
            // missing or invalid: keep the default
        }
        p.setProperty(key, Integer.toString(value));
        return value;
    }

    private Config() {}
}
