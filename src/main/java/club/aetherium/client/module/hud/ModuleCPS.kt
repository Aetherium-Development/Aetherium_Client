package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import org.lwjgl.input.Mouse

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "cps", category = IMetadata.Category.HUD)
class ModuleCPS : AbstractModule() {
    private val leftClicks: MutableList<Long> = ArrayList()
    private val rightClicks: MutableList<Long> = ArrayList()
    private var leftButtonPressed = false
    private var rightButtonPressed = false
    private var lastLeftClick: Long = 0
    private var lastRightClick: Long = 0
    override val text: String
        get() {
            val leftPressed = Mouse.isButtonDown(0)
            val rightPressed = Mouse.isButtonDown(1)
            if (leftPressed != leftButtonPressed) {
                lastLeftClick = System.currentTimeMillis()
                leftButtonPressed = leftPressed
                if (leftPressed) {
                    leftClicks.add(lastLeftClick)
                }
            }
            if (rightPressed != rightButtonPressed) {
                lastRightClick = System.currentTimeMillis()
                rightButtonPressed = rightPressed
                if (rightPressed) {
                    rightClicks.add(lastRightClick)
                }
            }
            return getCPS(leftClicks).toString() + " | " + getCPS(rightClicks) + " CPS"
        }

    private fun getCPS(clicks: MutableList<Long>): Int {
        val time = System.currentTimeMillis()
        clicks.removeIf { aLong: Long -> aLong + 1000 < time }
        return clicks.size
    }
}