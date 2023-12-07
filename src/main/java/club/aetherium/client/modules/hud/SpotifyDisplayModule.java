package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.EventRenderHud;
import com.google.common.eventbus.Subscribe;
import de.labystudio.spotifyapi.SpotifyAPI;
import de.labystudio.spotifyapi.SpotifyAPIFactory;
import de.labystudio.spotifyapi.SpotifyListener;
import de.labystudio.spotifyapi.model.Track;
import lombok.Setter;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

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
    public void onRender2D(EventRenderHud event) {
        getBoundedRectangle().setH(100);
        getBoundedRectangle().setW(350);
        if(!this.isEnabled()) return;
        if(!spotify.isConnected()) return;

        NanoVGWrapper.startFrame();
        if(spotify.hasTrack()) {
            if(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 17, spotify.getTrack().getArtist().toUpperCase()) + 30 > (getBoundedRectangle().getW() - 110)) {
                getBoundedRectangle().setW(110 + NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 17, spotify.getTrack().getArtist().toUpperCase()) + 20);
            } else {
                getBoundedRectangle().setW(350);
            }

            if(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, spotify.getTrack().getName()) > (getBoundedRectangle().getW() - 110)) {
                getBoundedRectangle().setW(110 + NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, spotify.getTrack().getName()) + 20);
            } else {
                getBoundedRectangle().setW(350);
            }
        }
        String mode = AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue();

        if (mode.equals("Gradient")) {
            NanoVGHelper.getInstance().drawRoundedGradient(getBoundedRectangle().getX(), getBoundedRectangle().getY(), getBoundedRectangle().getW(), getBoundedRectangle().getH(), 10, AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1(), AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor2());
        } else if (mode.equals("Vanilla")) {
            NanoVGHelper.getInstance().drawRect(getBoundedRectangle().getX(), getBoundedRectangle().getY(), getBoundedRectangle().getW(), getBoundedRectangle().getH(), new Color(0, 0, 0, 120));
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
                NanoVGHelper.getInstance().drawImage(image, track.getName(), getBoundedRectangle().getX() + 10, getBoundedRectangle().getY() + 10, 80, 80, 10);
            } else {
                NanoVGHelper.getInstance().drawImage(image, track.getName(), getBoundedRectangle().getX() + 10, getBoundedRectangle().getY() + 10, 80, 80, 0);
            }
        }

        if(mode.equals("Gradient")) {
            if(spotify.hasTrack()) {
                NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, spotify.getTrack().getName(), getBoundedRectangle().getX() + 110, (getBoundedRectangle().getY() + getBoundedRectangle().getH() / 2) - 8, 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
                NanoVGHelper.getInstance().drawString(FontStorage.SEMI_BOLD, spotify.getTrack().getArtist().toUpperCase(), getBoundedRectangle().getX() + 110, (getBoundedRectangle().getY() + getBoundedRectangle().getH() / 2) + 14, 17, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
            } else {
                NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Nothing Playing", getBoundedRectangle().getX() + 85, (getBoundedRectangle().getY() + getBoundedRectangle().getH() / 2), 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
            }
        } else {
            if(spotify.hasTrack()) {
                NanoVGHelper.getInstance().drawString(FontStorage.MC_REG, spotify.getTrack().getName(), getBoundedRectangle().getX() + 110, (getBoundedRectangle().getY() + getBoundedRectangle().getH() / 2) - 8, 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
                NanoVGHelper.getInstance().drawString(FontStorage.MC_BOLD, spotify.getTrack().getArtist().toUpperCase(), getBoundedRectangle().getX() + 110, (getBoundedRectangle().getY() + getBoundedRectangle().getH() / 2) + 14, 17, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
            } else {
                NanoVGHelper.getInstance().drawString(FontStorage.MC_REG, "Nothing Playing", getBoundedRectangle().getX() + 85, (getBoundedRectangle().getY() + getBoundedRectangle().getH() / 2), 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
            }
        }
        NanoVGWrapper.endFrame();
    }
}