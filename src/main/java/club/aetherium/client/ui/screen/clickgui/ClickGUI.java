package club.aetherium.client.ui.screen.clickgui;

import club.aetherium.api.module.pos.BoundedRectangle;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.theme.PrimaryTheme;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.font.IconHelper;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.PositionUtil;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.api.util.impl.render.shader.BlurShader;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.player.MenuBlurModule;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.screen.ScreenEditHud;
import club.aetherium.client.ui.screen.clickgui.page.Page;
import club.aetherium.client.ui.screen.clickgui.page.element.PageSelectorElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.ModulesScreen;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;

import java.util.ArrayList;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class ClickGUI extends UIScreen {
    private Window window;
    private final ArrayList<PageSelectorElement> pageSelectorElements = new ArrayList<>();
    private Page currentPage = Page.HOME;

    private SimpleAnimation pageElementAnimation = new SimpleAnimation(0);

    private SimpleAnimation blurAnimation = new SimpleAnimation(0);
    private SimpleAnimation scaleAnimation = new SimpleAnimation(0);
    private SimpleAnimation opacityAnimation = new SimpleAnimation(0);

    private PrimaryTheme primaryTheme;

    private boolean dragging = false;

    @Override
    protected void keyTyped(char typedChar, int keyCode)  {
        if(currentPage == Page.MODULES) {
            ((ModulesScreen)currentPage.getScreen()).key(typedChar, keyCode);
        }

        super.keyTyped(typedChar, keyCode);

        
    }

    @Override
    public void initGui() {
        window = new Window(900, 500);

        blurAnimation = new SimpleAnimation(5);
        scaleAnimation = new SimpleAnimation(0.7F);
        opacityAnimation = new SimpleAnimation(0F);

//        pageSelectorElements.forEach(el -> {
//            if(el.getParent().equals(currentPage)) {
//                page.setva(el.getY(), 150, Easings.QUAD_IN, true);
//            }
//        });

    }

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        if(AetheriumClient.getInstance().getModuleManager().getModule(MenuBlurModule.class).isEnabled()) {
            BlurShader.renderBlur(blurAnimation.getValue());
        }

        window = new Window(900, 500);

        int multiplier = 0;

        pageSelectorElements.clear();

        for (Page value : Page.values()) {
            pageSelectorElements.add(new PageSelectorElement(value, (int) (window.getX() + 10F), (int) (window.getY() + (window.getWidth() / 2 - ((Page.values().length / 2) * 160) + (50 * multiplier)))));
            multiplier = multiplier + 1;
        }

        NanoVG.nvgGlobalAlpha(vg, opacityAnimation.getValue());
        NanoVG.nvgSave(vg);
        float centerX = window.getX() + window.getWidth() / 2;
        float centerY = window.getY() + window.getHeight() / 2;
        NanoVG.nvgTranslate(vg, centerX, centerY);
        NanoVG.nvgScale(vg, (float) scaleAnimation.getValue(), (float) scaleAnimation.getValue());
        NanoVG.nvgTranslate(vg, -centerX, -centerY);
        blurAnimation.setAnimation(25F, 20);
        scaleAnimation.setAnimation(1, 20);
        opacityAnimation.setAnimation(1, 20);

        NanoVGHelper.getInstance().drawRoundedRect(window.getX(), window.getY(), window.getWidth(), window.getHeight(), 15,
                ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary(), 255));
        NanoVGHelper.getInstance().drawVariedRoundedRect(window.getX() + 60, window.getY(), window.getWidth() - 60, window.getHeight(), 0, 15, 15, 0,
                ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary(), 255));


        pageSelectorElements.forEach(el -> {
            if(el.getParent().equals(currentPage)) {
                pageElementAnimation.setAnimation(el.getY(), 20);
            }
        });

        NanoVGHelper.getInstance().drawRoundedRect(window.getX() + 10, (float)pageElementAnimation.getValue(), 40, 40, 10,
                ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1(), 255));

        BoundedRectangle boundedRectangle = new BoundedRectangle(window.getX(), window.getY() + window.getHeight() - 60, 60, 60);

        NanoVGHelper.getInstance().drawIcon(IconHelper.crop_alt, boundedRectangle.getX() + boundedRectangle.getW() / 2, boundedRectangle.getY() + boundedRectangle.getH() / 2, 20, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

        pageSelectorElements.forEach(pageSelectorElement -> pageSelectorElement.renderElement(mouseX, mouseY));

        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/logo.png"), window.getX() + 60 / 2 - 40 / 2, window.getY() + 60 / 2 - 40 / 2, 40, 35, 0);

        if(!currentPage.equals(Page.HOME)) {
            NanoVGHelper.getInstance().drawRect(window.getX() + 60, window.getY() + 55, window.getWidth() - 60, 2, ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary(), 100));
        }

        NanoVGHelper.getInstance().drawString(FontStorage.SEMI_BOLD, currentPage.name(), window.getX() + 75, window.getY() + 55 / 2 + 3.5F, 23, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        NanoVGHelper.getInstance().scissor(window.getX(), window.getY() + 58, window.getWidth(), window.getHeight() - 58);

        currentPage.getScreen().renderUI(vg, mouseX, mouseY);

        NanoVGHelper.getInstance().clearScissors();

        NanoVG.nvgRestore(vg);
        NanoVG.nvgGlobalAlpha(NanoVGWrapper.getVg(), 1);
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        pageSelectorElements.forEach(pageSelectorElement -> pageSelectorElement.mouseClicked(mouseX, mouseY, button));
        currentPage.getScreen().mousePressed(mouseX, mouseY, button);
        BoundedRectangle boundedRectangle = new BoundedRectangle(window.getX(), window.getY() + window.getHeight() - 60, 60, 60);
        if(PositionUtil.isRectHovered(boundedRectangle.getX(), boundedRectangle.getY(), boundedRectangle.getW(), boundedRectangle.getH(), mouseX, mouseY)) {
            Minecraft.getMinecraft().displayGuiScreen(new ScreenEditHud());
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        pageSelectorElements.forEach(pageSelectorElement -> pageSelectorElement.mouseReleased(mouseX, mouseY));
        currentPage.getScreen().mouseReleased(mouseX, mouseY);
    }
}