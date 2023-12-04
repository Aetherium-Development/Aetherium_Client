package club.aetherium.api.cosmetics;

import lombok.Getter;

import java.util.ArrayList;

/**
 * @author refactoring
 */
@Getter
public class CosmeticsManager {
    private final ArrayList<Cosmetic> cosmetics = new ArrayList<>();

    public void register(Cosmetic cosmetic) {
        cosmetics.add(cosmetic);
    }
}
