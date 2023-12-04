package club.aetherium.api.util.impl.render.shader;

import java.io.IOException;

import club.aetherium.api.util.Utility;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.mixin.client.shader.IShaderGroupMixin;
import club.aetherium.client.modules.player.MotionBlurModule;
import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.JsonSyntaxException;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.util.ResourceLocation;

public class MotionBlurShader implements Utility {

    @Getter public static final MotionBlurShader instance = new MotionBlurShader();

    private static final ResourceLocation location = new ResourceLocation("minecraft:shaders/post/motion_blur.json");
    private static final Logger logger = LogManager.getLogger();

    private ShaderGroup shader;
    private float shaderBlur;

    public float getBlurFactor() {
        return (float) AetheriumClient.getInstance().getModuleManager().getModule(MotionBlurModule.class).getFloatSetting("Blur Strength").getValue();
    }

    public ShaderGroup getShader() {

        if (shader == null) {
            shaderBlur = Float.NaN;

            try {
                shader = new ShaderGroup(mc.getTextureManager(), mc.getResourceManager(), mc.getFramebuffer(), location);
                shader.createBindFramebuffers(mc.displayWidth, mc.displayHeight);
            } catch (JsonSyntaxException | IOException error) {
                logger.error("Could not load motion blur shader", error);
                return null;
            }
        }

        if (shaderBlur != getBlurFactor()) {
            ((IShaderGroupMixin)shader).getListShaders().forEach((shader) -> {
                ShaderUniform blendFactorUniform = shader.getShaderManager().getShaderUniform("BlurFactor");

                if (blendFactorUniform != null) {
                    blendFactorUniform.set(getBlurFactor());
                }
            });

            shaderBlur = getBlurFactor();
        }

        return shader;
    }

}