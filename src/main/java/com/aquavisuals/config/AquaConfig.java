package com.aquavisuals.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class AquaConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = FabricLoader.getInstance().getConfigDir().resolve("aquavisuals.json").toFile();

    public static ConfigData data = new ConfigData();

    public static void load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                data = GSON.fromJson(reader, ConfigData.class);
                if (data == null) data = new ConfigData();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(data, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static class ConfigData {
        public int skyColor = 0x0A0A1A;
        public boolean starsEnabled = true;
        public boolean skyEffects = true;
        public int killEffect = 0; // 0-9
        public int highlightColor = 0x00FFFF;
        public float highlightThickness = 2.0f;
        public int highlightStyle = 0;
        public int crosshairShape = 0; // 0=cross, 1=dot, 2=square, 3=X
        public int crosshairColor = 0xFFFFFF;
        public float crosshairSize = 8.0f;
        public float crosshairThickness = 1.5f;
        public float crosshairGap = 3.0f;
        public int particleReduction = 50; // percent
        public boolean visualEffects = true;
    }
}
