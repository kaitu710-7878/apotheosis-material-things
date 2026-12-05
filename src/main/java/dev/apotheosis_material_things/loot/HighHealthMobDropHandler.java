package dev.apotheosis_material_things.loot;

import dev.apotheosis_material_things.ApotheosisMaterialThings;
import dev.apotheosis_material_things.config.ModConfig;
import dev.shadowsoffire.apotheosis.adventure.loot.LootRarity;
import dev.shadowsoffire.apotheosis.adventure.loot.RarityRegistry;
import dev.shadowsoffire.apotheosis.adventure.socket.gem.Gem;
import dev.shadowsoffire.apotheosis.adventure.socket.gem.GemRegistry;
import dev.shadowsoffire.placebo.reload.DynamicHolder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles bonus drops (random gems and health-scaled rarity materials) for mobs with high max health.
 */
@Mod.EventBusSubscriber(modid = ApotheosisMaterialThings.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class HighHealthMobDropHandler {

    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide()) {
            return;
        }
        if (entity instanceof Player) {
            return;
        }
        if (ModConfig.COMMON.highHpDropsHostileOnly.get() && !isHostileMob(entity)) {
            return;
        }
        if (ModConfig.COMMON.highHpDropsRequirePlayerKill.get()
                && !(event.getSource().getEntity() instanceof Player)) {
            return;
        }

        double maxHealth = entity.getMaxHealth();
        RandomSource random = entity.getRandom();

        tryDropRandomGem(event, entity, maxHealth, random);
        tryDropScaledMaterial(event, entity, maxHealth, random);
    }

    private static boolean isHostileMob(LivingEntity entity) {
        return entity instanceof Enemy || entity.getType().getCategory() == MobCategory.MONSTER;
    }

    private static void tryDropRandomGem(LivingDropsEvent event, LivingEntity entity, double maxHealth, RandomSource random) {
        if (!ModConfig.COMMON.enableHighHpGemDrop.get()) {
            return;
        }

        double minHealth = ModConfig.COMMON.gemMinMaxHealth.get();
        if (maxHealth < minHealth) {
            return;
        }

        double baseChance = ModConfig.COMMON.gemBaseChance.get();
        double healthStep = ModConfig.COMMON.gemHealthStep.get();
        double chancePerStep = ModConfig.COMMON.gemChancePerStep.get();
        double maxChance = ModConfig.COMMON.gemMaxChance.get();

        int steps = (int) Math.floor((maxHealth - minHealth) / healthStep);
        double chance = Math.min(maxChance, baseChance + (steps * chancePerStep));
        if (chance <= 0.0D || random.nextDouble() >= chance) {
            return;
        }

        ItemStack gemStack = createRandomGemAnyRarity(random);
        if (!gemStack.isEmpty()) {
            spawnDrop(event, entity, gemStack);
        }
    }

    private static void tryDropScaledMaterial(LivingDropsEvent event, LivingEntity entity, double maxHealth, RandomSource random) {
        if (!ModConfig.COMMON.enableHighHpMaterialDrop.get()) {
            return;
        }

        double dropChance = ModConfig.COMMON.highHpMaterialDropChance.get();
        if (dropChance <= 0.0D || random.nextDouble() >= dropChance) {
            return;
        }

        List<LootRarity> orderedRarities = getOrderedBoundRarities();
        if (orderedRarities.isEmpty()) {
            return;
        }

        double step = ModConfig.COMMON.highHpMaterialHealthStep.get();
        int tierIndex = Math.max(0, (int) Math.floor(maxHealth / step));
        int clampedIndex = Math.min(tierIndex, orderedRarities.size() - 1);

        Item material = findMaterialAtOrBelow(orderedRarities, clampedIndex);
        if (material != null && material != Items.AIR) {
            spawnDrop(event, entity, new ItemStack(material));
        }
    }

    private static ItemStack createRandomGemAnyRarity(RandomSource random) {
        List<LootRarity> rarities = getOrderedBoundRarities();
        List<Gem> allGems = new ArrayList<>(GemRegistry.INSTANCE.getValues());
        if (rarities.isEmpty() || allGems.isEmpty()) {
            return ItemStack.EMPTY;
        }

        // Pick a rarity uniformly across all registered rarities (including Apotheotic Additions).
        LootRarity chosenRarity = rarities.get(random.nextInt(rarities.size()));
        List<Gem> supportingGems = new ArrayList<>();
        for (Gem gem : allGems) {
            if (supportsRarity(gem, chosenRarity)) {
                supportingGems.add(gem);
            }
        }

        if (!supportingGems.isEmpty()) {
            Gem chosenGem = supportingGems.get(random.nextInt(supportingGems.size()));
            return GemRegistry.createGemStack(chosenGem, chosenRarity);
        }

        // Fallback: pick any valid (gem, rarity) pair if the chosen rarity has no supporting gems.
        List<GemRarityPair> validPairs = new ArrayList<>();
        for (Gem gem : allGems) {
            for (LootRarity rarity : rarities) {
                if (supportsRarity(gem, rarity)) {
                    validPairs.add(new GemRarityPair(gem, rarity));
                }
            }
        }

        if (validPairs.isEmpty()) {
            return ItemStack.EMPTY;
        }
        GemRarityPair pair = validPairs.get(random.nextInt(validPairs.size()));
        return GemRegistry.createGemStack(pair.gem(), pair.rarity());
    }

    private static boolean supportsRarity(Gem gem, LootRarity rarity) {
        return rarity.isAtLeast(gem.getMinRarity()) && rarity.isAtMost(gem.getMaxRarity());
    }

    private static List<LootRarity> getOrderedBoundRarities() {
        List<LootRarity> result = new ArrayList<>();
        for (DynamicHolder<LootRarity> holder : RarityRegistry.INSTANCE.getOrderedRarities()) {
            if (holder.isBound()) {
                result.add(holder.get());
            }
        }
        return result;
    }

    private static Item findMaterialAtOrBelow(List<LootRarity> orderedRarities, int startIndex) {
        for (int i = startIndex; i >= 0; i--) {
            Item material = orderedRarities.get(i).getMaterial();
            if (material != null && material != Items.AIR) {
                return material;
            }
        }
        return Items.AIR;
    }

    private static void spawnDrop(LivingDropsEvent event, LivingEntity entity, ItemStack stack) {
        event.getDrops().add(new ItemEntity(
                entity.level(),
                entity.getX(),
                entity.getY(),
                entity.getZ(),
                stack
        ));
    }

    private record GemRarityPair(Gem gem, LootRarity rarity) {
    }
}
