package com.etbw2.curios.config;

import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

/**
 * ETBW2 Curios 模组配置
 * <p>
 * 使用 COMMON 类型配置，双端均加载。
 * 配置文件路径：config/etbw2_curios-common.toml
 */
public class Etbw2Config {

    public static final ForgeConfigSpec COMMON_SPEC;
    public static final Common COMMON;

    static {
        final Pair<Common, ForgeConfigSpec> pair = new ForgeConfigSpec.Builder().configure(Common::new);
        COMMON_SPEC = pair.getRight();
        COMMON = pair.getLeft();
    }

    public static class Common {

        // ==================== Shadow Amulet ====================

        /** Shadow Amulet 初始耐久（等级 1 时的最大耐久） */
        public final ForgeConfigSpec.IntValue shadowAmuletBaseDurability;

        /** Shadow Amulet 每次升级增加的耐久上限 */
        public final ForgeConfigSpec.IntValue shadowAmuletDurabilityPerLevel;

        /** Shadow Amulet 升级时恢复的耐久值 */
        public final ForgeConfigSpec.IntValue shadowAmuletUpgradeHeal;

        /** Shadow Amulet 修理时每次恢复的耐久值 */
        public final ForgeConfigSpec.IntValue shadowAmuletRepairAmount;

        /** Shadow Amulet 升级消耗的经验等级 */
        public final ForgeConfigSpec.IntValue shadowAmuletUpgradeXpCost;

        /** Shadow Amulet 修理消耗的经验等级 */
        public final ForgeConfigSpec.IntValue shadowAmuletRepairXpCost;

        /** Shadow Amulet 每级递增的额外经验消耗（叠加到基础消耗上） */
        public final ForgeConfigSpec.IntValue shadowAmuletUpgradeXpIncrement;

        /** Shadow Amulet 升级材料物品 ID（如 "etbw2:shadow_crystal"），留空则使用默认 */
        public final ForgeConfigSpec.ConfigValue<String> shadowAmuletUpgradeItem;

        /** Shadow Amulet 修理材料物品 ID（如 "etbw2:shadow_essence"），留空则使用默认 */
        public final ForgeConfigSpec.ConfigValue<String> shadowAmuletRepairItem;

        Common(ForgeConfigSpec.Builder builder) {
            builder.comment("ETBW2 Curios Configuration - Common Settings");

            builder.push("shadow_amulet");

            shadowAmuletBaseDurability = builder
                    .comment("Shadow Amulet 在等级 1 时的基础最大耐久值",
                             "默认: 200")
                    .defineInRange("baseDurability", 200, 1, Integer.MAX_VALUE);

            shadowAmuletDurabilityPerLevel = builder
                    .comment("Shadow Amulet 每次升级增加的耐久上限",
                             "实际最大耐久 = baseDurability + (level - 1) * durabilityPerLevel",
                             "默认: 120")
                    .defineInRange("durabilityPerLevel", 120, 0, Integer.MAX_VALUE);

            shadowAmuletUpgradeHeal = builder
                    .comment("Shadow Amulet 升级时恢复的耐久值",
                             "默认: 60")
                    .defineInRange("upgradeHeal", 60, 0, Integer.MAX_VALUE);

            shadowAmuletRepairAmount = builder
                    .comment("Shadow Amulet 在铁砧中修理时每次恢复的耐久值",
                             "默认: 60")
                    .defineInRange("repairAmount", 60, 1, Integer.MAX_VALUE);

            shadowAmuletUpgradeXpCost = builder
                    .comment("Shadow Amulet 升级消耗的经验等级（所有等级统一消耗）",
                             "默认: 5")
                    .defineInRange("upgradeXpCost", 5, 0, Integer.MAX_VALUE);

            shadowAmuletRepairXpCost = builder
                    .comment("Shadow Amulet 在铁砧中修理消耗的经验等级",
                             "默认: 3")
                    .defineInRange("repairXpCost", 3, 0, Integer.MAX_VALUE);

            shadowAmuletUpgradeXpIncrement = builder
                    .comment("Shadow Amulet 每级递增的额外经验消耗",
                             "实际消耗 = upgradeXpCost + (当前等级 - 1) * upgradeXpIncrement",
                             "即 1→2 消耗 upgradeXpCost",
                             "   2→3 消耗 upgradeXpCost + upgradeXpIncrement",
                             "   3→4 消耗 upgradeXpCost + 2 * upgradeXpIncrement",
                             "   4→5 消耗 upgradeXpCost + 3 * upgradeXpIncrement",
                             "设为 0 则所有等级消耗相同",
                             "默认: 3")
                    .defineInRange("upgradeXpIncrement", 3, 0, Integer.MAX_VALUE);

            shadowAmuletUpgradeItem = builder
                    .comment("Shadow Amulet 升级消耗的物品 ID",
                             "格式: modid:item_id，如 etbw2:shadow_crystal",
                             "留空则使用默认: etbw2:shadow_crystal")
                    .define("upgradeItem", "");

            shadowAmuletRepairItem = builder
                    .comment("Shadow Amulet 修理消耗的物品 ID",
                             "格式: modid:item_id，如 etbw2:shadow_essence",
                             "留空则使用默认: etbw2:shadow_essence")
                    .define("repairItem", "");

            builder.pop();
        }
    }
}
