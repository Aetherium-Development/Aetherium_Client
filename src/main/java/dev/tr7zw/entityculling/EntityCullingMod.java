package dev.tr7zw.entityculling;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.event.Event;
import club.aetherium.client.event.EventTick;
import com.google.common.eventbus.Subscribe;
import io.github.nevalackin.radbus.Listen;

public class EntityCullingMod extends EntityCullingModBase {
    //Forge only
    private boolean onServer = false;
    
    public EntityCullingMod() {
        try {
            Class clientClass = net.minecraft.client.Minecraft.class;
        }catch(Throwable ex) {
            System.out.println("EntityCulling Mod installed on a Server. Going to sleep.");
            onServer = true;
            return;
        }

        onInitialize();
    }

    @Override
    public void initModloader() {

    }
    
    @Listen
    public void doClientTick(EventTick event) {
        this.clientTick();
    }
    
    @Listen
    public void doWorldTick(EventTick event) {
        this.worldTick();
    }
}
