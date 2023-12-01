package club.aetherium.api.cosmetic.loader;

import org.lwjgl.util.vector.Vector3f;

import java.util.HashMap;
import java.util.Map;

/**
 * @author refactoring
 */
public class MTL {

    private final Map<String, Obj.Material> materials;

    public MTL() {
        this.materials = new HashMap<>();
    }

    public void addMaterial(String name, Vector3f diffuseColor, float shininess) {
        materials.put(name, new Obj.Material(name, diffuseColor, shininess));
    }

    public Obj.Material getMaterial(String name) {
        return materials.get(name);
    }
}
