package com.amjad.fpsfix.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.options.GameOptions;
import net.minecraft.client.options.CloudRenderMode;
import net.minecraft.text.LiteralText;

public class AmjadSettingsScreen extends Screen {
    private final Screen parent;

    public AmjadSettingsScreen(Screen parent) {
        super(new LiteralText("AMJAD FPS FIX"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int y = this.height / 4;
        this.addButton(new ButtonWidget(center - 100, y, 200, 20,
                new LiteralText("ONE-CLICK PERFORMANCE MODE"),
                button -> {
                    applyPerformanceMode();
                    button.setMessage(new LiteralText("PERFORMANCE MODE APPLIED"));
                }));
        this.addButton(new ButtonWidget(center - 100, y + 26, 200, 20,
                new LiteralText("View Distance: " + client.options.viewDistance),
                button -> {
                    client.options.viewDistance = client.options.viewDistance <= 4 ? 8 :
                            (client.options.viewDistance <= 8 ? 12 : 4);
                    save();
                    button.setMessage(new LiteralText("View Distance: " + client.options.viewDistance));
                }));
        this.addButton(new ButtonWidget(center - 100, y + 52, 200, 20,
                new LiteralText("Particles: " + particleName()),
                button -> {
                    client.options.particles = client.options.particles == GameOptions.ParticleStatus.MINIMAL
                            ? GameOptions.ParticleStatus.ALL : GameOptions.ParticleStatus.MINIMAL;
                    save();
                    button.setMessage(new LiteralText("Particles: " + particleName()));
                }));
        this.addButton(new ButtonWidget(center - 100, y + 78, 200, 20,
                new LiteralText("Graphics: " + graphicsName()),
                button -> {
                    client.options.graphicsMode = client.options.graphicsMode == GameOptions.GraphicsMode.FAST
                            ? GameOptions.GraphicsMode.FANCY : GameOptions.GraphicsMode.FAST;
                    save();
                    button.setMessage(new LiteralText("Graphics: " + graphicsName()));
                }));
        this.addButton(new ButtonWidget(center - 100, y + 104, 200, 20,
                new LiteralText("Clouds: " + cloudName()),
                button -> {
                    client.options.clouds = client.options.clouds == CloudRenderMode.OFF
                            ? CloudRenderMode.FANCY : CloudRenderMode.OFF;
                    save();
                    button.setMessage(new LiteralText("Clouds: " + cloudName()));
                }));
        this.addButton(new ButtonWidget(center - 100, y + 130, 200, 20,
                new LiteralText("Mipmap Levels: " + client.options.mipmapLevels),
                button -> {
                    client.options.mipmapLevels = client.options.mipmapLevels == 0 ? 4 : 0;
                    save();
                    button.setMessage(new LiteralText("Mipmap Levels: " + client.options.mipmapLevels));
                }));
        this.addButton(new ButtonWidget(center - 100, y + 156, 200, 20,
                new LiteralText("Entity Shadows: " + onOff(client.options.entityShadows)),
                button -> {
                    client.options.entityShadows = !client.options.entityShadows;
                    save();
                    button.setMessage(new LiteralText("Entity Shadows: " + onOff(client.options.entityShadows)));
                }));
        this.addButton(new ButtonWidget(center - 100, y + 182, 200, 20,
                new LiteralText("Save & Back"),
                button -> {
                    save();
                    client.openScreen(parent);
                }));
    }

    private void applyPerformanceMode() {
        client.options.viewDistance = 4;
        client.options.particles = GameOptions.ParticleStatus.MINIMAL;
        client.options.graphicsMode = GameOptions.GraphicsMode.FAST;
        client.options.clouds = CloudRenderMode.OFF;
        client.options.mipmapLevels = 0;
        client.options.entityShadows = false;
        save();
    }

    private void save() {
        client.options.write();
    }

    private String particleName() {
        return client.options.particles == GameOptions.ParticleStatus.MINIMAL ? "MINIMAL" : "ALL";
    }

    private String graphicsName() {
        return client.options.graphicsMode == GameOptions.GraphicsMode.FAST ? "FAST" : "FANCY";
    }

    private String cloudName() {
        return client.options.clouds == CloudRenderMode.OFF ? "OFF" : "ON";
    }

    private String onOff(boolean value) {
        return value ? "ON" : "OFF";
    }

    @Override
    public void render(net.minecraft.client.util.math.MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices);
        drawCenteredText(matrices, this.textRenderer, this.title, this.width / 2, 24, 0xC080FF);
        drawCenteredText(matrices, this.textRenderer,
                new LiteralText("Real Minecraft video settings - changes are saved"),
                this.width / 2, 42, 0xAAAAAA);
        super.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    public void onClose() {
        client.openScreen(parent);
    }
}
