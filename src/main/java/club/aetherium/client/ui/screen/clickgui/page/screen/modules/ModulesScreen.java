package club.aetherium.client.ui.screen.clickgui.page.screen.modules;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.pos.BoundedRectangle;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.platform.Platform;
import club.aetherium.api.setting.Setting;
import club.aetherium.api.setting.config.*;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.font.IconHelper;
import club.aetherium.api.util.impl.render.PositionUtil;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.component.layout.GridBuilder;
import club.aetherium.client.ui.screen.clickgui.page.Page;
import club.aetherium.client.ui.screen.clickgui.page.element.SearchElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.MetaCategoryElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.ModuleElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.SettingElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl.*;
import lombok.Getter;
import lombok.Setter;
import org.lwjgl.input.Mouse;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * The frontend & backend for the Modules page on the ClickGUI.
 *
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Setter @Getter
public class ModulesScreen extends UIScreen {
    private Window window;
    private final ArrayList<ModuleElement> moduleElements = new ArrayList<>();
    private final ArrayList<MetaCategoryElement> catElements = new ArrayList<>();
    private final ArrayList<SettingElement<?>> settingElements = new ArrayList<>();

    private float scroll = 0.0f;
    private final SimpleAnimation scrollAnimation = new SimpleAnimation(0);
    private float scroll2 = 0.0f;
    private final SimpleAnimation scrollAnimation2 = new SimpleAnimation(0);

    private GridBuilder gridBuilder = new GridBuilder(250, 250, 30, 3);

    private SearchElement crackedLoginElement;
    private Module selectedModule;
    private ModuleCategory selected = ModuleCategory.ALL    ;

    private boolean hasInit = false;
    private boolean draggingScrollbar = false;
    private boolean wasMouseDown = false;

    private float scrollOffsetY = 0f;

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
        gridBuilder = new GridBuilder(280, 250, 30, 3);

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
        catElements.clear();

        if(selectedModule != null) {
            AtomicInteger multiplier = new AtomicInteger(0);
            final Setting<?>[] settingElement = {null};

            NanoVGHelper.getInstance().drawString(FontStorage.MEDIUM, selectedModule.getName(), window.getX() + 80, window.getY() + 80f, 25f, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, selectedModule.getDescription(), window.getX() + 80, window.getY() + 110f, 20f, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

            selectedModule.getSettings().forEach(s -> {
                if(s instanceof BooleanSetting) {
                    settingElements.add(new BooleanSettingElement((BooleanSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 170) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof ColorSetting) {
                    settingElements.add(new ColorSettingElement((ColorSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 170) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof FloatSetting) {
                    settingElements.add(new FloatSettingElement((FloatSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 170) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof KeybindSetting) {
                    settingElements.add(new KeybindSettingElement((KeybindSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 170) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof ModeSetting) {
                    settingElements.add(new ModeSettingElement((ModeSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 170) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof CellSetting) {
                    settingElements.add(new CellSettingElement((CellSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 170) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof CrosshairPreviewSetting) {
                    settingElements.add(new CrosshairPreviewElement((CrosshairPreviewSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 170) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                }

                settingElement[0] = s;
            });

            if (wheel < 0) {
                scroll2 -= 40;
            } else if (wheel > 0) {
                scroll2 += 40;
            }

            float totalScroll = ((window.getHeight() - 165f) - multiplier.get());

            if (scroll2 < totalScroll) {
                scroll2 = totalScroll;
            }

            if (scroll2 > 0) {
                scroll2 = 0;
            }

            scrollAnimation2.setAnimation(scroll2, 20);

            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, selectedModule.getName(), window.getX() + window.getWidth() - 45, window.getY() + 55 / 2 + 3.5F, 23, NanoVG.NVG_ALIGN_RIGHT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
            NanoVGHelper.getInstance().drawIcon(IconHelper.times, window.getX() + window.getWidth() - 25, window.getY() + 55 / 2 + 3.5F, 23, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
            NanoVGHelper.getInstance().scissor(window.getX(), window.getY() + 58, window.getWidth(), window.getHeight() - 58);

            BoundedRectangle boundedRectangle = new BoundedRectangle(window.getX() + window.getWidth() - 120, window.getY() + 82, 100, 40);
            NanoVGHelper.getInstance().drawRoundedRect(boundedRectangle.getX(), boundedRectangle.getY(), boundedRectangle.getW(), boundedRectangle.getH(), 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary());
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Back", boundedRectangle.getX() + boundedRectangle.getW() / 2, boundedRectangle.getY() + boundedRectangle.getH() / 2, 20f, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

            if(!wasMouseDown && Mouse.isButtonDown(0) && PositionUtil.isRectHovered(boundedRectangle.getX(), boundedRectangle.getY(), boundedRectangle.getW(), boundedRectangle.getH(), Mouse.getX(), Platform.getMouse().getY())) {
                selectedModule = null;
            } else if(Mouse.isButtonDown(0)) {
                wasMouseDown = true;
            }

            if(!Mouse.isButtonDown(0)) {
                wasMouseDown = false;
            }

            settingElements.forEach(el -> {
                NanoVGHelper.getInstance().scissor(window.getX(), (window.getY() + 170), window.getWidth(), window.getHeight() - 58);
                el.setY((int) (el.getY() + scrollAnimation2.getValue()));
                el.renderElement(mouseX, mouseY);
            });

            if(settingElements.isEmpty()) {
                NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "No settings found", window.getX() + 80, window.getY() + 180, 20f, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
            }
        } else {
            AtomicInteger multiplier = new AtomicInteger(0);


            float mp = 0;

            for (ModuleCategory value : ModuleCategory.values()) {
                catElements.add(new MetaCategoryElement(value, window.getX() + 80 + mp, window.getY() + 80f));
                mp += NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25f, value.getString()) + 30;
            }

                if(crackedLoginElement.actualText.isEmpty()) {
                    AetheriumClient.getInstance().getModuleManager().getModules().forEach(m -> {
                        if(!selected.equals(ModuleCategory.ALL)) {
                            if(selected.equals(m.getCategory())) {
                                ModuleElement element = new ModuleElement(m, (int) (window.getX() + 80 + gridBuilder.getOffsetX()), (int) (window.getY() + 120 + gridBuilder.getOffsetY()), gridBuilder.getWidth());
                                element.setHeight((int)gridBuilder.getHeight());
                                moduleElements.add(element);
                                multiplier.set(multiplier.get() + 1);
                                gridBuilder.increment();
                            }
                        } else {
                            ModuleElement element = new ModuleElement(m, (int) (window.getX() + 80 + gridBuilder.getOffsetX()), (int) (window.getY() + 120 + gridBuilder.getOffsetY()), gridBuilder.getWidth());
                            element.setHeight((int)gridBuilder.getHeight());
                            moduleElements.add(element);
                            multiplier.set(multiplier.get() + 1);
                            gridBuilder.increment();
                        }
                    });
                } else {
                    AetheriumClient.getInstance().getModuleManager().getModules().forEach(m -> {
                        if(!selected.equals(ModuleCategory.ALL)) {
                            if(selected.equals(m.getCategory())) {
                                if(m.getName().toLowerCase().contains(crackedLoginElement.actualText.toLowerCase())) {
                                    ModuleElement element = new ModuleElement(m, (int) (window.getX() + 80 + gridBuilder.getOffsetX()), (int) (window.getY() + 120 + gridBuilder.getOffsetY()), gridBuilder.getWidth());
                                    element.setHeight((int)gridBuilder.getHeight());
                                    moduleElements.add(element);
                                    multiplier.set(multiplier.get() + 1);
                                    gridBuilder.increment();
                                }
                            }
                        } else {
                            if(m.getName().toLowerCase().contains(crackedLoginElement.actualText.toLowerCase())) {
                                    ModuleElement element = new ModuleElement(m, (int) (window.getX() + 80 + gridBuilder.getOffsetX()), (int) (window.getY() + 120 + gridBuilder.getOffsetY()), gridBuilder.getWidth());
                                element.setHeight((int)gridBuilder.getHeight());
                                moduleElements.add(element);
                                multiplier.set(multiplier.get() + 1);
                                gridBuilder.increment();
                            }
                        }
                    });
                }

                if (wheel < 0) {
                    scroll -= 100;
                } else if (wheel > 0) {
                    scroll += 100;
                }
            int rowHeight = 250 + 30;

            int totalRows = (int) Math.ceil((float) moduleElements.size() / 3);

            float totalHeight = totalRows * rowHeight;

            float totalScroll = (totalHeight - (window.getHeight() - 120f)) * -1;

            if (scroll < totalScroll) {
                scroll = totalScroll;
            }

            if (scroll > 0) {
                scroll = 0;
            }
            scrollAnimation.setAnimation(scroll, 20);
            Rectangle scrollBar = new Rectangle((int) window.getX() + (int) window.getWidth() - 30, (int) window.getY() + 80, 15, (int) window.getHeight() - 100);
            NanoVGHelper.getInstance().drawRoundedRect(scrollBar.x, scrollBar.y, scrollBar.width, scrollBar.height, 7, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary());

//            int handleHeight = Math.max(20, (int) (scrollBar.height * 0.1));
            float handleHeight = Math.min((float)5.75f / moduleElements.size() * (window.getHeight() - 100), scrollBar.height);
            float handlePosition = (scrollAnimation.getValue() / totalScroll) * (scrollBar.height
                    - handleHeight);
            Rectangle scrollHandle = new Rectangle(scrollBar.x, scrollBar.y + Math.round(handlePosition), scrollBar.width, (int)handleHeight);
            NanoVGHelper.getInstance().drawRoundedRect(scrollHandle.x, scrollHandle.y, scrollHandle.width, scrollHandle.height, 7, AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1());

            if(!Mouse.isButtonDown(0)) {
                draggingScrollbar = false;
            }

            if(draggingScrollbar || PositionUtil.isRectHovered(scrollHandle.x, scrollHandle.y, scrollHandle.width, scrollHandle.height, mouseX, mouseY) && Mouse.isButtonDown(0)) {
                if(!draggingScrollbar) {
                    scrollOffsetY = mouseY - scrollHandle.y;
                }

                draggingScrollbar = true;

                float newHandlePosition = mouseY - scrollBar.y - scrollOffsetY;

                scroll = (newHandlePosition / (scrollBar.height - handleHeight)) * totalScroll;

                if (scroll < totalScroll) {
                    scroll = totalScroll;
                }

                if (scroll > 0) {
                    scroll = 0;
                }

                scrollAnimation.setAnimation(scroll, 20);

                NanoVGHelper.getInstance().drawRoundedRect(scrollHandle.x, scrollHandle.y, scrollHandle.width, scrollHandle.height, 7, AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1());
            }


            if(PositionUtil.isRectHovered(scrollBar.x, scrollBar.y, scrollBar.width, scrollBar.height, mouseX, mouseY) && Mouse.isButtonDown(0) && !draggingScrollbar) {
                float newHandlePosition = mouseY - scrollBar.y - handleHeight / 2;

                scroll = (newHandlePosition / (scrollBar.height - handleHeight)) * totalScroll;

                if (scroll < totalScroll) {
                    scroll = totalScroll;
                }

                if (scroll > 0) {
                    scroll = 0;
                }

                scrollAnimation.setAnimation(scroll, 20);

                NanoVGHelper.getInstance().drawRoundedRect(scrollHandle.x, scrollHandle.y, scrollHandle.width, scrollHandle.height, 7, AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1());
            }


            catElements.forEach(el -> {
                el.renderElement(mouseX, mouseY);
            });
            NanoVGHelper.getInstance().scissor(window.getX(), window.getY() + 120, window.getWidth(), window.getHeight() - 120);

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

            BoundedRectangle boundedRectangle = new BoundedRectangle(window.getX() + window.getWidth() - 30, window.getY() + 55 / 2, 32, 32);

            if(PositionUtil.isRectHovered(boundedRectangle.getX(), boundedRectangle.getY(), boundedRectangle.getW(), boundedRectangle.getH(), mouseX, mouseY)) {
                ((ModulesScreen)Page.MODULES.getScreen()).setSelectedModule(null);
            }
        } else {
            moduleElements.forEach(el -> {
                el.mouseClicked(mouseX, mouseY, button);
            });
            catElements.forEach(el -> {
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