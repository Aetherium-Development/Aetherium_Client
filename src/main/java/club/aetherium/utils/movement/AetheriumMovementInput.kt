package club.aetherium.utils.movement

import club.aetherium.client.core.Aetherium
import club.aetherium.client.module.hud.ModuleToggleSprintSneak
import club.aetherium.client.module.misc.ModuleMotionBlur
import net.minecraft.client.Minecraft
import net.minecraft.client.entity.EntityPlayerSP
import net.minecraft.client.settings.GameSettings
import net.minecraft.potion.Potion
import net.minecraft.util.MovementInput

class AetheriumMovementInput constructor(gameSettings: GameSettings) : MovementInput() {

    private var sprint = false
    private val gameSettings: GameSettings
    private var sneakWasPressed = 0
    private var sprintWasPressed = 0
    private val player: EntityPlayerSP
    private val mc = Minecraft.getMinecraft()

    init {
        this.gameSettings = gameSettings
        this.player = mc.thePlayer
    }

    override fun updatePlayerMoveState() {
        val module = Aetherium.moduleManager.getModule(ModuleToggleSprintSneak::class.java)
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

        if (module?.state()?.equals(true) == true) {
            if (gameSettings.keyBindSneak.isKeyDown) {
                if (sneakWasPressed == 0) {
                    if (sneak) {
                        sneakWasPressed = -1
                    }
                    else if (player.isRiding || player.capabilities.isFlying) {
                        sneakWasPressed = module.keyHoldTicks + 1
                    } else {
                        sneakWasPressed = 1
                    }
                    sneak = !sneak
                }
                else if (sneakWasPressed > 0) {
                    sneakWasPressed++
                }
            }
            else if ((module.keyHoldTicks > 0) && (sneakWasPressed > module.keyHoldTicks)) {
                sneak = false
            }
            sneakWasPressed = 0
        } else {
            sneak = gameSettings.keyBindSneak.isKeyDown
        }

        if (sneak) {
            moveStrafe *= 0.3f
            moveForward *= 0.3f
        }

        if (module?.state()?.equals(true) == true) {
            if (gameSettings.keyBindSprint.isKeyDown) {
                if (sprintWasPressed == 0) {
                    if (sprint) {
                        sprintWasPressed = -1
                    } else if (player.capabilities.isFlying) {
                        sprintWasPressed = module.keyHoldTicks + 1
                    } else {
                        sprintWasPressed = 1
                    }
                }
                else if(sprintWasPressed > 0) {
                    sprintWasPressed++
                }
            } else {
                if ((module.keyHoldTicks > 0) && (sprintWasPressed > module.keyHoldTicks)) {
                    sprint = false
                }
                sprintWasPressed = 0
            }
        } else {
            sprint = false
        }

        if (sprint && moveForward == 1.0F && player.onGround && !player.isUsingItem && !player.isPotionActive(Potion.blindness)) {
            player.isSprinting = true
        }
    }

    public fun getDisplayText(): String {
        var displayText = ""

        var isFlying = mc.thePlayer.capabilities.isFlying
        var isHoldingSneak = gameSettings.keyBindSprint.isKeyDown
        var isHoldingSprint = gameSettings.keyBindSprint.isKeyDown

        if (isFlying) {
            displayText += "[Flying] "
        }

        if (sneak) {
            if (!isFlying) {
                if (isHoldingSneak) {
                    displayText += "[Sneaking (Key Held)] "
                } else {
                    displayText += "[Sneaking (Toggled)] "
                }
            }
        } else if (sprint && !isFlying) {
            if (isHoldingSprint) {
                displayText += "[Sprinting (Key Held)]"
            } else {
                displayText += "[Sprinting (Toggled)]"
            }
        }

        return displayText.trim()
    }
}