package club.aetherium.api.module

import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.api.module.position.ModulePosition
import club.aetherium.api.setting.Setting
import club.aetherium.client.lang.Translator.translate
import club.aetherium.client.render.UI
import club.aetherium.client.render.UI.quad
import club.aetherium.client.render.UI.text
import club.aetherium.client.render.UI.textWidth
import club.aetherium.client.render.paint.Paint.Companion.solid
import lombok.Getter
import lombok.Setter
import net.minecraft.client.Minecraft
import org.lwjgl.input.Mouse
import org.lwjgl.opengl.Display
import java.awt.Color

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Getter
@Setter
abstract class AbstractModule {
    val position = ModulePosition(20f, 20f, 0f, 0f)
    private val key = this.javaClass.getAnnotation(IMetadata::class.java).key
    private val category = this.javaClass.getAnnotation(
        IMetadata::class.java
    ).category
    private var state = true
    protected val mc = Minecraft.getMinecraft()
    val settings = HashMap<String?, Setting<*>>()

    init {
        setState(true)
    }

    open val text: String
        get() = ""

    fun <T : Setting<*>?> addSetting(setting: T): T {
        settings[setting?.name] = setting!!
        return setting
    }

    fun setState(state: Boolean) {
        this.state = state
        onState(state)
    }

    fun onState(state: Boolean) {}
    fun render() {
        if (text.isEmpty()) return
        if (!state()) return
        val text = text
        val width = textWidth(text, "medium", 25f)
        position.width = width + 25f
        position.height = 45f
        quad(
            position.x,
            position.y,
            position.width,
            position.height,
            10f,
            solid(Color(0, 0, 0, 90)),
            0f
        )
        text(
            text,
            position.x + position.width / 2f,
            position.y + position.height / 2f + 1,
            "medium",
            25f,
            Color.WHITE,
            UI.Alignment.CENTER_MIDDLE,
            0f,
            0f
        )
    }

    fun hovered(): Boolean {
        val x = position.x
        val y = position.y
        val width = position.width
        val height = position.height
        return x <= Mouse.getX() && Mouse.getX() <= x + width && y <= Display.getHeight() - Mouse.getY() && Display.getHeight() - Mouse.getY() <= y + height
    }

    val name: String
        get() = translate("module.name.$key")
    val description: String
        get() = translate("module.description.$key")

    fun toggleState(): Boolean {
        state = !state
        return state
    }

    fun state(): Boolean {
        return state
    }
}