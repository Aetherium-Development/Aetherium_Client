package club.aetherium.client.module.misc;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.client.render.animation.Easing;
import club.aetherium.client.render.animation.FloatFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

import java.util.function.Supplier;

@IMetadata(key = "selection", category = IMetadata.Category.MISC)
public class ModuleSelection extends AbstractModule {
    private FloatFunction customEasing;
    public ModuleSelection() {
        Supplier<Easing> easing = () -> Easing.QUAD_OUT;
        customEasing = easing.get().func();
    }
    Vec3 lastPos;
    Vec3 fromPos;
    long lastSwitch = 0;

    float tweenMillis = 500f;

    public Vec3 easeVector(Vec3 from, Vec3 to, float progress) {
        return new Vec3(
                lerp(from.xCoord, to.xCoord, progress),
                lerp(from.yCoord, to.yCoord, progress),
                lerp(from.zCoord, to.zCoord, progress)
        );
    }

    private double lerp(double start, double end, double progress) {
        return start + (end - start) * progress;
    }
    private boolean vecsEqual(Vec3 vec1, Vec3 vec2) {
        return vec1.xCoord == vec2.xCoord && vec1.zCoord == vec2.zCoord && vec1.zCoord == vec2.zCoord;
    }
    float linearProgress = 1f;
    Vec3 rendering;
    public void drawCustomBox(Vec3 position, float partialTicks) {

        //initiate a new ease if the previous ease is finished and the bounding box has changed
        if (lastPos != null && !vecsEqual(position,lastPos)) {
            if (linearProgress == 1f || rendering == null) {
                lastSwitch = System.currentTimeMillis();
            } else {
                double dist = rendering.distanceTo(fromPos);
                double newDist = rendering.distanceTo(position);
                float neededProgress = (float) (dist/newDist);
                lastSwitch = (long) (System.currentTimeMillis() - ((1-neededProgress) * tweenMillis));
            }
            fromPos = lastPos;
        }
        if (lastPos == null || fromPos == null) {
            rendering = position;
            lastSwitch = System.currentTimeMillis();
        } else {
            linearProgress = Math.min(1f,((float) (System.currentTimeMillis() - lastSwitch)) / tweenMillis);
            rendering = easeVector(fromPos, position, Math.min(linearProgress,1f));
        }

        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.disableTexture2D();
        GlStateManager.depthMask(false);

        //optimize this rendering somehow (u could use vbos but im lazy) also prob shouldnt use push attrib but i dont want visual glitches so fix pls thx
        GL11.glPushMatrix();
        GL11.glColor4f(0,1f,1f, .35f);

        Vec3 posEyes = getMc().thePlayer.getPositionEyes(partialTicks).subtract(new Vec3(0,getMc().thePlayer.getEyeHeight(),0));
        GL11.glTranslated(-posEyes.xCoord, -posEyes.yCoord,-posEyes.zCoord);
        GL11.glBegin(GL11.GL_QUADS);

        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord - .01f, rendering.zCoord - .01f);
        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord - .01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord + 1.01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord + 1.01f, rendering.zCoord - .01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord - .01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord - .01f, rendering.zCoord - .01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord + 1.01f, rendering.zCoord - .01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord + 1.01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord + 1.01f, rendering.zCoord - .01f);
        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord + 1.01f, rendering.zCoord - .01f);
        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord + 1.01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord + 1.01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord - .01f, rendering.zCoord - .01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord - .01f, rendering.zCoord - .01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord - .01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord - .01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord - .01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord - .01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord + 1.01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord + 1.01f, rendering.zCoord + 1.01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord - .01f, rendering.zCoord - .01f);
        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord - .01f, rendering.zCoord - .01f);
        GL11.glVertex3d(rendering.xCoord - .01f, rendering.yCoord + 1.01f, rendering.zCoord - .01f);
        GL11.glVertex3d(rendering.xCoord + 1.01f, rendering.yCoord + 1.01f, rendering.zCoord - .01f);

        GL11.glEnd();
        GL11.glPopMatrix();

        GL11.glColor4f(1f,1f,1f, 1f);
        GlStateManager.depthMask(true);
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
        lastPos = position;
    }
}
