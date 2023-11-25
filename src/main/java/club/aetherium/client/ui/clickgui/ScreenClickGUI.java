package club.aetherium.client.ui.clickgui;

import club.aetherium.api.ui.Screen;
import club.aetherium.api.ui.framework.AbstractComponent;
import club.aetherium.client.core.Aetherium;
import club.aetherium.client.lang.Translator;
import club.aetherium.client.render.UI;
import club.aetherium.client.render.animation.Easing;
import club.aetherium.client.render.animation.FloatFunction;
import club.aetherium.client.render.paint.Paint;
import club.aetherium.client.ui.clickgui.components.IconButtonComponent;
import club.aetherium.client.ui.clickgui.components.TextButtonComponent;
import club.aetherium.client.ui.clickgui.components.TextFieldComponent;
import net.minecraft.client.gui.GuiScreen;
import club.aetherium.client.render.util.NVGWrapper;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Supplier;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
public class ScreenClickGUI extends Screen {
    float x;
    float y;
    int width = 1150;
    int height = 650;

    GuiScreen previous;

    Paint ui = Paint.Companion.solid(Aetherium.themeManager.getUiTheme().getForeground());
    Paint sidebar = Paint.Companion.solid(Aetherium.themeManager.getUiTheme().getPrimary());
    Paint highlight = Paint.Companion.solid(Aetherium.themeManager.getUiTheme().getTertiary());

    List<AbstractComponent> container = new ArrayList<AbstractComponent>();

    float sidebarWidth = 80;
    float topbarHeight = 68;
    int tab = 0;

    //title animation variables
    float partialTab = 0;
    int fromTab = 0;
    int toTab = 0;
    public float animationProgress = 0;

    private TextFieldComponent searchField;
    public HashMap<Integer,List<AbstractComponent>> tabs = new HashMap<Integer,List<AbstractComponent>>();
    private FloatFunction customEasing;
    public ScreenClickGUI(GuiScreen previous, float x, float y) {
        this.x=x;
        this.y=y;
        this.previous = previous;
        Supplier<Easing> easing = () -> Easing.QUAD_OUT;
        customEasing = easing.get().func;
    }
    public ScreenClickGUI(GuiScreen previous)  {
        this.previous = previous;
        this.x = ((float)org.lwjgl.opengl.Display.getWidth()) / 2f - (width / 2f);
        this.y = ((float)org.lwjgl.opengl.Display.getHeight()) / 2f - (height / 2f);
        Supplier<Easing> easing = () -> Easing.QUAD_OUT;
        customEasing = easing.get().func;
    }
    public void init() {
        container.add(new TextButtonComponent(Translator.translate("shlickgui.donottranslatethisthereisliterallynoreasontotranslatethisthisshouldnotbechangedpleasekeepitasis"),x + 1107,y + 22, () -> {
            close();
        }));
        searchField = new TextFieldComponent("Search...", x + width - 305 - 60,y + (topbarHeight / 2) - ((float) 45/2),305,45,() -> {});
        container.add(searchField);
        List<AbstractComponent> placeholder = new ArrayList<AbstractComponent>();
        List<AbstractComponent> modulesContainer = new ArrayList<AbstractComponent>();
        tabs.put(0,modulesContainer);
        tabs.put(1,placeholder);
        tabs.put(2,placeholder);
        tabs.put(3,placeholder);

        int startY = height/2 - (tabs.size() * 70) / 2;
        for (int i = 0; i < tabs.size(); i++) {
            final int currentIteration = i;
            container.add(new IconButtonComponent(x + sidebarWidth/2 - 55/2,y + startY + (70 * i), () -> {
                titleAnimInit(currentIteration);
                tab = currentIteration;
            }));
        }
    }
    public void titleAnimInit(int newtab) {
        if (animationProgress == 0) {
            fromTab = tab;
            toTab = newtab;
        }
    }

    public void render(float x, float y, float asd) {
        refreshTitle();
        UI.INSTANCE.quad(this.x,this.y,width,height,25,ui,0f);
        UI.INSTANCE.quad(this.x,this.y,sidebarWidth,height,25,0,0,25,sidebar,0f);
        UI.INSTANCE.quad(this.x + sidebarWidth,this.y + topbarHeight,width - sidebarWidth,1,0,highlight,0f);
        NVGWrapper.INSTANCE.save();
        NVGWrapper.INSTANCE.intersectScissor(this.x,this.y,500,this.topbarHeight);
        for (int i = 0; i < tabs.size(); i++) {
            UI.INSTANCE.text(getTabName(i),this.x + 96,this.y + 23 + (i*topbarHeight) - (partialTab*topbarHeight),"medium",30, Color.WHITE,UI.Alignment.LEFT_TOP,0,0);
        }
        NVGWrapper.INSTANCE.restore();

        int sidebutton = 0;
        for (AbstractComponent component : container) {
            if (component instanceof IconButtonComponent) {
                if (sidebutton == tab) {
                    IconButtonComponent ibc = (IconButtonComponent) component;
                    ibc.setSelected(true);
                }
                sidebutton++;
            }
            component.render();
        }
    }
    public void click(float x, float y, int btn) {
        for (AbstractComponent component : container) {
            component.click(btn);
        }
    }
    public void release(float x, float y, int btn) {
        for (AbstractComponent component : container) {
            component.release();
        }
    }
    public void key(char character, int keycode) {
        for (AbstractComponent component : container) {
            component.key(character,keycode);
        }
    }
    public void close() {
        mc.currentScreen = previous;
        if (previous == null) {
            mc.setIngameFocus();
        }
        for (AbstractComponent component : container) {
            component.close();
        }
    }
    private String getTabName(int tab) {
        switch (tab) {
            case 0:
                return Translator.translate("clickgui.modules");
            case 1:
                return "example canada";
            case 2:
                return "example bullshit";
            case 3:
                return "exemple en francais";
        }
        return "smth got fucked up idk what to say man";
    }
    long lastTime = 0;
    //sets the partialTab variable based on the tab, fromTab, and toTab
    public void refreshTitle() {
        if (toTab != tab && animationProgress == 0 || animationProgress == 1) {
            fromTab = (int) partialTab;
            toTab = tab;
        }
        if (partialTab != toTab && animationProgress == 0 || animationProgress == 1) {
            animationProgress = 0;
        }
        if (partialTab != toTab) {
            animationProgress += (float) (System.currentTimeMillis() - lastTime) / (250f * Math.abs(toTab - fromTab));
            animationProgress = Math.min(animationProgress, 1);
        }
        float easedProgress = customEasing.get(animationProgress);
        partialTab = fromTab + (toTab - fromTab) * easedProgress;
        if (animationProgress >= 1) {
            partialTab = toTab;
        }
        lastTime = System.currentTimeMillis();
    }
}