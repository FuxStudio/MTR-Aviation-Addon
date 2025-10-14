package fr.mtraviationaddon.mod.common;

import fr.mtraviationaddon.mod.common.registry.MTRAviationAddonRegistry;
import fr.mtraviationaddon.mod.common.registry.MTRAviationAddonRegistryClient;
import fr.mtraviationaddon.mod.common.util.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Init {

    public static final Logger LOGGER = LoggerFactory.getLogger(Constants.MOD_ID);

    public static void init() {
        LOGGER.info("Initializing {} v{}", Constants.MOD_NAME, Constants.MOD_VERSION);
        MTRAviationAddonRegistry.register();
    }

    public static void initClient() {
        MTRAviationAddonRegistryClient.register();
    }

}
