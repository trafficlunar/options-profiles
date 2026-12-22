package net.trafficlunar.optionsprofiles.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.trafficlunar.optionsprofiles.OptionsProfilesMod;
import net.neoforged.fml.common.Mod;

@Mod(value = OptionsProfilesMod.MOD_ID, dist = Dist.CLIENT)
public class OptionsProfilesModNeoForge {
    public OptionsProfilesModNeoForge() {
        OptionsProfilesMod.init();
    }
}
