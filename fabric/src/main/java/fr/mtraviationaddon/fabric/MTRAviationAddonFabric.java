package fr.mtraviationaddon.fabric;

import fr.mtraviationaddon.mod.common.Init;
import net.fabricmc.api.ModInitializer;

public class MTRAviationAddonFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        Init.init();
    }

}