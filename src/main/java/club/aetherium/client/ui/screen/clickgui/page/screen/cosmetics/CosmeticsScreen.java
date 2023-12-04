package club.aetherium.client.ui.screen.clickgui.page.screen.cosmetics;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.cosmetics.element.CategoryElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.cosmetics.element.CosmeticElement;
import org.lwjgl.input.Mouse;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class CosmeticsScreen extends UIScreen {
    private float scroll = 0.0f;
    private final SimpleAnimation scrollAnimation = new SimpleAnimation(0);
    private Window window;
    private String selectedCosmetic = "Cape";
    private final ArrayList<CosmeticElement> cosmeticElements = new ArrayList<>();
    private final ArrayList<CategoryElement> catElements = new ArrayList<>();

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        window = new Window(0, 0);
        int wheel = Mouse.getDWheel();
        AtomicInteger multiplier = new AtomicInteger(0);

        cosmeticElements.clear();
        catElements.clear();

        int mp = 0;
        catElements.add(new CategoryElement("Cape", window.getX() + 80 + mp, window.getY() + 80f));
        mp += (int) (NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25f, "Cape") + 30);
        catElements.add(new CategoryElement("Bandana", window.getX() + 80 + mp, window.getY() + 80f));
        mp += (int) (NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25f, "Bandana") + 30);
        catElements.add(new CategoryElement("Bunny Ears", window.getX() + 80 + mp, window.getY() + 80f));

        mp = 0;
        if(selectedCosmetic.equals("Cape")) {
            cosmeticElements.add(new CosmeticElement("Cape", "", window.getX() + 80 + mp, window.getY() + 120f + multiplier.get(), true));
            mp += 100f;
//            for(String cape : AetheriumClient.getInstance().getSocketClient().getSelfCapeList()) {
//                cosmeticElements.add(new CosmeticElement("Cape", cape, window.getX() + 80 + mp, window.getY() + 120f + multiplier.get(), false));
//                mp += 100f;
//            }
        }
        else if(selectedCosmetic.equals("Bandana")) {
            cosmeticElements.add(new CosmeticElement("Bandana", "", window.getX() + 80 + mp, window.getY() + 120f + multiplier.get(), true));
            mp += 100f;
//            for(String bandana : AetheriumClient.getInstance().getSocketClient().getSelfBandanaList()) {
//                cosmeticElements.add(new CosmeticElement("Bandana", bandana, window.getX() + 80 + mp, window.getY() + 120f + multiplier.get(), false));
//                mp += 100f;
//            }
        }
        else if(selectedCosmetic.equals("Bunny Ears")) {
            cosmeticElements.add(new CosmeticElement("Bunny Ears", "", window.getX() + 80 + mp, window.getY() + 120f + multiplier.get(), true));
            mp += 100f;
//            if(AetheriumClient.getInstance().getSocketClient().isBunnyEars()) {
//                cosmeticElements.add(new CosmeticElement("Bunny Ears", "default", window.getX() + 80 + mp, window.getY() + 120f + multiplier.get(), false));
//            }
        }

        if (wheel < 0) {
            scroll -= 15;
        } else if (wheel > 0) {
            scroll += 15;
        }

        float totalScroll = ((window.getHeight() - 70f) - multiplier.get());

        if (scroll < totalScroll) {
            scroll = totalScroll;
        }

        if (scroll > 0) {
            scroll = 0;
        }

        scrollAnimation.setAnimation(scroll, 20);

        catElements.forEach(el -> {
            el.renderElement(mouseX, mouseY);
        });
        NanoVGHelper.getInstance().scissor(window.getX(), window.getY() + 120, window.getWidth(), window.getHeight() - 120);
        cosmeticElements.forEach(el -> {
            el.setY(el.getY() + (int)scrollAnimation.getValue());
            el.renderElement(mouseX, mouseY);
        });
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        catElements.forEach(el -> {
            el.mouseClicked(mouseX, mouseY, button);
        });
        cosmeticElements.forEach(cl -> {
            if(cl.getCosmetic().equals(selectedCosmetic)) {
                cl.mouseClicked(mouseX, mouseY, button);
            }
        });
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        catElements.forEach(el -> {
            el.mouseReleased(mouseX, mouseY);
        });
        cosmeticElements.forEach(cl -> {
            if(cl.getCosmetic().equals(selectedCosmetic)) {
                cl.mouseReleased(mouseX, mouseY);
            }
        });
    }

    public String getSelected() {
        return this.selectedCosmetic;
    }

    public void setSelected(String selectedCosmetic) {
        this.selectedCosmetic = selectedCosmetic;
    }

    public void setScroll(float scroll2) {
        this.scroll = scroll2;
    }
}
