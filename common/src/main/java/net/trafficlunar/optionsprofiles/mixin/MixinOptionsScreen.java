package net.trafficlunar.optionsprofiles.mixin;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.network.chat.Component;
import net.trafficlunar.optionsprofiles.OptionsProfilesMod;
import net.trafficlunar.optionsprofiles.gui.ProfilesScreen;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(OptionsScreen.class)
public class MixinOptionsScreen extends Screen {
    @Shadow @Final private Screen lastScreen;

    protected MixinOptionsScreen(Component component) {
        super(component);
    }

    @Inject(at = @At("HEAD"), method = "init")
    private void init(CallbackInfo info) {
        if (OptionsProfilesMod.config().shouldShowProfilesButton()) {
            this.addRenderableWidget(
                    Button.builder(
                                    Component.translatable("gui.optionsprofiles.profiles-menu"),
                                    (button) -> this.minecraft.gui.setScreen(new ProfilesScreen(this)))
                            .width(75)
                            .pos(5, 5)
                            .build()
            );
        }
    }
}
