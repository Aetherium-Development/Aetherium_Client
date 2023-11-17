package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.TextRenderer;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Blur2D;
import club.aetherium.client.events.MinecraftEvent;
import club.aetherium.client.events.Render2D;
import club.aetherium.client.mixin.IMinecraftMixin;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;
import java.util.List;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Pack Display", description = "Displays your current resource pack.")
public class PackDisplayModule extends Module {
    private IResourcePack pack;
    private ResourceLocation currentPack;
    private final ResourcePackRepository resourcePackRepository = mc.getResourcePackRepository();
    private List<ResourcePackRepository.Entry> packs = resourcePackRepository.getRepositoryEntries();


    @Override
    public void init() {
        addSetting(new BooleanSetting("Advanced", false));
    }

    @Override
    public String getText() {
        packs = resourcePackRepository.getRepositoryEntries();
        pack = this.getCurrentPack();
        if(!getBooleanSetting("Advanced").getValue()) {
            if(AetheriumClient.getInstance().getSettings().getBooleanSetting("Modern Font").getValue()) {
                return removeColors(getCurrentPack().getPackName());
            } else {
                return getCurrentPack().getPackName().replace(".zip", "");
            }
        } else {
            return "0";
        }
    }

    @Subscribe
    public void blur(Blur2D b2d) {
        if(!getBooleanSetting("Advanced").getValue()) return;

        getBounding().setH(100);
        getBounding().setW(300);

        if(AetheriumClient.getInstance().getSettings().getBooleanSetting("Modern Font").getValue()) {
            if (getBounding().getW() < NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getText() + 30)) {
                getBounding().setW(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getText()) + 30 + 130);
            }
        } else {
            if (getBounding().getW() < NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getText() + 30)) {
                getBounding().setW(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getText()) + 80 + 130);
            }
        }

        float scaleFactor = 1;
        int x = (int) ((getBounding().getX()) / scaleFactor);
        int y = (int) ((getBounding().getY()) / scaleFactor);
        int width = (int) (getBounding().getW() / scaleFactor);
        int height = (int) (getBounding().getH() / scaleFactor);
        GlStateManager.pushMatrix();
        ScaledResolution window = new ScaledResolution(mc);
        GlStateManager.scale(1.0 / window.getScaleFactor(), 1.0 / window.getScaleFactor(), 1.0);
        Gui.drawRect(x, y, x + width, y + height, AetheriumClient.getInstance().getSettings().getColorSetting("Mods Background").getValue().getRGB());
        GlStateManager.popMatrix();
    }

    @Subscribe
    public void onRender2D(Render2D evt) {
        if(!getBooleanSetting("Advanced").getValue()) return;

        NanoVGWrapper.startFrame();
        try {
            NanoVGHelper.getInstance().drawImage(getCurrentPack().getPackImage(), getCurrentPack().getPackName(), getBounding().getX() + 7.5f, getBounding().getY() + 7.5f, 85, 85, 0);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        NanoVGWrapper.endFrame();

        TextRenderer.drawUncentered(getCurrentPack().getPackName().replace(".zip", ""), getBounding().getX() + 120, getBounding().getY() + getBounding().getH() / 2 + 2f, 20, AetheriumClient.getInstance().getSettings().getColorSetting("Mods Text Color").getValue());
    }

    private String removeColors(String text) {
        return text.replaceAll("\\u00a7" + "1", "").replaceAll("\\u00a7" + "2", "").replaceAll("\\u00a7" + "3", "")
                .replaceAll("\\u00a7" + "4", "").replaceAll("\\u00a7" + "5", "").replaceAll("\\u00a7" + "6", "")
                .replaceAll("\\u00a7" + "7", "").replaceAll("\\u00a7" + "8", "").replaceAll("\\u00a7" + "9", "")
                .replaceAll("\\u00a7" + "a", "").replaceAll("\\u00a7" + "b", "").replaceAll("\\u00a7" + "c", "")
                .replaceAll("\\u00a7" + "d", "").replaceAll("\\u00a7" + "e", "").replaceAll("\\u00a7" + "f", "")
                .replaceAll("\\u00a7" + "g", "").replaceAll("\\u00a7" + "k", "").replaceAll("\\u00a7" + "l", "")
                .replaceAll("\\u00a7" + "m", "").replaceAll("\\u00a7" + "n", "").replaceAll("\\u00a7" + "o", "")
                .replaceAll("\\u00a7" + "r", "").replace(".zip", "");
    }

    private IResourcePack getCurrentPack() {
        if (packs.size() > 0) {
            final IResourcePack last = packs.get(packs.size() - 1).getResourcePack();
            return last;
        }
        return ((IMinecraftMixin)mc).getMcDefaultResourcePack();
    }

    @Subscribe
    public void onSwitchTexture(MinecraftEvent.SwitchTexture evt) {
    }
}