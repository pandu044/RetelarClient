
package com.retelar.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class RetelarClient implements ClientModInitializer {

    public static boolean esp = false;
    public static boolean hitbox = false;
    public static boolean tracers = false;
    public static boolean sprint = false;
    public static boolean autoTotem = false;
    public static boolean fullbright = false;
    public static boolean hud = true;
    public static boolean xray = false;
    public static boolean coordinates = true;

    private boolean wasPressed = false;

    @Override
    public void onInitializeClient() {

        System.out.println("[RETELAR] Client initialized!");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (client.getWindow() == null) return;

            boolean pressed = GLFW.glfwGetKey(
                client.getWindow().getHandle(),
                GLFW.GLFW_KEY_M
            ) == GLFW.GLFW_PRESS;

            if (pressed && !wasPressed) {
                if (client.currentScreen == null) {
                    client.setScreen(new RetelarScreen());
                } else if (client.currentScreen instanceof RetelarScreen) {
                    client.setScreen(null);
                }
            }

            wasPressed = pressed;

            if (client.player != null && sprint) {
                client.player.setSprinting(true);
            }
        });
    }

    public static void resetModules() {
        esp = false;
        hitbox = false;
        tracers = false;
        sprint = false;
        autoTotem = false;
        fullbright = false;
        hud = true;
        xray = false;
        coordinates = true;
    }
}
