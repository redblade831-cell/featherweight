package dev.featherweight;

import java.util.HashSet;
import java.util.Set;

/** Logs each hook the first time it runs, so you can confirm it applied. Client thread only. */
public final class Hooks {
    private static final Set<String> SEEN = new HashSet<>();

    public static void seen(String name) {
        if (SEEN.add(name)) {
            System.out.println("[Featherweight] active: " + name);
        }
    }

    private Hooks() {}
}
