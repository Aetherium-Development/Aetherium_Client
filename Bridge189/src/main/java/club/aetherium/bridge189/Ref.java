package club.aetherium.bridge189;

import club.aetherium.bridge189.bridge.MinecraftBridge;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public class Ref {
    private static final Ref instance = new Ref();

    public static Ref getInstance() {
        return instance;
    }

    private MinecraftBridge minecraft;

    public void setMinecraft(MinecraftBridge minecraft) { this.minecraft = minecraft; }
    public MinecraftBridge getMinecraft() {
        return minecraft;
    }
}