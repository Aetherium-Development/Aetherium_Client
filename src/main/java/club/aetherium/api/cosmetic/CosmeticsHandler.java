package club.aetherium.api.cosmetic;


import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public abstract class CosmeticsHandler {
    private final String name;
    private final CosmeticsType type;

    public CosmeticsHandler(String name, CosmeticsType type) {
        this.name = name;
        this.type = type;
    }

    public abstract void render(Entity entityIn, ModelRenderer modelRenderer);
    public abstract void render(Entity entityIn, ModelRenderer modelRenderer, float pTicks);

    public boolean canUserWearCosmetic(EntityPlayer user) {
        return true; // TODO Make this use the socket server
    }

    public String getName() {
        return name;
    }

    public CosmeticsType getType() {
        return type;
    }

    public enum CosmeticsType {
        HAT,
        BODY,
    }
}