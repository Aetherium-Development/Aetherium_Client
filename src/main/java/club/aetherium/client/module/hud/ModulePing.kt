package club.aetherium.client.module.hud;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "ping", category = IMetadata.Category.HUD)
public class ModulePing extends AbstractModule {

    public ModulePing() {
        super();
    }
    public String getText() {
        return ((this.mc.getNetHandler() != null && this.mc.getNetHandler().getPlayerInfo(this.mc.thePlayer.getUniqueID()) != null) ? String.valueOf(this.mc.getNetHandler().getPlayerInfo(this.mc.thePlayer.getUniqueID()).getResponseTime()) : -1) + " ms";
    }
}