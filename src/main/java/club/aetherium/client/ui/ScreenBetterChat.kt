package club.aetherium.client.ui

import club.aetherium.client.core.Aetherium.bus
import club.aetherium.client.event.EventChat
import club.aetherium.client.module.hud.ModuleChat
import club.aetherium.utils.MathUtil
import com.google.common.collect.Lists
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.*
import net.minecraft.client.renderer.GlStateManager
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent
import net.minecraft.util.MathHelper
import org.apache.logging.log4j.LogManager
import kotlin.math.min

class ScreenBetterChat(private val mc: Minecraft) : GuiNewChat(mc) {
    /**
     * A list of messages previously sent through the chat GUI
     */
    private val sentMessages: MutableList<String> = Lists.newArrayList()

    /**
     * Chat lines to be displayed in the chat box
     */
    private val chatLines: MutableList<ChatLine> = Lists.newArrayList()

    /**
     * List of the ChatLines currently drawn
     */
    private val drawnChatLines: MutableList<ChatLine> = Lists.newArrayList()
    private var scrollPos = 0
    private var isScrolled = false
    var configuring = false
    override fun drawChat(updateCounter: Int) {
        if (configuring) return
        if (prevMillis == -1L) {
            prevMillis = System.currentTimeMillis()
            return
        }
        val current = System.currentTimeMillis()
        val diff = current - prevMillis
        prevMillis = current
        updatePercentage(diff)
        var t = percentComplete
        var percent = 1 - --t * t * t * t
        percent = MathUtil.clamp(percent.toDouble(), 0.0, 1.0)
        if (this.mc.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN) {
            val i = this.lineCount
            val j = this.drawnChatLines.size
            val f = this.mc.gameSettings.chatOpacity * 0.9f + 0.1f
            if (j > 0) {
                var flag = false
                if (this.chatOpen) {
                    flag = true
                }
                val f1 = this.chatScale
                val k = MathHelper.ceiling_double_int((this.chatWidth.toFloat() / f1).toDouble())
                GlStateManager.pushMatrix()
                if (ModuleChat.INSTANCE.state() && ModuleChat.INSTANCE.smoothChat!!.value!! && !this.isScrolled) GlStateManager.translate(
                    2.0f,
                    8.0f + (9 - 9 * percent) * f1,
                    0.0f
                ) else GlStateManager.translate(2.0f, 8.0f, 0.0f)
                GlStateManager.scale(f1, f1, 1.0f)
                var l = 0
                var i1 = 0
                while (i1 + this.scrollPos < this.drawnChatLines.size && i1 < i) {
                    val chatline = this.drawnChatLines[i1 + this.scrollPos]
                    if (chatline != null) {
                        val j1 = updateCounter - chatline.updatedCounter
                        if (j1 < 200 || flag) {
                            var d0 = j1.toDouble() / 200.0
                            d0 = 1.0 - d0
                            d0 = d0 * 10.0
                            d0 = MathHelper.clamp_double(d0, 0.0, 1.0)
                            d0 = d0 * d0
                            var l1 = (255.0 * d0).toInt()
                            if (flag) {
                                l1 = 255
                            }
                            l1 = (l1.toFloat() * f).toInt()
                            ++l
                            if (l1 > 3) {
                                val i2 = 0
                                val j2 = -i1 * 9
                                val color = l1 / 2 shl 24
                                drawRect(
                                    -2,
                                    j2 - 9,
                                    i2 + k + 4,
                                    j2,
                                    if (ModuleChat.INSTANCE.state()) ModuleChat.INSTANCE.color!!.value!!.rgb else color
                                )
                                val s = chatline.chatComponent.formattedText
                                GlStateManager.enableBlend()
                                if (ModuleChat.INSTANCE.state() && ModuleChat.INSTANCE.smoothChat!!.value!! && i1 <= newLines) {
                                    this.mc.fontRendererObj.drawString(
                                        s,
                                        0f,
                                        (j2 - 8).toFloat(),
                                        16777215 + ((l1 * percent).toInt() shl 24),
                                        ModuleChat.INSTANCE.state() && ModuleChat.INSTANCE.shadow!!.value!!
                                    )
                                } else {
                                    this.mc.fontRendererObj.drawString(
                                        s,
                                        i2.toFloat(),
                                        (j2 - 8).toFloat(),
                                        16777215 + (l1 shl 24),
                                        ModuleChat.INSTANCE.state() && ModuleChat.INSTANCE.shadow!!.value!!
                                    )
                                }
                                GlStateManager.disableAlpha()
                                GlStateManager.disableBlend()
                            }
                        }
                    }
                    ++i1
                }
                if (flag) {
                    val k2 = this.mc.fontRendererObj.FONT_HEIGHT
                    GlStateManager.translate(-3.0f, 0.0f, 0.0f)
                    val l2 = j * k2 + j
                    val i3 = l * k2 + l
                    val j3 = this.scrollPos * i3 / j
                    val k1 = i3 * i3 / l2
                    if (l2 != i3) {
                        val k3 = if (j3 > 0) 170 else 96
                        val l3 = if (this.isScrolled) 13382451 else 3355562
                        drawRect(0, -j3, 2, -j3 - k1, l3 + (k3 shl 24))
                        drawRect(2, -j3, 1, -j3 - k1, 13421772 + (k3 shl 24))
                    }
                }
                GlStateManager.popMatrix()
            }
        }
    }

    /**
     * Clears the chat.
     */
    fun clearChatMessages(p_146231_1_: Boolean) {
        this.drawnChatLines.clear()
        this.chatLines.clear()
        if (p_146231_1_) {
            this.sentMessages.clear()
        }
    }

    override fun printChatMessage(chatComponent: IChatComponent) {
        val event = EventChat(chatComponent)
        bus.publish(event)
        if (!event.cancelled) {
            printChatMessageWithOptionalDeletion(chatComponent, 0)
        }
    }

    /**
     * prints the ChatComponent to Chat. If the ID is not 0, deletes an existing Chat Line of that ID from the GUI
     */
    override fun printChatMessageWithOptionalDeletion(chatComponent: IChatComponent, chatLineId: Int) {
        percentComplete = 0.0f
        setChatLine(chatComponent, chatLineId, this.mc.ingameGUI.updateCounter, false)
        LOGGER.info(
            "[CHAT] {}",
            chatComponent.unformattedText.replace("\r".toRegex(), "\\\\r").replace("\n".toRegex(), "\\\\n") as Any
        )
    }

    private fun setChatLine(chatComponent: IChatComponent, chatLineId: Int, updateCounter: Int, displayOnly: Boolean) {
        if (chatLineId != 0) {
            deleteChatLine(chatLineId)
        }
        val i = MathHelper.floor_float(this.chatWidth.toFloat() / this.chatScale)
        val list = GuiUtilRenderComponents.splitText(chatComponent, i, this.mc.fontRendererObj, false, false)
        val flag = this.chatOpen
        newLines = list.size - 1
        for (itextcomponent in list) {
            if (flag && this.scrollPos > 0) {
                this.isScrolled = true
                scroll(1)
            }
            this.drawnChatLines.add(0, ChatLine(updateCounter, itextcomponent, chatLineId))
        }
        while (this.drawnChatLines.size > 100) {
            this.drawnChatLines.removeAt(this.drawnChatLines.size - 1)
        }
        if (!displayOnly) {
            this.chatLines.add(0, ChatLine(updateCounter, chatComponent, chatLineId))
            while (this.chatLines.size > 100) {
                this.chatLines.removeAt(this.chatLines.size - 1)
            }
        }
    }

    override fun refreshChat() {
        this.drawnChatLines.clear()
        resetScroll()
        for (i in this.chatLines.indices.reversed()) {
            val chatline = this.chatLines[i]
            setChatLine(chatline.chatComponent, chatline.chatLineID, chatline.updatedCounter, true)
        }
    }

    /**
     * Gets the list of messages previously sent through the chat GUI
     */
    override fun getSentMessages(): List<String> {
        return this.sentMessages
    }

    /**
     * Adds this string to the list of sent messages, for recall using the up/down arrow keys
     */
    override fun addToSentMessages(message: String) {
        if (this.sentMessages.isEmpty() || this.sentMessages[this.sentMessages.size - 1] != message) {
            this.sentMessages.add(message)
        }
    }

    /**
     * Resets the chat scroll (executed when the GUI is closed, among others)
     */
    override fun resetScroll() {
        this.scrollPos = 0
        this.isScrolled = false
    }

    /**
     * Scrolls the chat by the given number of lines.
     */
    override fun scroll(amount: Int) {
        this.scrollPos += amount
        val i = this.drawnChatLines.size
        if (this.scrollPos > i - this.lineCount) {
            this.scrollPos = i - this.lineCount
        }
        if (this.scrollPos <= 0) {
            this.scrollPos = 0
            this.isScrolled = false
        }
    }

    /**
     * Gets the chat component under the mouse
     */
    override fun getChatComponent(mouseX: Int, mouseY: Int): IChatComponent? {
        return if (!this.chatOpen) {
            null
        } else {
            val scaledresolution = ScaledResolution(this.mc)
            val i = scaledresolution.scaleFactor
            val f = this.chatScale
            var j = mouseX / i - 2
            var k = mouseY / i - 40
            j = MathHelper.floor_float(j.toFloat() / f)
            k = MathHelper.floor_float(k.toFloat() / f)
            if (j >= 0 && k >= 0) {
                val l = min(this.lineCount.toDouble(), this.drawnChatLines.size.toDouble()).toInt()
                if (j <= MathHelper.floor_float(this.chatWidth.toFloat() / this.chatScale) && k < this.mc.fontRendererObj.FONT_HEIGHT * l + l) {
                    val i1 = k / this.mc.fontRendererObj.FONT_HEIGHT + this.scrollPos
                    if (i1 >= 0 && i1 < this.drawnChatLines.size) {
                        val chatline = this.drawnChatLines[i1]
                        var j1 = 0
                        for (itextcomponent in chatline.chatComponent) {
                            if (itextcomponent is ChatComponentText) {
                                j1 += this.mc.fontRendererObj.getStringWidth(
                                    GuiUtilRenderComponents.func_178909_a(
                                        itextcomponent.getUnformattedText(), false
                                    )
                                )
                                if (j1 > j) {
                                    return itextcomponent
                                }
                            }
                        }
                    }
                    null
                } else {
                    null
                }
            } else {
                null
            }
        }
    }

    /**
     * Returns true if the chat GUI is open
     */
    override fun getChatOpen(): Boolean {
        return this.mc.currentScreen is GuiChat
    }

    /**
     * finds and deletes a Chat line by ID
     */
    override fun deleteChatLine(id: Int) {
        var iterator = this.drawnChatLines.iterator()
        while (iterator.hasNext()) {
            val chatline = iterator.next()
            if (chatline.chatLineID == id) {
                iterator.remove()
            }
        }
        iterator = this.chatLines.iterator()
        while (iterator.hasNext()) {
            val chatline1 = iterator.next()
            if (chatline1.chatLineID == id) {
                iterator.remove()
                break
            }
        }
    }

    override fun getChatWidth(): Int {
        return calculateChatboxWidth(this.mc.gameSettings.chatWidth)
    }

    override fun getChatHeight(): Int {
        return calculateChatboxHeight(if (this.chatOpen) this.mc.gameSettings.chatHeightFocused else this.mc.gameSettings.chatHeightUnfocused)
    }

    /**
     * Returns the chatscale from mc.gameSettings.chatScale
     */
    override fun getChatScale(): Float {
        return this.mc.gameSettings.chatScale
    }

    override fun getLineCount(): Int {
        return this.chatHeight / 9
    }

    companion object {
        private val LOGGER = LogManager.getLogger()
        var percentComplete = 0.0f
        var newLines = 0
        var prevMillis: Long = -1
        fun updatePercentage(diff: Long) {
            if (percentComplete < 1) percentComplete += 0.004f * diff
            percentComplete = MathUtil.clamp(percentComplete.toDouble(), 0.0, 1.0)
        }

        fun calculateChatboxWidth(scale: Float): Int {
            val i = 320
            val j = 40
            return MathHelper.floor_float(scale * 280.0f + 40.0f)
        }

        fun calculateChatboxHeight(scale: Float): Int {
            val i = 180
            val j = 20
            return MathHelper.floor_float(scale * 160.0f + 20.0f)
        }
    }
}