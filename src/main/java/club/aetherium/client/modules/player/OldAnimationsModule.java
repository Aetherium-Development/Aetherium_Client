package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.BooleanSetting;

/**
 * 1.7 Animations Module
 *
 * @author thepython
 * @date 03-11-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "1.7 Animations", description = "Restores the old 1.7 animations", hud = false, category = MetaCategory.PLAYER)
public class OldAnimationsModule extends Module {
    public BooleanSetting blockHit;
    public BooleanSetting eating;
    public BooleanSetting bow;
    public BooleanSetting build;
    public BooleanSetting rod;
    public BooleanSetting swing;
    public BooleanSetting block;
    public BooleanSetting damage;

    public static OldAnimationsModule instance;

    @Override
    public void init() {
        this.blockHit = new BooleanSetting("Blockhit Animation", true);
        this.eating = new BooleanSetting("Eating Animation", true);
        this.bow = new BooleanSetting("Bow Animation", true);
        this.build = new BooleanSetting("Build Animation", true);
        this.rod = new BooleanSetting("Rod Animation", true);
        this.swing = new BooleanSetting("Swing Animation", true);
        this.block = new BooleanSetting("Block Animation", true);
        this.damage = new BooleanSetting("Damage Animation", true);

        OldAnimationsModule.instance = this;
    }
}
