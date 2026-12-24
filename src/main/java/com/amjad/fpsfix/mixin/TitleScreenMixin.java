package com.amjad.fpsfix.mixin;

import com.amjad.fpsfix.gui.AmjadSettingsScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.LiteralText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
    protected TitleScreenMixin() {
        super(new LiteralText("AMJAD FPS FIX"));
    }

    @Inject(method = "init()V", at = @At("TAIL"))
    private void amjad$addFpsFixButton(CallbackInfo ci) {
        int x = this.width - 112;
        int y = 8;
        this.addButton(new ButtonWidget(
                x, y, 104, 20,
                new LiteralText("AMJAD FPS FIX"),
                button -> MinecraftClient.getInstance().openScreen(
                        new AmjadSettingsScreen((Screen) (Object) this)
                )
        ));
    }
}
