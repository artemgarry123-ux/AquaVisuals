package com.aquavisuals.highlight;

import com.aquavisuals.config.AquaConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;

public class BlockHighlightRenderer {
    public static void render() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.crosshairTarget instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK) {
            BlockPos pos = hit.getBlockPos();
            // Render outline with neon color, thickness, style from config
            // Using WorldRenderer or custom lines
            int color = AquaConfig.data.highlightColor;
            float thickness = AquaConfig.data.highlightThickness;
            // Style 0: standard outline, 1: neon glow, etc.
        }
    }
}
