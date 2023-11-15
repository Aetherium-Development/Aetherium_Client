package club.aetherium.client.render.util

import org.lwjgl.nanovg.*
import java.nio.ByteBuffer
import java.nio.FloatBuffer
import java.nio.IntBuffer

object NVGWrapper {
    var cx: Long = 0

    fun beginFrame(width: Float, height: Float, dpi: Float) {
        NanoVG.nvgBeginFrame(cx, width, height, dpi)
    }

    fun resetTransformation() {
        NanoVG.nvgResetTransform(cx)
    }

    fun cancelFrame() {
        NanoVG.nvgCancelFrame(cx)
    }

    fun endFrame() {
        NanoVG.nvgEndFrame(cx)
    }

    fun globalCompositeOperation(op: Int) {
        NanoVG.nvgGlobalCompositeOperation(cx, op)
    }

    fun globalCompositeBlendFunc(sfactor: Int, dfactor: Int) {
        NanoVG.nvgGlobalCompositeBlendFunc(cx, sfactor, dfactor)
    }

    fun globalCompositeBlendFuncSeparate(srcRGB: Int, dstRGB: Int, srcAlpha: Int, dstAlpha: Int) {
        NanoVG.nvgGlobalCompositeBlendFuncSeparate(cx, srcRGB, dstRGB, srcAlpha, dstAlpha)
    }

    fun RGB(r: Byte, g: Byte, b: Byte, __result: NVGColor?): NVGColor {
        return NanoVG.nvgRGB(r, g, b, __result)
    }

    fun RGBf(r: Float, g: Float, b: Float, __result: NVGColor?): NVGColor {
        return NanoVG.nvgRGBf(r, g, b, __result)
    }

    fun RGBA(r: Byte, g: Byte, b: Byte, a: Byte, __result: NVGColor?): NVGColor {
        return NanoVG.nvgRGBA(r, g, b, a, __result)
    }

    fun RGBAf(r: Float, g: Float, b: Float, a: Float, __result: NVGColor?): NVGColor {
        return NanoVG.nvgRGBAf(r, g, b, a, __result)
    }

    fun lerpRGBA(c0: NVGColor?, c1: NVGColor?, u: Float, __result: NVGColor?): NVGColor {
        return NanoVG.nvgLerpRGBA(c0, c1, u, __result)
    }

    fun transRGBA(c0: NVGColor?, a: Byte, __result: NVGColor?): NVGColor {
        return NanoVG.nvgTransRGBA(c0, a, __result)
    }

    fun transRGBAf(c0: NVGColor?, a: Float, __result: NVGColor?): NVGColor {
        return NanoVG.nvgTransRGBAf(c0, a, __result)
    }

    fun HSL(h: Float, s: Float, l: Float, __result: NVGColor?): NVGColor {
        return NanoVG.nvgHSL(h, s, l, __result)
    }

    fun HSLA(h: Float, s: Float, l: Float, a: Byte, __result: NVGColor?): NVGColor {
        return NanoVG.nvgHSLA(h, s, l, a, __result)
    }

    
    fun save() {
        NanoVG.nvgSave(cx)
    }

    
    fun restore() {
        NanoVG.nvgRestore(cx)
    }

    fun reset() {
        NanoVG.nvgReset(cx)
    }

    fun shapeAntiAlias(enabled: Boolean) {
        NanoVG.nvgShapeAntiAlias(cx, enabled)
    }

    
    fun strokeColor(color: NVGColor?) {
        NanoVG.nvgStrokeColor(cx, color)
    }

    
    fun strokePaint(paint: NVGPaint?) {
        NanoVG.nvgStrokePaint(cx, paint)
    }

    
    fun fillColor(color: NVGColor?) {
        NanoVG.nvgFillColor(cx, color)
    }

    
    fun fillPaint(paint: NVGPaint?) {
        NanoVG.nvgFillPaint(cx, paint)
    }

    fun miterLimit(limit: Float) {
        NanoVG.nvgMiterLimit(cx, limit)
    }

    
    fun strokeWidth(width: Float) {
        NanoVG.nvgStrokeWidth(cx, width)
    }

    fun lineCap(cap: Int) {
        NanoVG.nvgLineCap(cx, cap)
    }

    fun lineJoin(join: Int) {
        NanoVG.nvgLineJoin(cx, join)
    }

    fun globalAlpha(alpha: Float) {
        NanoVG.nvgGlobalAlpha(cx, alpha)
    }

    fun transform(a: Float, b: Float, c: Float, d: Float, e: Float, f: Float) {
        NanoVG.nvgTransform(cx, a, b, c, d, e, f)
    }

    
    fun translate(x: Float, y: Float) {
        NanoVG.nvgTranslate(cx, x, y)
    }

    
    fun rotate(angle: Float) {
        NanoVG.nvgRotate(cx, angle)
    }

    fun skewX(angle: Float) {
        NanoVG.nvgSkewX(cx, angle)
    }

    fun skewY(angle: Float) {
        NanoVG.nvgSkewY(cx, angle)
    }

    fun scale(x: Float, y: Float) {
        NanoVG.nvgScale(cx, x, y)
    }

    fun currentTransform(xFrom: FloatBuffer?) {
        NanoVG.nvgCurrentTransform(cx, xFrom)
    }

    fun transformIdentity(dst: FloatBuffer?) {
        NanoVG.nvgTransformIdentity(dst)
    }

    fun transformTranslate(dst: FloatBuffer?, x: Float, y: Float) {
        NanoVG.nvgTransformTranslate(dst, x, y)
    }

    fun transformScale(dst: FloatBuffer?, x: Float, y: Float) {
        NanoVG.nvgTransformScale(dst, x, y)
    }

    fun transformRotate(dst: FloatBuffer?, angle: Float) {
        NanoVG.nvgTransformRotate(dst, angle)
    }

    fun transformSkewX(dst: FloatBuffer?, angle: Float) {
        NanoVG.nvgTransformSkewX(dst, angle)
    }

    fun transformSkewY(dst: FloatBuffer?, angle: Float) {
        NanoVG.nvgTransformSkewY(dst, angle)
    }

    fun transformMultiply(dst: FloatBuffer?, src: FloatBuffer?) {
        NanoVG.nvgTransformMultiply(dst, src)
    }

    fun transfromPremultiply(dst: FloatBuffer?, src: FloatBuffer?) {
        NanoVG.nvgTransformPremultiply(dst, src)
    }

    fun transfromInverse(dst: FloatBuffer?, src: FloatBuffer?) {
        NanoVG.nvgTransformInverse(dst, src)
    }

    fun transfromPoint(dstx: FloatBuffer?, dsty: FloatBuffer?, xfrom: FloatBuffer?, srcX: Float, srcY: Float) {
        NanoVG.nvgTransformPoint(dstx, dsty, xfrom, srcX, srcY)
    }

    fun deg_rad(`val`: Float): Float {
        return NanoVG.nvgDegToRad(`val`)
    }

    fun rad_deg(`val`: Float): Float {
        return NanoVG.nvgDegToRad(`val`)
    }

    fun createImage(filename: CharSequence?, imageFlags: Int): Int {
        return NanoVG.nvgCreateImage(cx, filename, imageFlags)
    }

    fun createImageMem(imageFlags: Int, data: ByteBuffer?): Int {
        return NanoVG.nvgCreateImageMem(cx, imageFlags, data)
    }

    fun createImageRGBA(w: Int, h: Int, imageFlags: Int, data: ByteBuffer?): Int {
        return NanoVG.nvgCreateImageRGBA(cx, w, h, imageFlags, data)
    }

    fun updateImage(image: Int, data: ByteBuffer?) {
        NanoVG.nvgUpdateImage(cx, image, data)
    }

    fun imageSize(image: Int, w: IntBuffer?, h: IntBuffer?) {
        NanoVG.nvgImageSize(cx, image, w, h)
    }

    fun imageSize(image: Int, w: IntArray, h: IntArray) {
        NanoVG.nvgImageSize(cx, image, w, h)
    }

    fun deleteImage(image: Int) {
        NanoVG.nvgDeleteImage(cx, image)
    }

    
    fun linearGradient(
        sx: Float,
        sy: Float,
        ex: Float,
        ey: Float,
        from: NVGColor?,
        to: NVGColor?,
        __result: NVGPaint?
    ): NVGPaint {
        return NanoVG.nvgLinearGradient(cx, sx, sy, ex, ey, from, to, __result)
    }

    fun boxGradient(
        x: Float,
        y: Float,
        w: Float,
        h: Float,
        r: Float,
        f: Float,
        from: NVGColor?,
        to: NVGColor?,
        __result: NVGPaint?
    ): NVGPaint {
        return NanoVG.nvgBoxGradient(cx, x, y, w, h, r, f, from, to, __result)
    }

    
    fun imagePattern(
        ox: Float,
        oy: Float,
        ex: Float,
        ey: Float,
        angle: Float,
        image: Int,
        alpha: Float,
        __result: NVGPaint?
    ): NVGPaint {
        return NanoVG.nvgImagePattern(cx, ox, oy, ex, ey, angle, image, alpha, __result)
    }

    fun scissor(x: Float, y: Float, w: Float, h: Float) {
        NanoVG.nvgScissor(cx, x, y, w, h)
    }

    fun intersectScissor(x: Float, y: Float, w: Float, h: Float) {
        NanoVG.nvgIntersectScissor(cx, x, y, w, h)
    }

    fun resetScissor() {
        NanoVG.nvgResetScissor(cx)
    }

    
    fun beginPath() {
        NanoVG.nvgBeginPath(cx)
    }

    fun moveTo(x: Float, y: Float) {
        NanoVG.nvgMoveTo(cx, x, y)
    }

    fun lineTo(x: Float, y: Float) {
        NanoVG.nvgLineTo(cx, x, y)
    }

    fun bezierTo(cx1: Float, cy1: Float, cx2: Float, cy2: Float, x: Float, y: Float) {
        NanoVG.nvgBezierTo(cx, cx1, cy1, cx2, cy2, x, y)
    }

    fun guadTo(cx: Float, cy: Float, x: Float, y: Float) {
        NanoVG.nvgQuadTo(NVGWrapper.cx, cx, cy, x, y)
    }

    fun arcTo(x1: Float, y1: Float, x2: Float, y2: Float, radius: Float) {
        NanoVG.nvgArcTo(cx, x1, y1, x2, y2, radius)
    }

    fun closePath() {
        NanoVG.nvgClosePath(cx)
    }

    fun pathWinding(op: Int) {
        NanoVG.nvgPathWinding(cx, op)
    }

    fun rect(x: Float, y: Float, w: Float, h: Float) {
        NanoVG.nvgRect(cx, x, y, w, h)
    }

    
    fun rrect(x: Float, y: Float, w: Float, h: Float, rad: Float) {
        NanoVG.nvgRoundedRect(cx, x, y, w, h, rad)
    }

    fun rrect(x: Float, y: Float, w: Float, h: Float, rTL: Float, rTR: Float, rBL: Float, rBR: Float) {
        NanoVG.nvgRoundedRectVarying(cx, x, y, w, h, rTL, rTR, rBL, rBR)
    }

    fun ellipse(cx: Float, cy: Float, rx: Float, ry: Float) {
        NanoVG.nvgEllipse(NVGWrapper.cx, cx, cy, rx, ry)
    }

    fun circle(x: Float, y: Float, r: Float) {
        NanoVG.nvgCircle(cx, x, y, r)
    }

    fun fill() {
        NanoVG.nvgFill(cx)
    }

    fun stroke() {
        NanoVG.nvgStroke(cx)
    }

    fun createFont(name: CharSequence?, filename: CharSequence?): Int {
        return NanoVG.nvgCreateFont(cx, name, filename)
    }

    fun createFontAtIndex(name: CharSequence?, filename: CharSequence?, index: Int): Int {
        return NanoVG.nvgCreateFontAtIndex(cx, name, filename, index)
    }

    fun createFontMem(name: CharSequence?, data: ByteBuffer?, freeData: Int): Int {
        return NanoVG.nvgCreateFontMem(cx, name, data, freeData)
    }

    fun createFontMemAtIndex(name: CharSequence?, data: ByteBuffer?, freeData: Int, index: Int): Int {
        return NanoVG.nvgCreateFontMemAtIndex(cx, name, data, freeData, index)
    }

    fun findFont(name: CharSequence?): Int {
        return NanoVG.nvgFindFont(cx, name)
    }

    fun addFallbackFontID(baseFont: Int, fallbackFont: Int): Int {
        return NanoVG.nvgAddFallbackFontId(cx, baseFont, fallbackFont)
    }

    fun addFallbackFont(baseFont: CharSequence?, fallbackFont: CharSequence?): Int {
        return NanoVG.nvgAddFallbackFont(cx, baseFont, fallbackFont)
    }

    fun resetFallbackFontsID(baseFont: Int) {
        NanoVG.nvgResetFallbackFontsId(cx, baseFont)
    }

    fun resetFallbackFonts(baseFont: CharSequence?) {
        NanoVG.nvgResetFallbackFonts(cx, baseFont)
    }

    
    fun fontSize(size: Float) {
        NanoVG.nvgFontSize(cx, size)
    }

    
    fun fontBlur(blur: Float) {
        NanoVG.nvgFontBlur(cx, blur)
    }

    fun textLetterSpacing(spacing: Float) {
        NanoVG.nvgTextLetterSpacing(cx, spacing)
    }

    fun textLineHeight(lineHeight: Float) {
        NanoVG.nvgTextLineHeight(cx, lineHeight)
    }

    
    fun textAlign(align: Int) {
        NanoVG.nvgTextAlign(cx, align)
    }

    fun fontFaceID(font: Int) {
        NanoVG.nvgFontFaceId(cx, font)
    }

    
    fun fontFace(font: CharSequence?) {
        NanoVG.nvgFontFace(cx, font)
    }

    
    fun text(text: CharSequence?, x: Float, y: Float) {
        NanoVG.nvgText(cx, x, y, text)
    }

    fun textBox(x: Float, y: Float, breakLine: Float, text: CharSequence?) {
        NanoVG.nvgTextBox(cx, x, y, breakLine, text)
    }

    fun textBounds(x: Float, y: Float, text: CharSequence?, bounds: FloatBuffer?): Float {
        return NanoVG.nvgTextBounds(cx, x, y, text, bounds)
    }

    fun textBoxBounds(x: Float, y: Float, breakRowWidth: Float, text: CharSequence?, bounds: FloatBuffer?) {
        NanoVG.nvgTextBoxBounds(cx, x, y, breakRowWidth, text, bounds)
    }

    fun textGlyphPositions(x: Float, y: Float, text: CharSequence?, positions: NVGGlyphPosition.Buffer?): Int {
        return NanoVG.nvgTextGlyphPositions(cx, x, y, text, positions)
    }

    fun textMetrics(ascend: FloatBuffer?, descend: FloatBuffer?, lineh: FloatBuffer?) {
        NanoVG.nvgTextMetrics(cx, ascend, descend, lineh)
    }

    fun textBreakLines(text: CharSequence?, breakRowWidth: Float, rows: NVGTextRow.Buffer?): Int {
        return NanoVG.nvgTextBreakLines(cx, text, breakRowWidth, rows)
    }
}