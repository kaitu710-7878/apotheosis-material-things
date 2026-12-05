package dev.apotheosis_material_things.config;

import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

/**
 * Common configuration for Apotheosis Material Things.
 */
public class ModConfig {
    public static final ForgeConfigSpec COMMON_SPEC;
    public static final CommonConfig COMMON;

    static {
        Pair<CommonConfig, ForgeConfigSpec> specPair = new ForgeConfigSpec.Builder().configure(CommonConfig::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }

    public static class CommonConfig {
        public final ForgeConfigSpec.BooleanValue enableCommonMaterialDrop;
        public final ForgeConfigSpec.DoubleValue dropChance;
        public final ForgeConfigSpec.DoubleValue lootingBonusPerLevel;
        public final ForgeConfigSpec.BooleanValue requirePlayerKill;

        public final ForgeConfigSpec.BooleanValue enableHighHpGemDrop;
        public final ForgeConfigSpec.DoubleValue gemMinMaxHealth;
        public final ForgeConfigSpec.DoubleValue gemBaseChance;
        public final ForgeConfigSpec.DoubleValue gemHealthStep;
        public final ForgeConfigSpec.DoubleValue gemChancePerStep;
        public final ForgeConfigSpec.DoubleValue gemMaxChance;

        public final ForgeConfigSpec.BooleanValue enableHighHpMaterialDrop;
        public final ForgeConfigSpec.DoubleValue highHpMaterialDropChance;
        public final ForgeConfigSpec.DoubleValue highHpMaterialHealthStep;

        public final ForgeConfigSpec.BooleanValue highHpDropsHostileOnly;
        public final ForgeConfigSpec.BooleanValue highHpDropsRequirePlayerKill;

        public CommonConfig(ForgeConfigSpec.Builder builder) {
            builder.push("hostile_mob_drops");

            enableCommonMaterialDrop = builder
                    .comment("Enable common rarity material drops from hostile mobs.")
                    .translation("config.apotheosis_material_things.enable_common_material_drop")
                    .define("enableCommonMaterialDrop", true);

            dropChance = builder
                    .comment("Base drop chance for common rarity material from hostile mobs (0.04 = 4%).")
                    .translation("config.apotheosis_material_things.drop_chance")
                    .defineInRange("dropChance", 0.04D, 0.0D, 1.0D);

            lootingBonusPerLevel = builder
                    .comment("Additional drop chance per level of Looting (0.01 = +1% per level).")
                    .translation("config.apotheosis_material_things.looting_bonus_per_level")
                    .defineInRange("lootingBonusPerLevel", 0.01D, 0.0D, 1.0D);

            requirePlayerKill = builder
                    .comment("If true, common rarity materials only drop when killed by a player.")
                    .translation("config.apotheosis_material_things.require_player_kill")
                    .define("requirePlayerKill", false);

            builder.pop();

            builder.push("high_hp_mob_drops");

            highHpDropsHostileOnly = builder
                    .comment("If true, high-HP bonus drops (gems and tiered materials) only apply to hostile mobs.")
                    .translation("config.apotheosis_material_things.high_hp_drops_hostile_only")
                    .define("highHpDropsHostileOnly", true);

            highHpDropsRequirePlayerKill = builder
                    .comment("If true, high-HP bonus drops only trigger when killed by a player.")
                    .translation("config.apotheosis_material_things.high_hp_drops_require_player_kill")
                    .define("highHpDropsRequirePlayerKill", false);

            enableHighHpGemDrop = builder
                    .comment("Enable random gem drops from mobs with high max health.")
                    .translation("config.apotheosis_material_things.enable_high_hp_gem_drop")
                    .define("enableHighHpGemDrop", true);

            gemMinMaxHealth = builder
                    .comment("Minimum max health required for a mob to drop a random gem.")
                    .translation("config.apotheosis_material_things.gem_min_max_health")
                    .defineInRange("gemMinMaxHealth", 50.0D, 1.0D, 1000000.0D);

            gemBaseChance = builder
                    .comment("Base drop chance for a random gem once max health reaches gemMinMaxHealth (0.01 = 1%).")
                    .translation("config.apotheosis_material_things.gem_base_chance")
                    .defineInRange("gemBaseChance", 0.01D, 0.0D, 1.0D);

            gemHealthStep = builder
                    .comment("Max health increment above gemMinMaxHealth required to gain gemChancePerStep.")
                    .translation("config.apotheosis_material_things.gem_health_step")
                    .defineInRange("gemHealthStep", 100.0D, 1.0D, 1000000.0D);

            gemChancePerStep = builder
                    .comment("Additional gem drop chance gained for each gemHealthStep above gemMinMaxHealth (0.01 = +1%).")
                    .translation("config.apotheosis_material_things.gem_chance_per_step")
                    .defineInRange("gemChancePerStep", 0.01D, 0.0D, 1.0D);

            gemMaxChance = builder
                    .comment("Maximum total drop chance for a random gem (1.0 = 100%).")
                    .translation("config.apotheosis_material_things.gem_max_chance")
                    .defineInRange("gemMaxChance", 1.0D, 0.0D, 1.0D);

            enableHighHpMaterialDrop = builder
                    .comment("Enable tiered rarity material drops scaled by mob max health (separate from loot table common drops).")
                    .translation("config.apotheosis_material_things.enable_high_hp_material_drop")
                    .define("enableHighHpMaterialDrop", true);

            highHpMaterialDropChance = builder
                    .comment("Flat drop chance for a health-scaled rarity material (0.01 = 1%).")
                    .translation("config.apotheosis_material_things.high_hp_material_drop_chance")
                    .defineInRange("highHpMaterialDropChance", 0.01D, 0.0D, 1.0D);

            highHpMaterialHealthStep = builder
                    .comment("Max health step per rarity tier (<100 = Common, 100+ = Uncommon, +1 tier per step).")
                    .translation("config.apotheosis_material_things.high_hp_material_health_step")
                    .defineInRange("highHpMaterialHealthStep", 100.0D, 1.0D, 1000000.0D);

            builder.pop();
        }
    }
}
