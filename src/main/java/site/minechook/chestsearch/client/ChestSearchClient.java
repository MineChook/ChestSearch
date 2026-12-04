package site.minechook.chestsearch.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.blaze3d.platform.InputConstants;
//? if fabric {
import net.fabricmc.api.ClientModInitializer;
//?} else {
/*import net.neoforged.fml.common.Mod;
*///?}
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

//? if neoforge {
/*@Mod("chestsearch")
*///?}
public class ChestSearchClient //? if fabric {
        implements ClientModInitializer {
//? }
    public static final KeyMapping FOCUS_SEARCH_KEY = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.chestsearch.focus_search",
            InputConstants.UNKNOWN.getValue(),
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("chestsearch", "general"))
    ));

    public static class Config {
        public int color = 0x70FF796D;
        public boolean enabled = true;
        public boolean exitImmediately = false;
    }

    public static int color = 0x70FF796D;
    public static boolean enabled = true;
    public static boolean exitImmediately = false;

    @Override
    public void onInitializeClient() {
        loadConfig();
    }

    public static void saveConfig() {
        final Gson gson = new GsonBuilder().setPrettyPrinting().create();
        final File configFile = new File("config/chestsearch.json");

        try (FileWriter writer = new FileWriter(configFile)) {
            Config config = new Config();
            config.color = color;
            config.enabled = enabled;
            config.exitImmediately = exitImmediately;
            gson.toJson(config, writer);
        } catch (IOException e) {
            System.err.println("Failed to save config: " + e.getMessage());
        }
    }

    private static void loadConfig() {
        final Gson gson = new GsonBuilder().setPrettyPrinting().create();
        final File configFile = new File("config/chestsearch.json");

        if (configFile.exists()) {
            try (FileReader reader = new FileReader(configFile)) {
                Config config = gson.fromJson(reader, Config.class);
                if (config != null) {
                    color = config.color;
                    enabled = config.enabled;
                    exitImmediately = config.exitImmediately;
                }
            } catch (IOException e) {
                System.err.println("Failed to load config: " + e.getMessage());
            }
        } else {
            configFile.getParentFile().mkdirs();
            saveConfig();
        }
    }


}
