package club.aetherium.client.ui.screen.altmanager;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.fake.FakePlayer;
import club.aetherium.api.util.impl.fake.FakeWorld;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.CustomWindow;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.mixin.client.IMinecraftMixin;
import club.aetherium.client.mixin.client.renderer.entity.IRenderManagerMixin;
import club.aetherium.client.ui.framework.UIScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldInfo;

/**
 * @author refactoring
 */
public class ScreenAltManager extends UIScreen {
    private CustomWindow cWindow;
    private World world;
    private FakePlayer player;

    @Override
    public void initGui() {
        cWindow = new CustomWindow(900, 600);

        world = new FakeWorld(new WorldInfo(new NBTTagCompound()));
        player = new FakePlayer(mc, world, mc.getSession().getProfile());
        mc.getRenderManager().cacheActiveRenderInfo(world, mc.fontRendererObj, player, player, mc.gameSettings, 0.0F);
    }

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        world.updateEntity(player);

        AetheriumClient.getInstance().getParticles().render();

        NanoVGHelper.getInstance().drawRoundedRect(cWindow.getX(), cWindow.getY(), cWindow.getWidth(), cWindow.getHeight(), 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary());
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Manage Accounts", cWindow.getX() + cWindow.getWidth() / 2, cWindow.getY() + 60, 25, NanoVGHelper.Alignment.CENTER, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {

    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}
