package club.aetherium.utils.movement

import club.aetherium.client.core.Aetherium
import club.aetherium.client.module.hud.ModuleToggleSprintSneak
import net.minecraft.client.Minecraft
import net.minecraft.client.entity.EntityPlayerSP
import net.minecraft.client.settings.GameSettings
import net.minecraft.potion.Potion
import net.minecraft.util.MovementInput
import java.text.DecimalFormat

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
class AetheriumMovementInput(private val gameSettings: GameSettings) : MovementInput() {
    private var sprint = false
    private val sneakWasPressed = 0
    private var sprintWasPressed = 0
    private var player: EntityPlayerSP? = null
    private var originalFlySpeed = -1.0f
    private var boostedFlySpeed = 1f
    private val mc: Minecraft
    override fun updatePlayerMoveState() {
        player = mc.thePlayer
        moveStrafe = 0.0f
        moveForward = 0.0f
        if (gameSettings.keyBindForward.isKeyDown) {
            moveForward++
        }
        if (gameSettings.keyBindBack.isKeyDown) {
            moveForward--
        }
        if (gameSettings.keyBindLeft.isKeyDown) {
            moveStrafe++
        }
        if (gameSettings.keyBindRight.isKeyDown) {
            moveStrafe--
        }
        jump = gameSettings.keyBindJump.isKeyDown
        sneak = gameSettings.keyBindSneak.isKeyDown
        if (sneak) {
            moveStrafe *= 0.3f
            moveForward *= 0.3f
        }
        if (Aetherium.moduleManager.getModule(ModuleToggleSprintSneak::class.java)!!.state()) {
            if (gameSettings.keyBindSprint.isKeyDown) {
                if (sprintWasPressed == 0) {
                    sprintWasPressed = if (sprint) {
                        -1
                    } else if (player?.capabilities?.isFlying!!) {
                        Aetherium.moduleManager.getModule(
                            ModuleToggleSprintSneak::class.java
                        )!!.keyHoldTicks + 1
                    } else {
                        1
                    }
                    sprint = !sprint
                } else if (sprintWasPressed > 0) {
                    sprintWasPressed++
                }
            } else {
                if (Aetherium.moduleManager.getModule(ModuleToggleSprintSneak::class.java)!!.keyHoldTicks > 0 && sprintWasPressed > Aetherium.moduleManager.getModule(
                        ModuleToggleSprintSneak::class.java
                    )!!.keyHoldTicks
                ) {
                    sprint = false
                }
                sprintWasPressed = 0
            }
        } else {
            sprint = false
        }
        if (sprint && moveForward == 1.0f && player?.onGround!! && !player?.isUsingItem()!! && !player?.isPotionActive(Potion.blindness)!!) {
            player?.setSprinting(true)
        }
        if (Aetherium.moduleManager.getModule(ModuleToggleSprintSneak::class.java)!!.flyBoost && player?.capabilities?.isCreativeMode!! && player?.capabilities?.isFlying!! && mc.renderViewEntity === player && sprint) {
            if (originalFlySpeed < 0.0f || player?.capabilities?.flySpeed != boostedFlySpeed) {
                originalFlySpeed = player?.capabilities?.flySpeed!!
            }
            boostedFlySpeed = originalFlySpeed * Aetherium.moduleManager.getModule(
                ModuleToggleSprintSneak::class.java
            )!!.flyBoostFactor
            player?.capabilities?.flySpeed = boostedFlySpeed
            if (sneak) {
                player?.motionY = player?.motionY?.minus(
                    0.15 * (Aetherium.moduleManager.getModule(
                        ModuleToggleSprintSneak::class.java
                    )!!.flyBoostFactor - 1.0f).toDouble()
                )!!
            }
            if (jump) {
                player?.motionY = player?.motionY?.plus(
                    0.15 * (Aetherium.moduleManager.getModule(
                        ModuleToggleSprintSneak::class.java
                    )!!.flyBoostFactor - 1.0f).toDouble()
                )!!
            }
        } else {
            if (player?.capabilities?.flySpeed == boostedFlySpeed) {
                player?.capabilities?.flySpeed = originalFlySpeed
            }
            originalFlySpeed = -1.0f
        }
    }

    init {
        mc = Minecraft.getMinecraft()
    }

    val displayText: String
        get() {
            var displayText = ""
            val isFlying = mc.thePlayer.capabilities.isFlying
            val isRiding = mc.thePlayer.isRiding
            val isHoldingSneak = gameSettings.keyBindSneak.isKeyDown
            val isHoldingSprint = gameSettings.keyBindSprint.isKeyDown
            if (isFlying) {
                displayText += if (originalFlySpeed > 0.0f) {
                    "[Flying (" + df.format((boostedFlySpeed / originalFlySpeed).toDouble()) + "x Boost)]  "
                } else {
                    "[Flying]  "
                }
            }
            if (isRiding) {
                displayText += "[Riding]  "
            } else if (sprint && !isFlying && !isRiding) {
                displayText += if (isHoldingSprint) {
                    "[Sprinting (Key Held)]  "
                } else {
                    "[Sprinting (Toggled)]  "
                }
            }
            return displayText.trim { it <= ' ' }
        }

    companion object {
        var INSTANCE = AetheriumMovementInput(Minecraft.getMinecraft().gameSettings)
        private val df = DecimalFormat("#.0")
    }
}