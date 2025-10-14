package fr.mtraviationaddon.forge;

import fr.mtraviationaddon.mod.common.util.Constants;
import fr.mtraviationaddon.mod.common.Init;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class MTRAviationAddonForge {

    public MTRAviationAddonForge() {
        Init.init();
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> Init::initClient);
    }
}
