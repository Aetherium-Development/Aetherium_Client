package club.aetherium.client.ui.screen.modern;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.client.ui.framework.modern.Component;
import club.aetherium.client.ui.framework.modern.color.InterfaceColor;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.w3c.dom.Document;

import java.awt.*;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author refactoring
 */
public class DropdownList extends Component{
    public DropdownList(float x, float y, float width, float height) {
        super(x, y, width, height);
    }

    @Override
    public void render() {
        ArrayList<String> dropDownEl = new ArrayList<>();
        dropDownEl.add("Test");
        dropDownEl.add("Test1");
        dropDownEl.add("Test2");
        dropDownEl.add("Test3");
        dropDownEl.add("Test4");
        dropDownEl.add("Test5");
        dropDownEl.add("Test6");
        dropDownEl.add("Test7");
        dropDownEl.add("Test8");
        dropDownEl.add("Test9");
        dropDownEl.add("Test10");
        dropDownEl.add("Test11");
        dropDownEl.add("Test12");
        dropDownEl.add("Test13");
        dropDownEl.add("Test14");

        NanoVGHelper.getInstance().drawRoundedRect(getX(), getY(), getWidth(), getHeight(), 10, InterfaceColor.GRAY_600);
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Dropdown List", getX() + getWidth() / 2, getY() + 25, 25, NanoVGHelper.Alignment.CENTER, InterfaceColor.WHITE);

        if(getHeight() == dropDownEl.size() * 44) {
            for (int i = 0; i < dropDownEl.size(); i++) {
                float elementY = getY() + 90 + ((i - 1) * 40);

                NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, dropDownEl.get(i), getX() + getWidth() / 2, elementY + 20, 25, NanoVGHelper.Alignment.CENTER, InterfaceColor.WHITE);
                NanoVGHelper.getInstance().drawStrokedRound(getX(), elementY, getWidth(), 40, 10, new Color(InterfaceColor.WHITE, true));
            }
        }
    }

    @Override
    public void handleInput() {
        ArrayList<String> dropDownEl = new ArrayList<>();
        dropDownEl.add("Test");
        dropDownEl.add("Test1");
        dropDownEl.add("Test2");
        dropDownEl.add("Test3");
        dropDownEl.add("Test4");
        dropDownEl.add("Test5");
        dropDownEl.add("Test6");
        dropDownEl.add("Test7");
        dropDownEl.add("Test8");
        dropDownEl.add("Test9");
        dropDownEl.add("Test10");
        dropDownEl.add("Test11");
        dropDownEl.add("Test12");
        dropDownEl.add("Test13");
        dropDownEl.add("Test14");

        if(isMouseOver(Mouse.getX(), Display.getHeight() - Mouse.getY())) {
            if(getHeight() == dropDownEl.size() * 44) {
                setHeight(50);

                for (int i = 0; i < dropDownEl.size(); i++) {
                    float elementY = getY() + 90 + ((i - 1) * 40);
                    if (Mouse.getY() >= elementY && Display.getHeight() - Mouse.getY() <= elementY + 40) {
                        System.out.println(dropDownEl.get(i));
                        break;
                    }
                }
            } else {
                setHeight(dropDownEl.size() * 44);
            }
        }
    }
}
