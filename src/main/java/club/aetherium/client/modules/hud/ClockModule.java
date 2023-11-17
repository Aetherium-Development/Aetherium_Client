package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Clock Module
 *
 * @author zslddd
 * @date 01-11-2023
 * @project Aetherium_Client
 */

@ModuleMetadata(name = "Clock", description = "Display the current time on the screen") // very simple shit ykyk
public class ClockModule extends Module {
    @Override
    public String getText() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        Date currentTime = new Date();
        return sdf.format(currentTime);
    }
}
