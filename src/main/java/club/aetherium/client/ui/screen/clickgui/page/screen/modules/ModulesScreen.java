package club.aetherium.client.ui.screen.clickgui.page.screen.modules;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.pos.Bounding;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.setting.Setting;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.ColorSetting;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.api.setting.config.KeybindSetting;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.font.IconHelper;
import club.aetherium.api.util.impl.render.PositionUtil;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.screen.account.element.CrackedLoginElement;
import club.aetherium.client.ui.screen.clickgui.page.Page;
import club.aetherium.client.ui.screen.clickgui.page.element.SearchElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.ModuleElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.SettingElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl.BooleanSettingElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl.ColorSettingElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl.FloatSettingElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl.KeybindSettingElement;
import lombok.Setter;
import org.lwjgl.input.Mouse;
import org.lwjgl.nanovg.NanoVG;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Setter
public class ModulesScreen extends UIScreen {
    private Window window;
    private final ArrayList<ModuleElement> moduleElements = new ArrayList<>();
    private final ArrayList<SettingElement<?>> settingElements = new ArrayList<>();

    private float scroll = 0.0f;
    private final SimpleAnimation scrollAnimation = new SimpleAnimation(0);
    private float scroll2 = 0.0f;
    private final SimpleAnimation scrollAnimation2 = new SimpleAnimation(0);

    private SearchElement crackedLoginElement;

    private Module selectedModule;

    private boolean hasInit = false;
    public void key(char typedChar, int keyCode) {
        settingElements.forEach(settingElement -> {
            if(settingElement instanceof KeybindSettingElement) {
                ((KeybindSettingElement)settingElement).keyTyped(typedChar, keyCode);
            }
        });
        crackedLoginElement.keyTyped(keyCode, typedChar);
    }

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        window = new Window(900, 500);
        int wheel = Mouse.getDWheel();

        if(!hasInit) {
            hasInit = true;
            crackedLoginElement = new SearchElement("Search", 200, 0, 0);
        }

        crackedLoginElement.setWidth(250);
        crackedLoginElement.setHeight(40);
        crackedLoginElement.setX((int)window.getX() + (int)window.getWidth() - crackedLoginElement.getWidth() - 8);
        crackedLoginElement.setY((int)window.getY() + 8);

        moduleElements.clear();
        settingElements.clear();

        if(selectedModule != null) {
            AtomicInteger multiplier = new AtomicInteger(0);
            final Setting<?>[] settingElement = {null};

            selectedModule.getSettings().forEach(s -> {
                if(s instanceof BooleanSetting) {
                    settingElements.add(new BooleanSettingElement((BooleanSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 75F) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof ColorSetting) {
                    settingElements.add(new ColorSettingElement((ColorSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 75F) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof FloatSetting) {
                    settingElements.add(new FloatSettingElement((FloatSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 75F) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                }else if(s instanceof KeybindSetting) {
                    settingElements.add(new KeybindSettingElement((KeybindSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 75F) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                }

                settingElement[0] = s;
            });

            if (wheel < 0) {
                scroll2 -= 15;
            } else if (wheel > 0) {
                scroll2 += 15;
            }

            float totalScroll = ((window.getHeight() - 70f) - multiplier.get());


            if (scroll2 < totalScroll) {
                scroll2 = totalScroll;
            }

            if (scroll2 > 0) {
                scroll2 = 0;
            }

            scrollAnimation2.setAnimation(scroll2, 20);


            settingElements.forEach(el -> {
                el.setY((int) (el.getY() + scrollAnimation2.getValue()));
                el.renderElement(mouseX, mouseY);
            });

            NanoVGHelper.getInstance().clearScissors();
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, selectedModule.getName(), window.getX() + window.getWidth() - 45, window.getY() + 55 / 2 + 3.5F, 23, NanoVG.NVG_ALIGN_RIGHT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
            NanoVGHelper.getInstance().drawIcon(IconHelper.times, window.getX() + window.getWidth() - 25, window.getY() + 55 / 2 + 3.5F, 23, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
            NanoVGHelper.getInstance().scissor(window.getX(), window.getY() + 58, window.getWidth(), window.getHeight() - 58);
        } else {
            AtomicInteger multiplier = new AtomicInteger(0);

            if(crackedLoginElement.actualText.isEmpty()) {
                AetheriumClient.getInstance().getModuleManager().getModules().forEach(m -> {
                    moduleElements.add(new ModuleElement(m, (int) (window.getX() + 80), (int) (window.getY() + 80F + (90F * multiplier.get())), window.getWidth() - 105));
                    multiplier.set(multiplier.get() + 1);
                });
            } else {
                AetheriumClient.getInstance().getModuleManager().getModules().forEach(m -> {
                    if(m.getName().toLowerCase().contains(crackedLoginElement.actualText.toLowerCase())) {
                        moduleElements.add(new ModuleElement(m, (int) (window.getX() + 80), (int) (window.getY() + 80F + (90F * multiplier.get())), window.getWidth() - 105));
                        multiplier.set(multiplier.get() + 1);
                    }
                });
            }

            if (wheel < 0) {
                scroll -= 70;
            } else if (wheel > 0) {
                scroll += 70;
            }

            float totalScroll = (moduleElements.size() - 6) * 90 * -1;

            if (scroll < totalScroll) {
                scroll = totalScroll;
            }

            if (scroll > 0) {
                scroll = 0;
            }

            scrollAnimation.setAnimation(scroll, 20);

            moduleElements.forEach(el -> {
                el.setY(el.getY() + (int)scrollAnimation.getValue());
                el.renderElement(mouseX, mouseY);
            });

            NanoVGHelper.getInstance().clearScissors();
            crackedLoginElement.renderElement(mouseX, mouseY);
            NanoVGHelper.getInstance().scissor(window.getX(), window.getY() + 58, window.getWidth(), window.getHeight() - 58);
        }
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        if(selectedModule != null) {
            settingElements.forEach(el -> {
                el.mouseClicked(mouseX, mouseY, button);
            });

            Bounding bounding = new Bounding(window.getX() + window.getWidth() - 30, window.getY() + 55 / 2, 32, 32);

            if(PositionUtil.isRectHovered(bounding.getX(), bounding.getY(), bounding.getW(), bounding.getH(), mouseX, mouseY)) {
                ((ModulesScreen)Page.MODULES.getScreen()).setSelectedModule(null);
            }
        } else {
            moduleElements.forEach(el -> {
                el.mouseClicked(mouseX, mouseY, button);
            });

            if(crackedLoginElement != null) {
                crackedLoginElement.mouseClicked(mouseX, mouseY, button);
            }
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        if(selectedModule != null) {
            settingElements.forEach(el -> {
                el.mouseReleased(mouseX, mouseY);
            });
        } else {
            moduleElements.forEach(el -> {
                el.mouseReleased(mouseX, mouseY);
            });

            if(crackedLoginElement != null) {
                crackedLoginElement.mouseReleased(mouseX, mouseY);
            }
        }
    }
}