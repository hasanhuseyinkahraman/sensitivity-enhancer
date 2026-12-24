package lostagent.sensitivityenhancer.mixin;

import lostagent.sensitivityenhancer.SensitivityScreen;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.MouseSettingsScreen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseSettingsScreen.class)
public abstract class MouseSettingsScreenMixin extends OptionsSubScreen {
    // Never runs. Java just needs it because of "extends".
    private MouseSettingsScreenMixin(Screen parent, Options options, Component title) {
        super(parent, options, title);
    }

    @Inject(method= "addOptions", at = @At("TAIL"))

    private void addMyButton(CallbackInfo info) {
        this.list.addBig(Button.builder(Component.literal("Geliştirilmiş Fare Hassasiyeti"), button -> {
            this.minecraft.gui.setScreen(new SensitivityScreen(this));
        }).build());

    }
}