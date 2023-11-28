package club.aetherium.client.ui.screen.clickgui;

import club.aetherium.api.module.pos.Bounding;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.theme.PrimaryTheme;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.font.IconHelper;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.PositionUtil;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.api.util.impl.render.WindowUtil;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.api.util.impl.render.shader.BlurShader;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.screen.clickgui.page.Page;
import club.aetherium.client.ui.screen.clickgui.page.element.PageSelectorElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.ModulesScreen;
import club.aetherium.client.ui.screen.hudeditor.HudEditor;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Mouse;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.util.Display;
import ru.hogoshi.Animation;
import ru.hogoshi.util.Easings;

import java.awt.*;
import java.io.IOException;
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
        BlurShader.renderBlur(blurAnimation.getValue());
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
        blurAnimation.setAnimation(25F, 15);
        scaleAnimation.setAnimation(1, 15);
        opacityAnimation.setAnimation(1, 15);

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

        Bounding bounding = new Bounding(window.getX(), window.getY() + window.getHeight() - 60, 60, 60);

        NanoVGHelper.getInstance().drawIcon(IconHelper.crop_alt, bounding.getX() + bounding.getW() / 2, bounding.getY() + bounding.getH() / 2, 20, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

        if(dragging) {
            WindowUtil.setX(mouseX - WindowUtil.getOX());
            WindowUtil.setY(mouseY - WindowUtil.getOY());
        }
        // +-
        pageSelectorElements.forEach(pageSelectorElement -> pageSelectorElement.renderElement(mouseX, mouseY));
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "A", window.getX() + 60 / 2, window.getY() + 60 / 2, 25, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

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
        Bounding topBarBounding = new Bounding(window.getX(), window.getY(), window.getWidth(), 55);
        if(PositionUtil.isRectHovered(topBarBounding.getX(), topBarBounding.getY(), topBarBounding.getW(), topBarBounding.getH(), mouseX, mouseY) && Mouse.isButtonDown(0)) {
            WindowUtil.setOX(mouseX - window.getX());
            WindowUtil.setOY(mouseY - window.getY());
            dragging = true;
        }
        Bounding bounding = new Bounding(window.getX(), window.getY() + window.getHeight() - 60, 60, 60);
        if(PositionUtil.isRectHovered(bounding.getX(), bounding.getY(), bounding.getW(), bounding.getH(), mouseX, mouseY)) {
            Minecraft.getMinecraft().displayGuiScreen(new HudEditor());
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        pageSelectorElements.forEach(pageSelectorElement -> pageSelectorElement.mouseReleased(mouseX, mouseY));
        currentPage.getScreen().mouseReleased(mouseX, mouseY);
        dragging = false;
    }
}