package club.aetherium.api.util.impl.render;

import lombok.Getter;
import org.lwjgl.opengl.Display;

import java.awt.*;

import static org.lwjgl.opengl.GL11.*;

/**
 * @author refactoring
 */
@Getter
public class UnityParticleSystem {
    private final int count;
    private final float speed;
    private final Color color;

    private final Particle[] particles;

    private UnityParticleSystem(int particleCount, float speed, Color color) {
        this.count = particleCount;
        this.speed = speed;
        this.color = color;

        particles = new Particle[count];

        for (int i = 0; i < particles.length; i++) {
            particles[i] = new Particle(Display.getWidth() / 2f, Display.getHeight() / 2f);
        }
    }

    public void update() {
        for (Particle particle : particles) {
            particle.update();
            System.out.println(particle.getX());
            System.out.println(particle.getY());
            drawCircle(particle.getX(), particle.getY(), 5);
        }
    }

    public static UnityParticleSystem create(int particleCount, float moveSpeed, Color particleColor) {
        return new UnityParticleSystem(particleCount, moveSpeed, particleColor);
    }

    private void drawCircle(float x, float y, float radius) {
        glBegin(GL_TRIANGLE_FAN);
        glVertex2f(x, y);
        glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        for (int i = 0; i <= 360; i++) {
            float angle = (float) Math.toRadians(i);
            float xPos = x + (float) Math.cos(angle) * radius;
            float yPos = y + (float) Math.sin(angle) * radius;
            glVertex2f(xPos, yPos);
        }
        glEnd();
    }

    @Getter
    private static class Particle {
        private float x;
        private float y;
        private float speedX;
        private float speedY;

        public Particle(float x, float y) {
            this.x = x;
            this.y = y;
            this.speedX = (float) (Math.random() * 2 - 1);
            this.speedY = (float) (Math.random() * 2 - 1);
        }

        public void update() {
            x += speedX;
            y += speedY;

            if (x < 0 || x > Display.getHeight()) {
                speedX = -speedX;
            }

            if (y < 0 || y > Display.getHeight()) {
                speedY = -speedY;
            }
        }
    }
}
