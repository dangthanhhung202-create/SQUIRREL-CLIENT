package com.squirrel.client.core;

import com.squirrel.client.module.Category;
import com.squirrel.client.module.Module;
import com.squirrel.client.module.ModuleManager;
import com.squirrel.client.settings.BooleanSetting;
import com.squirrel.client.settings.ModeSetting;
import com.squirrel.client.settings.NumberSetting;

public class ModuleRegistry {
    public static void registerModules() {
        ModuleManager mm = ModuleManager.getInstance();

        // ================= 1. COMBAT =================
        register(mm, "CPS Counter", Category.COMBAT);
        register(mm, "Hit Sound", Category.COMBAT, new ModeSetting("Sound", "Ding", "Ding", "Orb", "Click"));
        register(mm, "Hit Color", Category.COMBAT, new NumberSetting("Alpha", 0.4, 0.1, 1.0, 0.1));
        register(mm, "Damage Indicator", Category.COMBAT);
        register(mm, "Target HUD", Category.COMBAT, new ModeSetting("Style", "Modern", "Modern", "Compact"));
        register(mm, "Crosshair", Category.COMBAT);
        register(mm, "Attack Indicator", Category.COMBAT);
        register(mm, "Combo Counter", Category.COMBAT);
        register(mm, "Hit Animation", Category.COMBAT, new ModeSetting("Mode", "1.7", "1.7", "Block", "Spin"));
        register(mm, "Target Info", Category.COMBAT);

        // ================= 2. MOVEMENT =================
        register(mm, "Toggle Sprint", Category.MOVEMENT, new BooleanSetting("HUD Text", true));
        register(mm, "Sprint Status", Category.MOVEMENT);
        register(mm, "Speedometer", Category.MOVEMENT, new ModeSetting("Unit", "BPS", "BPS", "KM/H"));
        register(mm, "Direction HUD", Category.MOVEMENT);
        register(mm, "Coordinates", Category.MOVEMENT);
        register(mm, "Motion Tracker", Category.MOVEMENT);
        register(mm, "Zoom", Category.MOVEMENT, new NumberSetting("Zoom Factor", 4.0, 2.0, 10.0, 0.5), new BooleanSetting("Smooth", true));
        register(mm, "Free Look", Category.MOVEMENT);
        register(mm, "Smooth Camera", Category.MOVEMENT);
        register(mm, "Camera Perspective", Category.MOVEMENT);

        // ================= 3. RENDER =================
        register(mm, "Fullbright", Category.RENDER, new ModeSetting("Mode", "Gamma", "Gamma", "NightVision"));
        register(mm, "Custom Crosshair", Category.RENDER, new NumberSetting("Size", 4.0, 1.0, 10.0, 0.5), new BooleanSetting("Dot", true));
        register(mm, "Custom Nametag", Category.RENDER, new BooleanSetting("Show Health", true));
        register(mm, "Item Physics", Category.RENDER, new NumberSetting("Rotate Speed", 1.0, 0.5, 3.0, 0.1));
        register(mm, "Potion HUD", Category.RENDER);
        register(mm, "Armor HUD", Category.RENDER, new BooleanSetting("Show Durability", true));
        register(mm, "Item Durability", Category.RENDER);
        register(mm, "Time Changer", Category.RENDER, new NumberSetting("Time", 1000, 0, 24000, 500));
        register(mm, "Weather Changer", Category.RENDER, new ModeSetting("Weather", "Clear", "Clear", "Rain", "Thunder"));
        register(mm, "Custom Font", Category.RENDER);
        register(mm, "Entity Counter", Category.RENDER);
        register(mm, "Block Information", Category.RENDER);
        register(mm, "Biome Display", Category.RENDER);
        register(mm, "World Time", Category.RENDER);
        register(mm, "Item Merger", Category.RENDER);

        // ================= 4. PLAYER =================
        register(mm, "Auto Tool", Category.PLAYER, new BooleanSetting("Switch Back", true));
        register(mm, "Auto Eat", Category.PLAYER, new NumberSetting("Min Hunger", 14, 1, 20, 1));
        register(mm, "Auto Respawn", Category.PLAYER);
        register(mm, "Inventory HUD", Category.PLAYER);
        register(mm, "Item Counter", Category.PLAYER);
        register(mm, "Durability Warning", Category.PLAYER, new NumberSetting("Threshold %", 15, 5, 50, 5));
        register(mm, "Keystrokes", Category.PLAYER, new BooleanSetting("Show CPS", true), new BooleanSetting("Show Space", true));
        register(mm, "CPS Display", Category.PLAYER);
        register(mm, "Coordinates HUD", Category.PLAYER);
        register(mm, "Session Info", Category.PLAYER);
        register(mm, "Status Effects", Category.PLAYER);
        register(mm, "Notifications", Category.PLAYER);

        // ================= 5. MISC =================
        register(mm, "Watermark", Category.MISC);
        register(mm, "FPS Counter", Category.MISC);
        register(mm, "Ping Display", Category.MISC);
        register(mm, "Module Array List", Category.MISC);
        register(mm, "Waypoints", Category.MISC);
        register(mm, "Direction Compass", Category.MISC);
        register(mm, "Minimap", Category.MISC, new NumberSetting("Size", 80, 50, 150, 5));
        register(mm, "Click GUI", Category.MISC);
        register(mm, "HUD Editor", Category.MISC);
        register(mm, "Theme Changer", Category.MISC, new ModeSetting("Theme", "Dark", "Dark", "Midnight", "Ocean"));
        register(mm, "Config Manager", Category.MISC);
        register(mm, "Keybind Manager", Category.MISC);
        register(mm, "Touch Controls", Category.MISC);
        register(mm, "Menu Customization", Category.MISC);
    }

    private static void register(ModuleManager mm, String name, Category category, com.squirrel.client.settings.Setting<?>... settings) {
        Module mod = new Module(name, category) {};
        for (com.squirrel.client.settings.Setting<?> s : settings) {
            mod.addSetting(s);
        }
        mm.register(mod);
    }
                 }
