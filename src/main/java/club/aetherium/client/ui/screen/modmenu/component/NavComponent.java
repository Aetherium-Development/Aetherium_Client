package club.aetherium.client.ui.screen.modmenu.component;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.component.abstraction.AbstractComponent;
import club.aetherium.client.ui.screen.modmenu.ModMenu;
import club.aetherium.client.ui.screen.modmenu.category.CategoryEnum;

import java.io.IOException;

/**
 * @author refactoring
 * @date 10-11-2023
 * @project aether
 */
public class NavComponent extends AbstractComponent {
    private final CategoryEnum parent;

    private SimpleAnimation animation = new SimpleAnimation(0);

    public NavComponent(CategoryEnum parent, float x, float y, float width, float height) {
        super(x, y, width, height);
        this.parent = parent;
        animation = parent.animation;
    }

    @Override
    public void render(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedRect(getX(), getY(), getWidth(), getHeight(), 10,
                ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary(), (int) (animation.getValue())));

        if(isHovered(mouseX, mouseY)) {
            animation.setAnimation(160, 15);
        } else {
            animation.setAnimation(100, 15);
        }

        if(ModMenu.getInstance().getPage().name().equals(parent.name())) {
            animation.setAnimation(240, 15);
        }
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if(isHovered(mouseX, mouseY) && mouseButton == 0) {
            ModMenu.getInstance().setPage(parent);
            System.out.println("ffff");
        }
    }
}