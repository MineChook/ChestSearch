package site.minechook.chestsearch.client;

import com.mojang.blaze3d.platform.InputConstants;
//? if fabric {
import net.fabricmc.api.ClientModInitializer;
//?} else {
/*import net.neoforged.fml.common.Mod;
*///?}
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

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

    //? if fabric {
    @Override
    public void onInitializeClient() {}
}
