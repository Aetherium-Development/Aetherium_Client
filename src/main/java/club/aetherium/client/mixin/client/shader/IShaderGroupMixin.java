package club.aetherium.client.mixin.client.shader;

import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

/**
 * @author refactoring
 * @date 08-11-2023
 * @project Aetherium Client
 */
@Mixin(ShaderGroup.class)
public interface IShaderGroupMixin {
    @Accessor("listShaders")
    public List<Shader> getListShaders();
}