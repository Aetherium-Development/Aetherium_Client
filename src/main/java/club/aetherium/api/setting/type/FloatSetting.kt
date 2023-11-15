package club.aetherium.api.setting.type

import club.aetherium.api.setting.Setting
import lombok.Getter

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
class FloatSetting(value: Float, @field:Getter val min: Float, @field:Getter val max: Float, key: String?) :
    Setting<Float?>(value, key) 