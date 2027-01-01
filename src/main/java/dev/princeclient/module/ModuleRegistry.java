package dev.princeclient.module;

import dev.princeclient.module.impl.ArrowCounterHudModule;
import dev.princeclient.module.impl.ClockHudModule;
import dev.princeclient.module.impl.FpsGraphHudModule;
import dev.princeclient.module.impl.SaturationHudModule;
import dev.princeclient.module.impl.WeatherHudModule;
import dev.princeclient.module.impl.AirSupplyHudModule;
import dev.princeclient.module.impl.AttackCooldownHudModule;
import dev.princeclient.module.impl.ChunkInfoHudModule;
import dev.princeclient.module.impl.FallDistanceHudModule;
import dev.princeclient.module.impl.OffhandHudModule;
import dev.princeclient.module.impl.BlockDistanceHudModule;
import dev.princeclient.module.impl.EntityDistanceHudModule;
import dev.princeclient.module.impl.NetherCoordsHudModule;
import dev.princeclient.module.impl.TargetHealthBarModule;
import dev.princeclient.module.impl.WorldTimeHudModule;
import dev.princeclient.module.impl.InventorySpaceHudModule;
import dev.princeclient.module.impl.PlayerStateHudModule;
import dev.princeclient.module.impl.TargetArmorHudModule;
import dev.princeclient.module.impl.TargetHeldItemHudModule;
import dev.princeclient.module.impl.WorldAgeHudModule;
import dev.princeclient.module.impl.GameModeHudModule;
import dev.princeclient.module.impl.PlayerRotationHudModule;
import dev.princeclient.module.impl.PlayerVelocityHudModule;
import dev.princeclient.module.impl.ServerAddressHudModule;
import dev.princeclient.module.impl.TargetPingHudModule;
import dev.princeclient.module.impl.ArmorDisplayHudModule;
import dev.princeclient.module.impl.BiomeTemperatureHudModule;
import dev.princeclient.module.impl.TargetAbsorptionHudModule;
import dev.princeclient.module.impl.TargetEffectsHudModule;
import dev.princeclient.module.impl.TargetHealthPercentHudModule;
import dev.princeclient.module.impl.ChunkSectionHudModule;
import dev.princeclient.module.impl.HotbarSlotHudModule;
import dev.princeclient.module.impl.InventoryUsageHudModule;
import dev.princeclient.module.impl.PreciseCoordinatesHudModule;
import dev.princeclient.module.impl.TargetNameHudModule;
import dev.princeclient.module.impl.ArmorHudModule;
import dev.princeclient.module.impl.WorldInfoHudModule;
import dev.princeclient.module.impl.HeldItemHudModule;
import dev.princeclient.module.impl.HungerHudModule;
import dev.princeclient.module.impl.BiomeHudModule;
import dev.princeclient.module.impl.BlockInfoHudModule;
import dev.princeclient.module.impl.CombatItemsHudModule;
import dev.princeclient.module.impl.CompassHudModule;
import dev.princeclient.module.impl.CustomCrosshairModule;
import dev.princeclient.module.impl.DurabilityAlertModule;
import dev.princeclient.module.impl.DamageFlashModule;
import dev.princeclient.module.impl.ExperienceHudModule;
import dev.princeclient.module.impl.EntityCounterHudModule;
import dev.princeclient.module.impl.FullbrightModule;
import dev.princeclient.module.impl.InfoHudModule;
import dev.princeclient.module.impl.KeystrokesHudModule;
import dev.princeclient.module.impl.LightLevelHudModule;
import dev.princeclient.module.impl.LowHealthAlertModule;
import dev.princeclient.module.impl.NoViewBobbingModule;
import dev.princeclient.module.impl.PingHudModule;
import dev.princeclient.module.impl.PotionHudModule;
import dev.princeclient.module.impl.ReachHudModule;
import dev.princeclient.module.impl.SpeedHudModule;
import dev.princeclient.module.impl.TargetInfoModule;
import dev.princeclient.module.impl.TotemCounterModule;

public final class ModuleRegistry {
    private ModuleRegistry() {}

    public static void registerAll(ModuleManager manager) {
        // VISUALS: implementados
        manager.register(new FullbrightModule());
        manager.register(new NoViewBobbingModule());

        // VISUALS: estrutura para implementacoes futuras
        add(manager, "3D UI", ModuleCategory.VISUALS);
        add(manager, "Ambient Particles", ModuleCategory.VISUALS);
        add(manager, "Astral Weapon Trails", ModuleCategory.VISUALS);
        add(manager, "Crystal View", ModuleCategory.VISUALS);
        add(manager, "EchoHand", ModuleCategory.VISUALS);
        add(manager, "Flame Hands", ModuleCategory.VISUALS);
        add(manager, "Fog", ModuleCategory.VISUALS);
        add(manager, "Hand Chams", ModuleCategory.VISUALS);
        add(manager, "Hide Armour", ModuleCategory.VISUALS);
        add(manager, "Motion Blur", ModuleCategory.VISUALS);
        add(manager, "Pearl Particles", ModuleCategory.VISUALS);
        add(manager, "Player Trail", ModuleCategory.VISUALS);
        add(manager, "ViewModel", ModuleCategory.VISUALS);
        add(manager, "Sword Models", ModuleCategory.VISUALS);

        // EFEITOS DE COMBATE: apenas feedback visual/sonoro, sem automacao
        add(manager, "Hit Sounds", ModuleCategory.COMBAT);
        add(manager, "HitFX", ModuleCategory.COMBAT);
        add(manager, "JumpFX", ModuleCategory.COMBAT);
        add(manager, "KillFX", ModuleCategory.COMBAT);
        add(manager, "TargetAura", ModuleCategory.COMBAT);
        add(manager, "Totem Pop Effect", ModuleCategory.COMBAT);

        // ANIMATIONS
        add(manager, "Animations", ModuleCategory.ANIMATIONS);
        add(manager, "Emotes", ModuleCategory.ANIMATIONS);
        add(manager, "GUI Animation", ModuleCategory.ANIMATIONS);
        add(manager, "Idle Emote", ModuleCategory.ANIMATIONS);
        add(manager, "Old Hitting", ModuleCategory.ANIMATIONS);
        add(manager, "Walk Style", ModuleCategory.ANIMATIONS);

        // COSMETICS
        add(manager, "Capes", ModuleCategory.COSMETICS);
        add(manager, "China Hat", ModuleCategory.COSMETICS);
        add(manager, "Headless Korblox", ModuleCategory.COSMETICS);
        add(manager, "Cosmetic Sharing", ModuleCategory.COSMETICS);
        add(manager, "Crypto Pets", ModuleCategory.COSMETICS);
        add(manager, "Pets", ModuleCategory.COSMETICS);
        add(manager, "Player Model", ModuleCategory.COSMETICS);
        add(manager, "Skin Changer", ModuleCategory.COSMETICS);
        add(manager, "Totem Skins", ModuleCategory.COSMETICS);
        add(manager, "Wings", ModuleCategory.COSMETICS);

        // WORLD
        add(manager, "Celestial Weather", ModuleCategory.WORLD);
        add(manager, "CustomSky", ModuleCategory.WORLD);
        add(manager, "Dark Ground", ModuleCategory.WORLD);
        add(manager, "Realistic Water", ModuleCategory.WORLD);
        add(manager, "Snow Ground", ModuleCategory.WORLD);
        add(manager, "TimeChanger", ModuleCategory.WORLD);
        add(manager, "Waving Foliage", ModuleCategory.WORLD);
        add(manager, "Wet Ground", ModuleCategory.WORLD);
        add(manager, "WorldColor", ModuleCategory.WORLD);
        add(manager, "World Menu", ModuleCategory.WORLD);

        // RENDER
        manager.register(new InfoHudModule());
        manager.register(new ArmorHudModule());
        manager.register(new KeystrokesHudModule());
        manager.register(new PingHudModule());
        manager.register(new TargetInfoModule());
        manager.register(new SpeedHudModule());
        manager.register(new PotionHudModule());
        manager.register(new WorldInfoHudModule());
        manager.register(new HeldItemHudModule());
        manager.register(new BiomeHudModule());
        manager.register(new TotemCounterModule());
        manager.register(new LightLevelHudModule());
        manager.register(new DurabilityAlertModule());
        manager.register(new HungerHudModule());
        manager.register(new ExperienceHudModule());
        manager.register(new EntityCounterHudModule());
        manager.register(new BlockInfoHudModule());
        manager.register(new ReachHudModule());
        manager.register(new CombatItemsHudModule());
        manager.register(new CompassHudModule());
        manager.register(new LowHealthAlertModule());
        manager.register(new DamageFlashModule());
        manager.register(new CustomCrosshairModule());
        manager.register(new ArrowCounterHudModule());
        manager.register(new ClockHudModule());
        manager.register(new FpsGraphHudModule());
        manager.register(new SaturationHudModule());
        manager.register(new WeatherHudModule());
        manager.register(new AirSupplyHudModule());
        manager.register(new AttackCooldownHudModule());
        manager.register(new ChunkInfoHudModule());
        manager.register(new FallDistanceHudModule());
        manager.register(new OffhandHudModule());
        manager.register(new BlockDistanceHudModule());
        manager.register(new EntityDistanceHudModule());
        manager.register(new NetherCoordsHudModule());
        manager.register(new TargetHealthBarModule());
        manager.register(new WorldTimeHudModule());
        manager.register(new InventorySpaceHudModule());
        manager.register(new PlayerStateHudModule());
        manager.register(new TargetArmorHudModule());
        manager.register(new TargetHeldItemHudModule());
        manager.register(new WorldAgeHudModule());
        manager.register(new GameModeHudModule());
        manager.register(new PlayerRotationHudModule());
        manager.register(new PlayerVelocityHudModule());
        manager.register(new ServerAddressHudModule());
        manager.register(new TargetPingHudModule());
        manager.register(new ArmorDisplayHudModule());
        manager.register(new BiomeTemperatureHudModule());
        manager.register(new TargetAbsorptionHudModule());
        manager.register(new TargetEffectsHudModule());
        manager.register(new TargetHealthPercentHudModule());
        manager.register(new ChunkSectionHudModule());
        manager.register(new HotbarSlotHudModule());
        manager.register(new InventoryUsageHudModule());
        manager.register(new PreciseCoordinatesHudModule());
        manager.register(new TargetNameHudModule());
        add(manager, "Click Pulse", ModuleCategory.RENDER);
        add(manager, "Item Physic", ModuleCategory.RENDER);
        add(manager, "Line Glyphs", ModuleCategory.RENDER);
        add(manager, "SelfVisuals", ModuleCategory.RENDER);
        add(manager, "Sky Shader", ModuleCategory.RENDER);

        // MISC
        add(manager, "No Block Rotation", ModuleCategory.MISC);
        add(manager, "WorldLyrics", ModuleCategory.MISC);
        add(manager, "Yart", ModuleCategory.MISC);
    }

    private static void add(ModuleManager manager, String name, ModuleCategory category) {
        manager.register(new FeatureModule(name, "Ainda nao implementado.", category));
    }
}
