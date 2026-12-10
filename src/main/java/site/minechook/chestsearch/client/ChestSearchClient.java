package site.minechook.chestsearch.client;

import com.mojang.blaze3d.platform.InputConstants;
import eu.midnightdust.lib.config.MidnightConfig;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

//? if fabric {

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

//?} else {

/*import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.javafmlmod.FMLModContainer;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.Lazy;

*///?}

//? if neoforge {
/*@Mod(value = "chestsearch", dist = Dist.CLIENT)
*///?}
public class ChestSearchClient //? if fabric {
        implements ClientModInitializer
//? }
{
    //Common
    private static final KeyMapping.Category chestSearchCategory = new KeyMapping.Category(Identifier.fromNamespaceAndPath("chestsearch", "general"));

    //? if fabric {

    // Fabric Specifics
    public static final KeyMapping FOCUS_SEARCH_KEY_MAPPING = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.chestsearch.focus_search",
            InputConstants.UNKNOWN.getValue(),
            chestSearchCategory
    ));

    @Override
    public void onInitializeClient() {
        MidnightConfig.register("chestsearch", SettingsMenu.class);
    }

    public static KeyMapping getKeyMapping() {
        return FOCUS_SEARCH_KEY_MAPPING;
    }

    //?} else {



    /*// NeoForge Specifics
    public static final Lazy<KeyMapping> FOCUS_SEARCH_KEY_MAPPING = Lazy.of(() -> new KeyMapping(
            "key.chestsearch.focus_search",
            InputConstants.UNKNOWN.getValue(),
            chestSearchCategory
    ));

    public ChestSearchClient(FMLModContainer container, IEventBus modBus, Dist dist) {
        if (dist == Dist.CLIENT) {
            MidnightConfig.register("chestsearch", SettingsMenu.class);
        }
    }

    @EventBusSubscriber(value = Dist.CLIENT, modid = "chestsearch")
    public static class KeyMappingsClass {
        @SubscribeEvent
        public static void registerBindings(RegisterKeyMappingsEvent event) {
            event.registerCategory(chestSearchCategory);
            event.register(FOCUS_SEARCH_KEY_MAPPING.get());
        }
    }

    public static KeyMapping getKeyMapping() {
        return FOCUS_SEARCH_KEY_MAPPING.get();
    }

    *///? }
}
