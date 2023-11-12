package club.aetherium.api.util.impl.render;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

import java.awt.*;
import java.nio.FloatBuffer;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
public class GLUtil {
    private static int vaoID;
    private static int vboID;


    private static void setupRectangle(float x, float y, float width, float height) {
        float[] vertices = {
                x, y, 0.0f,
                x + width, y, 0.0f,
                x + width, y + height, 0.0f,
                x, y + height, 0.0f
        };

        FloatBuffer vertexBuffer = BufferUtils.createFloatBuffer(vertices.length);
        vertexBuffer.put(vertices);
        vertexBuffer.flip();

        vaoID = GL30.glGenVertexArrays();
        GL30.glBindVertexArray(vaoID);

        vboID = GL15.glGenBuffers();
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, vboID);
        GL15.glBufferData(GL15.GL_ARRAY_BUFFER, vertexBuffer, GL15.GL_STATIC_DRAW);

        GL20.glVertexAttribPointer(0, 3, GL11.GL_FLOAT, false, 0, 0);
        GL20.glEnableVertexAttribArray(0);

        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
        GL30.glBindVertexArray(0);
    }

    /**
     * Draw a rectangle using OpenGL
     * @param x the x coordinate
     * @param y the y coordinate
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     * @param col the color of the rectangle
     */
    public static void drawRect(float x, float y, float width, float height, Color col) {
//        setupRectangle(x, y, width, height);
        GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
        GL30.glBindVertexArray(vaoID);
        GL11.glColor4f(col.getRed() / 255.0f, col.getGreen() / 255.0f, col.getBlue() / 255.0f, col.getAlpha() / 255.0f);
        GL11.glDrawArrays(GL11.GL_QUADS, 0, 4);
        GL30.glBindVertexArray(0);
    }
}