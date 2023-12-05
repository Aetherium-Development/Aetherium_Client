package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.io.Logger;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Render2D;
import com.google.common.eventbus.Subscribe;
import de.labystudio.spotifyapi.SpotifyAPI;
import de.labystudio.spotifyapi.SpotifyAPIFactory;
import de.labystudio.spotifyapi.SpotifyListener;
import de.labystudio.spotifyapi.model.Track;
import de.labystudio.spotifyapi.open.OpenSpotifyAPI;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.logging.LogManager;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@Setter
@ModuleMetadata(name = "Spotify Display", description = "Display what you're playing on Spotify.")
public class SpotifyDisplayModule extends Module {
    private ResourceLocation im;
    private BufferedImage image;
    private SpotifyAPI spotify = SpotifyAPIFactory.create();
    private String previous = "";
    private Track track;

    public SpotifyDisplayModule() {
        spotify.registerListener(new SpotifyListener() {
            @Override
            public void onConnect() {

            }

            @Override
            public void onTrackChanged(Track track) {
                setTrack(track);
                new Thread(() -> {
                    try {
                        System.out.println("Downloading " + track.getName());
                        setImage(spotify.getOpenAPI().requestImage(track));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }).start();
            }

            @Override
            public void onPositionChanged(int position) {

            }

            @Override
            public void onPlayBackChanged(boolean isPlaying) {

            }

            @Override
            public void onSync() {

            }

            @Override
            public void onDisconnect(Exception exception) {

            }
        });
        spotify.initialize();
    }

    @Subscribe
    public void onRender2D(Render2D event) {
        getBounding().setH(100);
        getBounding().setW(350);
        if(!this.isEnabled()) return;
        if(!spotify.isConnected()) return;

        NanoVGWrapper.startFrame();
        if(spotify.hasTrack()) {
            if(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 17, spotify.getTrack().getArtist().toUpperCase()) + 30 > (getBounding().getW() - 110)) {
                getBounding().setW(110 + NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 17, spotify.getTrack().getArtist().toUpperCase()) + 20);
            } else {
                getBounding().setW(350);
            }

            if(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, spotify.getTrack().getName()) > (getBounding().getW() - 110)) {
                getBounding().setW(110 + NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, spotify.getTrack().getName()) + 20);
            } else {
                getBounding().setW(350);
            }
        }
        String mode = AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue();

        if (mode.equals("Gradient")) {
            NanoVGHelper.getInstance().drawRoundedGradient(getBounding().getX(), getBounding().getY(), getBounding().getW(), getBounding().getH(), 10, AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1(), AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor2());
        } else if (mode.equals("Vanilla")) {
            NanoVGHelper.getInstance().drawRect(getBounding().getX(), getBounding().getY(), getBounding().getW(), getBounding().getH(), new Color(0, 0, 0, 120));
        }

        if(spotify.hasTrack() && !previous.equals(spotify.getTrack().getName())) {
            previous = spotify.getTrack().getName();
            try {
                image = spotify.getOpenAPI().requestImage(spotify.getTrack());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        if(image != null) {
            if(mode.equals("Gradient")) {
                NanoVGHelper.getInstance().drawImage(image, track.getName(), getBounding().getX() + 10, getBounding().getY() + 10, 80, 80, 10);
            } else {
                NanoVGHelper.getInstance().drawImage(image, track.getName(), getBounding().getX() + 10, getBounding().getY() + 10, 80, 80, 0);
            }
        }

        if(mode.equals("Gradient")) {
            if(spotify.hasTrack()) {
                NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, spotify.getTrack().getName(), getBounding().getX() + 110, (getBounding().getY() + getBounding().getH() / 2) - 8, 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
                NanoVGHelper.getInstance().drawString(FontStorage.SEMI_BOLD, spotify.getTrack().getArtist().toUpperCase(), getBounding().getX() + 110, (getBounding().getY() + getBounding().getH() / 2) + 14, 17, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
            } else {
                NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Nothing Playing", getBounding().getX() + 85, (getBounding().getY() + getBounding().getH() / 2), 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
            }
        } else {
            if(spotify.hasTrack()) {
                NanoVGHelper.getInstance().drawString(FontStorage.MC_REG, spotify.getTrack().getName(), getBounding().getX() + 110, (getBounding().getY() + getBounding().getH() / 2) - 8, 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
                NanoVGHelper.getInstance().drawString(FontStorage.MC_BOLD, spotify.getTrack().getArtist().toUpperCase(), getBounding().getX() + 110, (getBounding().getY() + getBounding().getH() / 2) + 14, 17, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
            } else {
                NanoVGHelper.getInstance().drawString(FontStorage.MC_REG, "Nothing Playing", getBounding().getX() + 85, (getBounding().getY() + getBounding().getH() / 2), 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
            }
        }
        NanoVGWrapper.endFrame();
    }
}