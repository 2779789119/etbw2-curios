
# ETBW2 Curios Accessories Mod

[![License: LGPL-2.1](https://img.shields.io/badge/License-LGPL--2.1-blue.svg)](https://www.gnu.org/licenses/old-licenses/lgpl-2.1.html)
[![Minecraft Version](https://img.shields.io/badge/MC-1.20.1-blue.svg)](https://www.minecraft.net/)
[![Forge Version](https://img.shields.io/badge/Forge-47.3%2B-red.svg)](https://files.minecraftforge.net/)

## 简介

ETBW2 整合包专属 Curios API 饰品模组，提供暗影护身符和梦魇护身符两个饰品。本模组为 Minecraft Forge 1.20.1 模组，需配合 Curios API 使用。

## 依赖

- **Minecraft Forge 1.20.1** (47.3+)
- **Curios API** (5.14+) — 硬依赖
- **Born in Chaos (生于混沌)** (1.7+) — 可选，梦魇护身符需要
- **Shadowlands (暗影之地)** (4.0+) — 可选，决定暗影护身符生效维度

## 功能

### 暗影护身符 (Shadow Amulet)

5级成长体系，用暗影精华在铁砧上升级：

| 等级 | 效果 |
|------|------|
| 1级 | 抗性 I、力量 I |
| 2级 | 抗性 I、力量 I、再生 I |
| 3级 | 抗性 II、力量 I、再生 I |
| 4级 | 抗性 II、力量 II、再生 I、速度 I |
| 5级 | 抗性 II、力量 II、再生 II、速度 I |

- 在暗影之地/末地维度提供增益效果
- 免疫 `etbw2:shadow_damnation` 伤害
- 耐久系统：在生效维度每5秒消耗1点耐久
- 铁砧升级：暗影精华 + 3级经验 = 升1级 + 回满耐久
- 铁砧修复：暗影精华 + 3级经验 = 修复60耐久

### 梦魇护身符 (Nightmare Amulet)

- 佩戴后免疫生于混沌模组"梦魇循踪兽"攻击带来的负面效果
- 免疫效果：失明、凋零、恐惧凝视、魔力耗尽
- 不影响其他来源的同类效果

### 饰品槽位

- 新增 `shadow_curios` (暗影饰品/寻光者的护身符) Curios 槽位
- 暗影护身符和梦魇护身符均装备于此槽位

## 配置

模组提供以下配置选项 (在 `config/etbw2-curios-common.toml` 中)：

```toml
# 暗影护身符基础耐久
shadowAmuletBaseDurability = 600

# 每级增加耐久
shadowAmuletDurabilityPerLevel = 300

# 升级时恢复耐久
shadowAmuletUpgradeHeal = 100

# 修复耐久数量
shadowAmuletRepairAmount = 60

# 升级所需经验等级
shadowAmuletUpgradeXpCost = 3

# 修复所需经验等级
shadowAmuletRepairXpCost = 3

# 每级升级额外增加经验
shadowAmuletUpgradeXpIncrement = 1

# 升级材料 (默认: etbw2:shadow_essence)
shadowAmuletUpgradeItem = "etbw2:shadow_essence"

# 修复材料 (默认: etbw2:shadow_essence)
shadowAmuletRepairItem = "etbw2:shadow_essence"
```

## 构建

### 前置要求
- **JDK 17**（必须，Forge 1.20.1 不支持更高版本）
- **Gradle**（推荐 8.5+，会自动下载 wrapper）

### 使用 Gradle Wrapper 构建
```bash
# 1. 首次需生成 Gradle Wrapper（需先安装 Gradle 或使用 sdkman）
gradle wrapper --gradle-version 8.5

# 2. 构建
./gradlew build        # Linux/Mac
gradlew.bat build      # Windows

# 3. 输出 jar 位于 build/libs/etbw2-curios-1.20.1-1.0.0.jar
```

### 使用 IntelliJ IDEA
1. 导入项目：File → Open → 选择 `build.gradle`
2. 等 Gradle 同步完成后运行 `build` 任务

## 安装

将 `build/libs/etbw2-curios-1.20.1-1.0.0.jar` 放入整合包的 `mods/` 文件夹即可。

## 合成配方

合成配方由整合包的 KubeJS 脚本定义，本模组不内置合成表。

## 技术信息

- **模组 ID**: `etbw2-curios`
- **包名**: `com.etbw2.curios`
- **许可证**: LGPL-2.1