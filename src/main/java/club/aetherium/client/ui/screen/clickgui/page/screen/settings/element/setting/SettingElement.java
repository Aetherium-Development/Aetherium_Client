package club.aetherium.client.ui.screen.clickgui.page.screen.settings.element.setting;

import club.aetherium.api.setting.Setting;
import club.aetherium.client.ui.framework.UIElement;
import lombok.Getter;

/**
 * @author refactoring
 * @date 02-11-2023
 * @project Aetherium_Client
 */
@Getter
public abstract class SettingElement<T extends Setting<?>> extends UIElement {
    private final T parent;

    public SettingElement(T parent) {
        this.parent = parent;
    }
}