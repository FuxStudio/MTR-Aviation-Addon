package fr.mtraviationaddon.mod.common.registry;

import fr.mtraviationaddon.mod.common.util.Constants;
import org.mtr.mapping.holder.Identifier;
import org.mtr.mapping.registry.ItemRegistryObject;
import org.mtr.mapping.registry.RegistryClient;
import org.mtr.mod.item.ItemBlockClickingBase;

public class MTRAviationAddonRegistryClient {

    public static final RegistryClient REGISTRY_CLIENT = new RegistryClient(MTRAviationAddonRegistry.REGISTRY);

    public static void register() {
        setupPacketClient();

        // Initialize the client registry
        REGISTRY_CLIENT.init();
    }

    public static void setupPacketClient() {
        REGISTRY_CLIENT.setupPackets(Constants.id("packet"));
    }

    // Taken from MTR
    private static RegistryClient.ModelPredicateProvider checkItemPredicateTag() {
        return (itemStack, clientWorld, livingEntity) -> itemStack.getOrCreateTag().contains(ItemBlockClickingBase.TAG_POS) ? 1 : 0;
    }

}
