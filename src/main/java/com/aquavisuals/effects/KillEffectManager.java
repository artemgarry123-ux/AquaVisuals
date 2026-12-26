package com.aquavisuals.effects;

import com.aquavisuals.config.AquaConfig;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;

public class KillEffectManager {
    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // Detect kills and spawn effects based on config
            // This is a simplified placeholder - real detection via events
            if (AquaConfig.data.killEffect > 0 && client.world != null) {
                // Example particle spawn near player for demo
                // Full version tracks entity deaths
            }
        });
    }

    public static void onKill(LivingEntity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) return;
        int effect = AquaConfig.data.killEffect;
        // 10 effects: particles, flashes etc.
        switch (effect) {
            case 0 -> client.world.addParticle(ParticleTypes.EXPLOSION, entity.getX(), entity.getY(), entity.getZ(), 0, 0, 0);
            case 1 -> { /* flying particles */ }
            // ... up to 9
            default -> {}
        }
    }
}
