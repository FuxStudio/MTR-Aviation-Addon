package fr.mtraviationaddon.fabric;

import fr.mtraviationaddon.mod.common.Init;
import net.fabricmc.api.ClientModInitializer;

public class MTRAviationAddonFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        Init.initClient();
    }

}
