package com.aquavisuals.mixin;

import com.aquavisuals.config.AquaConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class CrosshairMixin {
    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void renderCustomCrosshair(DrawContext context, CallbackInfo ci) {
        // Cancel vanilla and draw custom if enabled
        if (AquaConfig.data.crosshairShape >= 0) {
            ci.cancel();
            // Custom drawing would go here using context.fill or draw lines
            // Example: simple cross
            int centerX = context.getScaledWindowWidth() / 2;
            int centerY = context.getScaledWindowHeight() / 2;
            int color = AquaConfig.data.crosshairColor | 0xFF000000;
            float size = AquaConfig.data.crosshairSize;
            float thick = AquaConfig.data.crosshairThickness;
            // Draw based on shape (simplified)
            context.fill((int)(centerX - thick/2), (int)(centerY - size), (int)(centerX + thick/2), (int)(centerY + size), color);
            context.fill((int)(centerX - size), (int)(centerY - thick/2), (int)(centerX + size), (int)(centerY + thick/2), color);
        }
    }
}
