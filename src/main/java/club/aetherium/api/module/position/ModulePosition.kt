package club.aetherium.api.module.position;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Getter
@AllArgsConstructor
public class ModulePosition {
    @Setter public float x, y, width, height;
}