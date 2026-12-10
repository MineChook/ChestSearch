package site.minechook.chestsearch.client;

import eu.midnightdust.lib.config.MidnightConfig;

public class SettingsMenu extends MidnightConfig {
    public static final String MAIN = "main";

    @Comment(category = MAIN, centered = true) public static Comment title;
    @Entry(category = MAIN) public static boolean enabled = true;
    @Entry(category = MAIN) public static boolean exitImmediately = false;
    @Entry(category = MAIN, isColor = true) public static int colour = 0x506EEB85;
}
