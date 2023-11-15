package club.aetherium.client.render.util

import club.aetherium.utils.IOUtil
import org.lwjgl.nanovg.NVGColor
import java.awt.Color
import java.io.IOException
import java.nio.ByteBuffer

object NVGHelper {
    val imagesmap = HashMap<String, Int>()
    const val DRAW_STROKE = 0
    const val DRAW_FILL = 1

    fun int_to_rgba(color: Int): IntArray {
        val rgba = IntArray(4)
        rgba[0] = color shr 24 and 0xFF
        rgba[1] = color shr 16 and 0xFF
        rgba[2] = color shr 8 and 0xFF
        rgba[3] = color and 0xFF
        return rgba
    }

    inline fun path(r: () -> Unit, mode: Int) {
        NVGWrapper.beginPath()
        r()
        if (mode == 0) NVGWrapper.stroke()
        if (mode == 1) NVGWrapper.fill()
        NVGWrapper.closePath()
    }

    inline fun path(x: Float, y: Float, r: () -> Unit, mode: Int) {
        NVGWrapper.beginPath()
        NVGWrapper.moveTo(x, y)
        r()
        if (mode == 0) NVGWrapper.stroke()
        if (mode == 1) NVGWrapper.fill()
        NVGWrapper.closePath()
    }

    fun nvgcolor(r:Float, g:Float, b:Float, a:Float):NVGColor {
        val color = NVGColor.calloc()
        color.r(r)
        color.g(g)
        color.b(b)
        color.a(a)
        return color
    }

    fun nvgcolor(awtColor:Color):NVGColor {
        return nvgcolor(awtColor.red/255f, awtColor.green/255f, awtColor.blue/255f, awtColor.alpha/255f)
    }

    fun initFont(fileName:String, fontName:String) {
        val fontBuffer = IOUtil.readResource("/assets/aetherium/font/$fileName")
        NVGWrapper.createFontMem(fontName, fontBuffer, 0)
        storage.fonts[fontName] = fontBuffer
    }

    fun initImage(fileName:String, imageName:String, flags:Int) {
        val fontBuffer = IOUtil.readResource("/assets/aetherium/image/$fileName")
        storage.images[imageName] = NVGWrapper.createImageMem(flags, fontBuffer)
        storage.imagesCache[imageName] = fontBuffer
    }

    fun scale(scale: Float, centerX:Float, centerY:Float, r: () -> Unit) {
        NVGWrapper.save()
        NVGWrapper.translate(centerX, centerY)
        NVGWrapper.scale(scale, scale)
        NVGWrapper.translate(-centerX, -centerY)
        r()
        NVGWrapper.restore()
    }
}

private object storage {
    val fonts = HashMap<String, ByteBuffer>()
    val images = HashMap<String, Int>()
    val imagesCache = HashMap<String, ByteBuffer>()
}
