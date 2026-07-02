# ETBW2 Curios Accessories Mod

[![License: LGPL-2.1](https://img.shields.io/badge/License-LGPL--2.1-blue.svg)](https://www.gnu.org/licenses/old-licenses/lgpl-2.1.html)

## 简介
ETBW2 整合包专属 Curios API 饰品模组，提供暗影护身符和梦魇护身符两个饰品。

## 依赖
- **Minecraft Forge 1.20.1** (47.3+)
- **Curios API** (5.14+) — 硬依赖
- **Born in Chaos (生于混沌)** (1.7+) — 可选，梦魇护身符需要
- **Shadowlands (暗影之地)** (4.0+) — 可选，决定暗影护身符生效维度

## 功能

### 暗影护身符 (Shadow Amulet)
- 5级成长体系，用暗影精华在铁砧上升级
- 在暗影之地/末地维度提供抗性、力量、再生、速度等增益
- 免疫 `etbw2:shadow_damnation` 伤害
- 耐久系统：在生效维度每5秒消耗1点耐久
- 铁砧修复：暗影精华 + 3级经验修复60耐久

### 梦魇护身符 (Nightmare Amulet)
- 佩戴后免疫生于混沌模组"梦魇循踪兽"攻击带来的负面效果
- 免疫效果：失明、凋零、恐惧凝视、魔力耗尽
- 不影响其他来源的同类效果

### 饰品槽位
- 新增 `bright_ornaments` (寻光者的护身符) Curios 槽位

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
