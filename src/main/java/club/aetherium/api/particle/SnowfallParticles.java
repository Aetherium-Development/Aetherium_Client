package club.aetherium.api.particle;

import club.aetherium.api.nanovg.NanoVGHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.apache.commons.lang3.RandomUtils;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a particle effect simulating falling snowflakes.
 * This header must not be removed from this file.
 *
 * @author refactoring
 */
public class SnowfallParticles {
    private float WIDTH = Display.getWidth();
    private float HEIGHT = Display.getHeight();

    private final List<Particle> particles = new ArrayList<>();

    private final int particleCount;

    /**
     * Constructs a SnowfallParticles instance with the specified number of particles.
     *
     * @param particleCount The number of snowfall particles.
     * @param width The width of the screen
     * @param height The height of the screen
     */
    public SnowfallParticles(int particleCount, float width, float height) {
        this.particleCount = particleCount;
        this.WIDTH = width;
        this.HEIGHT = height;
        createParticles();
    }

    /**
     * Creates a new instance of SnowfallParticles with the specified number of particles.
     *
     * @param particleCount The number of snowfall particles.
     * @param width The width of the screen
     * @param height The height of the screen
     * @return A new SnowfallParticles instance.
     */
    public static SnowfallParticles create(int particleCount, float width, float height) {
        return new SnowfallParticles(particleCount, width, height);
    }

    private void createParticles() {
        for (int i = 0; i < particleCount; i++) {
            float x = RandomUtils.nextFloat(0, WIDTH);
            float speed = RandomUtils.nextFloat(0, 0.7f);
            particles.add(new Particle(x, 0, speed));
        }
    }

    private void update() {
        for (Particle particle : particles) {
            particle.update();
            if (particle.getY() > HEIGHT) {
                particle.reset();
            }
        }
    }

    /**
     * Renders the snowfall particles on the screen.
     * This method should be called once every frame.
     */
    public void render() {
        update();

        for (Particle particle : particles) {
            NanoVGHelper.getInstance().drawRoundedRect(particle.getX(), particle.getY(), 10, 10, 10, new Color(255, 255, 255, (int)(particle.getAlpha() * 255f)));
        }
    }

    private class Particle {

        private float x, y, speed, alpha;

        /**
         * Creates a new particle with the specified position and speed.
         * It updates when the update method is called.
         *
         * @param x The initial x of the particle.
         * @param y The initial y of the particle.
         * @param speed The speed of the particle.
         */
        public Particle(float x, float y, float speed) {
            this.x = x;
            this.y = y;
            this.speed = speed;
            this.alpha = 1.0f;
        }

        /**
         * Updates the position.
         */
        public void update() {
            y += speed;

            float fadeStartY = HEIGHT - (HEIGHT / 3);

            if (y > fadeStartY && y < HEIGHT) {
                alpha = 1.0f - (y - fadeStartY) / (HEIGHT - fadeStartY);
            } else if (y >= HEIGHT) {
                alpha = 0.0f;
            }
        }

        public float getX() {
            return x;
        }

        public float getY() {
            return y;
        }

        public float getAlpha() {
            return Math.max(alpha, 0.0f);
        }

        /**
         * Resets the position and alpha value of the particle to its initial state.
         */
        public void reset() {
            y = -20;
            alpha = 1.0f;
        }
    }
}
