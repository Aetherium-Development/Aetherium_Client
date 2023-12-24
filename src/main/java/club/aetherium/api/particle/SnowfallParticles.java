package club.aetherium.api.particle;

import club.aetherium.api.nanovg.NanoVGHelper;
import lombok.Setter;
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
@Setter
public class SnowfallParticles {
    private float WIDTH = Display.getWidth();
    private float HEIGHT = Display.getHeight();
    private final List<Particle> particles = new ArrayList<>();
    private float fromX, toX;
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
            Particle particle = new Particle(0, 0, 0);
            particle.reset();
            particle.y = RandomUtils.nextFloat(0, HEIGHT);
            particle.x = RandomUtils.nextFloat(0, WIDTH);
            particles.add(particle);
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
            NanoVGHelper.getInstance().drawRoundedRect(particle.getX(), particle.getY(), particle.size, particle.size, particle.size / 2, new Color(255, 255, 255, (int)(particle.getAlpha() * 255f)));
        }
    }

    private class Particle {

        private float x, y, speed, alpha, fadeY, size;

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

            if (y > fadeY && y < HEIGHT) {
                alpha = 1.0f - (y - fadeY) / (HEIGHT - fadeY);
            } else if (y >= HEIGHT) {
                alpha = 0.0f;
            }
        }

        private float lerp(float start, float end, float t) {
            return start + t * (end - start);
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
            speed = RandomUtils.nextFloat(0.3f, 0.7f);
            x = RandomUtils.nextFloat(0, WIDTH);
            fromX = x;
            toX = RandomUtils.nextFloat(0, WIDTH);
            fadeY = RandomUtils.nextFloat(HEIGHT - 340, HEIGHT - 150);
            size = RandomUtils.nextFloat(6, 12);
        }
    }
}
