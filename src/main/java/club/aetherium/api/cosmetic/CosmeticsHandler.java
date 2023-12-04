package club.aetherium.api.cosmetic;


import club.aetherium.api.cosmetic.impl.CosmeticBandana;
import club.aetherium.api.cosmetic.impl.CosmeticBunnyEars;
import club.aetherium.client.AetheriumClient;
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
//        if(this instanceof CosmeticBandana) {
//            return AetheriumClient.getInstance().getSocketClient().getUserBandanaList().containsKey(user.getGameProfile().getName());
//        }
//        else if(this instanceof CosmeticBunnyEars) {
//            return AetheriumClient.getInstance().getSocketClient().getUserBunnyEarsList().contains(user.getGameProfile().getName());
//        }
        return false;
    }

    public String getTexture(EntityPlayer user) {
//        if(this instanceof CosmeticBandana) {
//            return AetheriumClient.getInstance().getSocketClient().getUserBandanaList().get(user.getGameProfile().getName());
//        }
        return "";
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