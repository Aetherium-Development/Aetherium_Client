package club.aetherium.client.module.hud;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "clock", category = IMetadata.Category.HUD)
public class ModuleClock extends AbstractModule {
    public ModuleClock() {
        super();
    }

    @Override
    public String getText() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        Date currentTime = new Date();
        return sdf.format(currentTime);
    }
}