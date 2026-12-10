package site.minechook.chestsearch.client;

import eu.midnightdust.lib.config.MidnightConfig;

public class SettingsMenu extends MidnightConfig {
    public static final String MAIN = "main";

    @Comment(category = MAIN, centered = true) public static Comment title;
    @Entry(category = MAIN) public static boolean enabled = true;
    @Entry(category = MAIN) public static boolean exitImmediately = false;
    @Entry(category = MAIN, isColor = true) public static String colour = "#eb6e6e";
    @Entry(category = MAIN, min = 0, max = 255, isSlider = true) public static int opacity = 150;
}
