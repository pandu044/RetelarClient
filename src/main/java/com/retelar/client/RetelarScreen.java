
package com.retelar.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class RetelarScreen extends Screen {

    public RetelarScreen() {
        super(Text.literal("RETELAR CLIENT"));
    }

    private void addModule(
        String name,
        int x,
        int y,
        int width,
        boolean enabled,
        java.util.function.Consumer<Boolean> setter
    ) {
        ButtonWidget button = ButtonWidget.builder(
            Text.literal(name + ": " + (enabled ? "ON" : "OFF")),
            b -> {
                boolean next = !enabled;
                setter.accept(next);
                b.setMessage(Text.literal(
                    name + ": " + (next ? "ON" : "OFF")
                ));
            }
        ).dimensions(x, y, width, 22).build();

        addDrawableChild(button);
    }

    @Override
    protected void init() {
        int left = width / 2 - 105;
        int right = width / 2 + 5;
        int top = 55;

        addModule("ESP", left, top, 100,
            RetelarClient.esp, v -> RetelarClient.esp = v);

        addModule("Hitbox Display", right, top, 100,
            RetelarClient.hitbox, v -> RetelarClient.hitbox = v);

        addModule("Tracers", left, top + 27, 100,
            RetelarClient.tracers, v -> RetelarClient.tracers = v);

        addModule("Sprint", right, top + 27, 100,
            RetelarClient.sprint, v -> RetelarClient.sprint = v);

        addModule("Auto Totem", left, top + 54, 100,
            RetelarClient.autoTotem, v -> RetelarClient.autoTotem = v);

        addModule("Fullbright", right, top + 54, 100,
            RetelarClient.fullbright, v -> RetelarClient.fullbright = v);

        addModule("HUD", left, top + 81, 100,
            RetelarClient.hud, v -> RetelarClient.hud = v);

        addModule("X-Ray", right, top + 81, 100,
            RetelarClient.xray, v -> RetelarClient.xray = v);

        addModule("Coordinates", left, top + 108, 210,
            RetelarClient.coordinates, v -> RetelarClient.coordinates = v);

        addDrawableChild(
            ButtonWidget.builder(
                Text.literal("CLOSE"),
                button -> close()
            ).dimensions(left, top + 145, 210, 22).build()
        );
    }

    @Override
    public void render(
        DrawContext context,
        int mouseX,
        int mouseY,
        float delta
    ) {
        renderBackground(context, mouseX, mouseY, delta);

        int left = width / 2 - 120;
        int top = 25;

        context.fill(
            left, top,
            left + 240, top + 190,
            0xEE101010
        );

        context.fill(
            left, top,
            left + 240, top + 3,
            0xFFFF2222
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            "RETELAR CLIENT",
            width / 2,
            top + 12,
            0xFFFF3333
        );

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
