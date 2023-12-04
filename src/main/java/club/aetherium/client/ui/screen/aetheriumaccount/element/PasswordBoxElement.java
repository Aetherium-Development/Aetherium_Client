package club.aetherium.client.ui.screen.aetheriumaccount.element;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.math.TimerUtil;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;
import org.lwjgl.nanovg.NanoVG;
import ru.hogoshi.Animation;
import ru.hogoshi.AnimationType;
import ru.hogoshi.util.Easings;

/**
 * @author refactoring
 * @date 09-11-2023
 * @project aetherium.client
 */
public class PasswordBoxElement extends UIElement {
    private int caretPos = 0;
    private final String text;
    public String actualText = "";
    private String rendering = "";
    private boolean selected = false;
    private boolean blink = false;
    private SimpleAnimation animation = new SimpleAnimation(0);
    private Animation animation1 = new Animation();
    private TimerUtil timer = new TimerUtil();

    public PasswordBoxElement(String text, float w, float x, float y) {
        setX((int)x);
        setY((int)y);
        setWidth((int)w);
        setHeight(50);
        this.text = text;
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedRect(getX(), getY(), getWidth(), getHeight(), 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary());
        float renderX = getX() + 15;

        if(selected) {
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, rendering, renderX, getY() + getHeight() / 2, 25, NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_LEFT, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
            NanoVGHelper.getInstance().drawString(FontStorage.SEMI_BOLD, "|", renderX + animation.getValue(), getY() + getHeight() / 2, 25, NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_LEFT,
                    ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground(), (int)animation1.getValue()));
            animation.setAnimation(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, rendering), 20);
        } else {
            if(rendering.isEmpty()) {
                NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, text, renderX, getY() + getHeight() / 2, 25, NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_LEFT, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary());
            } else {
                NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, rendering, renderX, getY() + getHeight() / 2, 25, NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_LEFT, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary());
            }
        }

        animation1.setEasing(Easings.CUBIC_IN);
        animation1.setType(AnimationType.EASING);

        if(animation1.isDone()) {
            if (blink) {
                animation1.animate(255, 0.3F);
                blink = false;
            } else {
                animation1.animate(0, 0.3F);
                blink = true;
            }
        }

        animation1.update();
    }

    public void keyTyped(int keyCode, char typedChar) {
        if(selected) {
            if(keyCode == Keyboard.KEY_BACK) {
                caretPos--;
                if(caretPos < 0) {
                    caretPos = 0;
                }
                actualText = actualText.substring(0, caretPos);
                rendering  = rendering.substring(0, caretPos);
            } else if(GuiScreen.isKeyComboCtrlV(keyCode)) {
                actualText = actualText.substring(0, caretPos) + GuiScreen.getClipboardString();
                String str = "*";
                rendering = rendering + new String(new char[GuiScreen.getClipboardString().length()]).replace("\0", str);
                caretPos += GuiScreen.getClipboardString().length();
            } else {
                char[] validCharacters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789.-_&".toCharArray();

                char code = '\n';

                for (char temp : validCharacters) {
                    if (typedChar == temp) {
                        code = typedChar;
                    }
                }

                if(code != '\n') {
                    actualText = actualText.substring(0, caretPos) + code;
                    rendering  = rendering.substring(0, caretPos) + "*";
                    caretPos++;
                }

                if(caretPos > 16) {
                    caretPos = 16;
                    actualText = actualText.substring(0, caretPos);
                    rendering  = rendering.substring(0, caretPos) + "*";
                }
            }
        }
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        if(mouseInside(mouseX, mouseY)) {
            selected = true;
        } else {
            selected = false;
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}