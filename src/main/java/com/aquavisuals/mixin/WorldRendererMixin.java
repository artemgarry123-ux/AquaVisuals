package com.aquavisuals.mixin;

import com.aquavisuals.config.AquaConfig;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    @Inject(method = "renderSky", at = @At("HEAD"))
    private void onRenderSky(CallbackInfo ci) {
        // Placeholder for custom sky color and stars
        // In full implementation, cancel and render custom sky with particles/stars
        if (AquaConfig.data.skyEffects) {
            // Custom sky logic here
        }
    }
}
