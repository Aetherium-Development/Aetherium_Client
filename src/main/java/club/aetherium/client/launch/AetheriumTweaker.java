package club.aetherium.client.launch;


import club.aetherium.api.util.impl.io.Logger;
import me.djtheredstoner.lwjgl.plugin.ClassTransformer;
import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.Launch;
import net.minecraft.launchwrapper.LaunchClassLoader;
import org.spongepowered.asm.launch.MixinBootstrap;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.Mixins;

import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;


/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public class AetheriumTweaker implements ITweaker {
    private final List<String> arguments = new ArrayList<>();

    @Override
    public final void acceptOptions(List<String> args, File gameDir, File assetsDir, String profile) {
        this.arguments.addAll(args);

        final String version = "--version";
        final String assetDirC = "--assetDir";
        final String gamesDirC = "--gameDir";

        if (!args.contains(version) && profile != null) {
            this.arguments.add(version);
            this.arguments.add("AetheriumClient");
        }

        if (!args.contains(assetDirC) && assetsDir != null) {
            this.arguments.add(assetDirC);
            this.arguments.add(assetsDir.getAbsolutePath());
        }

        if (!args.contains(gamesDirC) && gameDir != null) {
            this.arguments.add(gamesDirC);
            this.arguments.add(gameDir.getAbsolutePath());
        }

        Logger.info("[AetheriumTweaker] Starting up");
    }

    @Override
    public final void injectIntoClassLoader(LaunchClassLoader classLoader) {
        MixinBootstrap.init();

        Logger.info("[AetheriumTweaker] Injecting into class loader");
        classLoader.registerTransformer(ClassTransformer.class.getName());
        Logger.info("[AetheriumTweaker] Unlocking Lwjgl");
        unlockLwjgl();

        Logger.info("[AetheriumTweaker] Injecting into environment");
        MixinEnvironment environment = MixinEnvironment.getDefaultEnvironment();
        Logger.info("[AetheriumTweaker] Loading Mixins");
        Mixins.addConfiguration("mixins.aetherium.json");

        if (environment.getObfuscationContext() == null) {
            environment.setObfuscationContext("notch");
        }

        environment.setSide(MixinEnvironment.Side.CLIENT);
    }

    @Override
    public String getLaunchTarget() {
        return MixinBootstrap.getPlatform().getLaunchTarget();
    }

    @Override
    public String[] getLaunchArguments() {
        return this.arguments.toArray(new String[0]);
    }

    private void unlockLwjgl() {
        try {
            Field transformerExceptions = LaunchClassLoader.class.getDeclaredField("classLoaderExceptions");
            transformerExceptions.setAccessible(true);
            Object o = transformerExceptions.get(Launch.classLoader);
            ((Set<?>) o).remove("org.lwjgl.");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            Logger.info("Failed to unlock Lwjgl: " + e.getMessage());
        }
    }
}