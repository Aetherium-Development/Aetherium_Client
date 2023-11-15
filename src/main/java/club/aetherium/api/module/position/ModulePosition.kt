package club.aetherium.api.module.position

import lombok.AllArgsConstructor
import lombok.Getter
import lombok.Setter

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
class ModulePosition(
    @Setter var x: Float,
    @Setter var y: Float,
    @Setter var width: Float,
    @Setter var height: Float
)
