package club.aetherium.client.render

import club.aetherium.client.render.paint.FillMode
import club.aetherium.client.render.paint.Paint
import club.aetherium.client.render.util.NVGHelper.DRAW_FILL
import club.aetherium.client.render.util.NVGHelper.initFont
import club.aetherium.client.render.util.NVGHelper.nvgcolor
import club.aetherium.client.render.util.NVGHelper.path
import club.aetherium.client.render.util.NVGWrapper.cx
import club.aetherium.client.render.util.NVGWrapper.fillPaint
import club.aetherium.client.render.util.NVGWrapper.imagePattern
import club.aetherium.client.render.util.NVGWrapper.rrect
import net.minecraft.client.Minecraft
import org.lwjgl.nanovg.NVGColor
import org.lwjgl.nanovg.NVGPaint
import org.lwjgl.nanovg.NanoVG
import org.lwjgl.nanovg.NanoVG.*
import org.lwjgl.nanovg.NanoVGGL2
import org.lwjgl.opengl.Display
import org.lwjgl.opengl.EXTFramebufferObject
import org.lwjgl.opengl.EXTPackedDepthStencil
import org.lwjgl.opengl.GL11
import java.awt.Color
import club.aetherium.client.render.util.NVGWrapper as nvg


object UI {
    private var textureCache = HashMap<Int,Int>()
    fun init() {
        cx = NanoVGGL2.nvgCreate(1)
        for (font in arrayOf("black", "bold", "extrabold", "extralight", "light", "medium", "regular", "semibold", "thin")) {
            initFont("$font.ttf",font)
        }
        initFont("solid.ttf","icons")
    }

    fun render(func:()->Unit) {
        GL11.glPushAttrib(GL11.GL_ALL_ATTRIB_BITS)
        GL11.glDisable(GL11.GL_ALPHA_TEST)
        fixStencil()
        nvg.beginFrame(Display.getWidth().toFloat(), Display.getHeight().toFloat(), 1F)
        func()
        nvg.endFrame()
        GL11.glPopAttrib()
    }

    fun render(func: Runnable) {
        GL11.glPushAttrib(GL11.GL_ALL_ATTRIB_BITS)
        GL11.glDisable(GL11.GL_ALPHA_TEST)
        fixStencil()
        nvg.beginFrame(Display.getWidth().toFloat(), Display.getHeight().toFloat(), 1F)
        func.run();
        nvg.endFrame()
        GL11.glPopAttrib()
    }

    fun fixStencil() {
        if (Minecraft.getMinecraft().framebuffer.depthBuffer > -1) {
            EXTFramebufferObject.glDeleteRenderbuffersEXT(Minecraft.getMinecraft().framebuffer.depthBuffer)
            val id = EXTFramebufferObject.glGenRenderbuffersEXT()
            EXTFramebufferObject.glBindRenderbufferEXT(EXTFramebufferObject.GL_RENDERBUFFER_EXT, id)
            EXTFramebufferObject.glRenderbufferStorageEXT(
                EXTFramebufferObject.GL_RENDERBUFFER_EXT,
                EXTPackedDepthStencil.GL_DEPTH_STENCIL_EXT,
                Minecraft.getMinecraft().displayWidth,
                Minecraft.getMinecraft().displayHeight
            )
            EXTFramebufferObject.glFramebufferRenderbufferEXT(
                EXTFramebufferObject.GL_FRAMEBUFFER_EXT,
                EXTFramebufferObject.GL_DEPTH_ATTACHMENT_EXT,
                EXTFramebufferObject.GL_RENDERBUFFER_EXT,
                id
            )
            EXTFramebufferObject.glFramebufferRenderbufferEXT(
                EXTFramebufferObject.GL_FRAMEBUFFER_EXT,
                EXTFramebufferObject.GL_STENCIL_ATTACHMENT_EXT,
                EXTFramebufferObject.GL_RENDERBUFFER_EXT,
                id
            )
            Minecraft.getMinecraft().framebuffer.depthBuffer = -1
        }
    }

    fun quad(x: Float, y: Float, width: Float, height: Float, radius: Float, paint: Paint, rotate: Float = 0F) {
        quad(x,y,width,height,radius,radius,radius,radius,paint,rotate)
    }

    fun quad(x: Float, y: Float, width: Float, height: Float, rTL: Float, rTR: Float, rBL: Float, rBR: Float, paint: Paint, rotate: Float = 0F) {
        val isGradient = paint.c2 != null
        val isBlur = paint.fillMode == FillMode.BLUR
        val sw = paint.strokeWidth
        val mode = paint.fillMode.mode
        val c1 = nvgcolor(paint.c1)
        var c2: NVGColor? = null
        val gradientPaint = NVGPaint.calloc()
        val imgPaint = NVGPaint.calloc()
        if (isGradient) {
            c2 = nvgcolor(paint.c2!!)
            val c = paint.constrain
            val sx = x + width * c!!.x
            val sy = y + height * c!!.y
            val ex = x + width + width * c!!.x2
            val ey = y + height + height * c!!.y2
            nvg.linearGradient(sx, sy, ex, ey, c1, c2, gradientPaint)
        }
        nvg.save()
        path({
            nvg.strokeWidth(sw)
            nvg.rrect(x + sw / 2f, y + sw / 2f, width - sw, height - sw, rTL - sw / 2f, rTR - sw / 2f, rBL - sw / 2f, rBR - sw / 2f)
            if (isGradient) {
                if (mode == 1) nvg.fillPaint(gradientPaint)
                if (mode == 0) nvg.strokePaint(gradientPaint)
            } else {
                if (mode == 1) nvg.fillColor(c1)
                if (mode == 0) nvg.strokeColor(c1)
            }
            nvg.rotate(rotate)
        }, mode)
        nvg.restore()
        c1.free()
        if (isGradient) c2!!.free()
        gradientPaint.free()
    }


    fun glow(
        x: Float,
        y: Float,
        width: Float,
        height: Float,
        radius: Float,
        blur: Float,
        spread: Float,
        alpha: Paint
    ) {
        NVGPaint.calloc().use { paint ->
            nvgBoxGradient(
                cx,
                x - spread,
                y - spread,
                width + spread * 2,
                height + spread * 2,
                radius,
                blur,
                nvgcolor(alpha.c1),
                nvgcolor(Color(0x00000000)),
                paint
            )
            nvgBeginPath(cx)
            nvgRect(cx, x - 50, y - 50, width + 100, height + 100)
            nvgRoundedRect(cx, x, y, width, height, radius)
            nvgPathWinding(cx, NVG_HOLE)
            nvgFillPaint(cx, paint)
            nvgFill(cx)
        }
    }

    fun glImage(x:Float, y:Float, w:Float, h:Float, radius:Float, alpha:Float) {
        val image = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D)
        var ref: Int
        if(textureCache.containsKey(image)) {
            ref = textureCache[image]!!
        } else {
            ref = NanoVGGL2.nvglCreateImageFromHandle(cx, image, w.toInt(),h.toInt(),NVG_IMAGE_NEAREST)
            if(ref == 0) throw RuntimeException("Unable to create texture!")
            else textureCache[image] = ref
        }
        val imgW = IntArray(1)
        val imgH = IntArray(1)
        imgW[0]= w.toInt()
        imgH[0]= h.toInt()
        nvg.imageSize(ref, imgW, imgH)
        var paint = NVGPaint.calloc()
        path({
            imagePattern(x,y,w,h,0f,ref,alpha,paint)
            rrect(x,y,w,h,radius)
            fillPaint(paint)
        }, DRAW_FILL)
        paint.free()
    }
    fun text(text:String, x:Float, y:Float, font:String, size:Float, color:Color, alignment: Alignment, rotate:Float = 0F, blur:Float = 0F) {
        val c = nvgcolor(color)
        nvg.save()
        path({
            nvg.translate(x,y)
            nvg.rotate(rotate)
            nvg.translate(-x,-y)
            nvg.fontSize(size)
            nvg.fontFace(font)
            nvg.fontBlur(blur)
            nvg.textAlign(alignment.alignment)
            nvg.fillColor(c)
            nvg.text(text,x,y)
        },-1)
        nvg.restore()
        c.free()
    }

    fun textWidth(text: String, face: String, size: Float): Float {
        val bounds = FloatArray(4)
        nvgSave(cx)
        nvgFontFace(cx, face)
        nvgFontSize(cx, size)
        val f: Float = nvgTextBounds(cx, 0f, 0f, text, bounds)
        nvgRestore(cx)
        return f
    }

    fun textHeight(face: String, size: Float): Float {
        val ascender = FloatArray(1)
        val descender = FloatArray(1)
        val lineh = FloatArray(1)
        nvgFontFace(cx, face)
        nvgFontSize(cx, size)
        nvgTextMetrics(cx, ascender, descender, lineh)
        return lineh[0]
    }

    fun scissor(x: Float, y: Float, w: Float, h: Float, function: () -> Unit) {
        nvg.save()
        nvg.intersectScissor(x, y, w, h)
        function()
        nvg.restore()
    }

    enum class Alignment(val alignment: Int) {
        LEFT_TOP(NanoVG.NVG_ALIGN_LEFT or NanoVG.NVG_ALIGN_TOP),
        CENTER_TOP(NanoVG.NVG_ALIGN_CENTER or NanoVG.NVG_ALIGN_TOP),
        RIGHT_TOP(NanoVG.NVG_ALIGN_RIGHT or NanoVG.NVG_ALIGN_TOP),
        LEFT_MIDDLE(NanoVG.NVG_ALIGN_LEFT or NanoVG.NVG_ALIGN_MIDDLE),
        CENTER_MIDDLE(NanoVG.NVG_ALIGN_CENTER or NanoVG.NVG_ALIGN_MIDDLE),
        RIGHT_MIDDLE(NanoVG.NVG_ALIGN_RIGHT or NanoVG.NVG_ALIGN_MIDDLE),
        LEFT_BOTTOM(NanoVG.NVG_ALIGN_LEFT or NanoVG.NVG_ALIGN_BOTTOM),
        CENTER_BOTTOM(NanoVG.NVG_ALIGN_CENTER or NanoVG.NVG_ALIGN_BOTTOM),
        RIGHT_BOTTOM(NanoVG.NVG_ALIGN_RIGHT or NanoVG.NVG_ALIGN_BOTTOM)
    }
}