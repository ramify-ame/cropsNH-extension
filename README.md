<h1 align="center">CropsNH Extension</h1>
<p align="center"><strong><em>GTNH社区mod</em></strong></p>

> [!NOTE]
> 这是一个非官方mod，讨论此mod时请注意场合。
> **GTNH新手群严禁私货内容讨论。**
> 
fork from https://github.com/ny3a/cropsNH-extension

A GTNH addon that adds resource crops to CropsNH.

## 📥 Downloads & Compatibility

| GTNH Version | Mod Version | Status | Download |
|:------------:|:-----------:|:------:|:---------|
| **2.9.3** | `1.0.53` | ✅ **Recommended** | [Latest](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.53) |
| **2.9.3** | `1.0.52` | Released | [1.0.52](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.52) |
| **2.9.2** | `1.0.41` | ❌ EOL | [1.0.41](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.41) |
| **2.9.1** | `1.0.3` | ❌ EOL | [1.0.3](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.3) |
| **2.9.0** | `1.0.2` | ❌ EOL | [1.0.2](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.2) |
| **<2.9.0** | None | ❌ EOL | None |


### Features

- 13 resource crops with configurable growth points
- The original seven crops still require 64 matching blocks in the Crop Breeder.
- Optional GT Not Leisure recipes for the Shallow Chemical Coupling machine
- Todo: Large Generating Seed Machine

### Crops added in 1.0.53

Chrome, Arsenic and Gallium can be crossbred and harvested on crop sticks. Terrasteel, Gaia Spirit and Aramid require the Crop Breeder, Seed Generator or Crop Synthesizer for seeds and the Industrial Farm for harvest. Terrasteel and Gaia Spirit require Botania.

The Crop Breeder consumes one matching block or frame per seed. Supply sub-soil separately when planting. Each batch uses four flowers. Chrome, Arsenic and Gallium take 10 seconds at MV in either the single-block Chemical Reactor or the Large Chemical Reactor. The other three flowers require the Large Chemical Reactor.

| Flower | Crop tier | Preferred biomes | Parents | Sub-soil | Output per batch |
| --- | ---: | --- | --- | --- | --- |
| Chrome | 9 | Hot, Mountain | Red Straw × Rubyne | Chrome Block | 8 Chrome Dust |
| Arsenic | 8 | Hot, Mountain | Galvania × Argentia | Arsenic Block | 8 Arsenic Dust |
| Gallium | 8 | Hot, Mountain | Galvania × Thiosulfine | Gallium Block | 8 Gallium Dust |
| Terrasteel | 13 | Magical, Forest | Steeleafranks × Magical Nightshade | Terrasteel Block | 9 Terrasteel Nuggets |
| Gaia Spirit | 14 | Magical, End | Star Wart × Magical Nightshade | Gaia Spirit Frame Box | 2 Gaia Spirits |
| Aramid | 15 | Dry, End | Oil Berry × Infinity Catalyst | Kevlar Frame Box | 1 Kevlar Ingot (circuit 2) or 9 Nuggets (circuit 1) |

Chrome, Arsenic and Gallium require only the flowers. Terrasteel and Aramid each use 2,000 L of Phthalic Acid per batch. Gaia Spirit processing uses 288 L of molten Terrasteel and a reusable Gaia Spirit Frame Box.

### Test crop

Get Test Seeds (`cropsnh:testSeed`) from the creative inventory. Plant them on crop sticks on farmland to see the four growth stages and harvest a Test Flower (`cropsnhext:flowerTest`). The test crop has no breeding or processing recipes.

### Requirements

- GTNH 2.9.3 (Minecraft 1.7.10, Forge)
- CropsNH 2.0.143
- GregTech 5.09.54.279
- GTNHLib 0.11.60

### Configuration

Config file: `config/cropsnhext.cfg` (auto-generated on first launch).

The `debug` category lets you override the **growth points** (tick duration) of each crop without touching code:

```ini
debug {
    # Growth points (tick duration) for each custom crop.
    I:neutronium=20000
    I:cosmicNeutronium=200000
    I:infinity=200000
    I:infinityCatalyst=20000
    I:draconium=20000
    I:awakenedDraconium=20000
    I:bedrockium=20000
    I:chrome=2000
    I:arsenic=2000
    I:gallium=2000
    I:terrasteel=20000
    I:gaiaSpirit=20000
    I:kevlar=20000
}
```

Higher values grow slower. Restart the game to apply.

### Building (JDK 25)

```bash
./gradlew build
```

Replace the previous version in `mods/` with `build/libs/cropsnhext-1.0.53.jar`.
When upgrading from 1.0.52, keep your existing `cropsnhext.cfg` and circuit settings.

### License

Apache License 2.0

---

一个 GTNH 附属模组，为 CropsNH 添加资源作物。

### 功能

- 13 种资源作物均可单独配置生长点数
- 原有七种作物在培育机中仍每次消耗 64 个对应方块
- 安装 GT Not Leisure 后可使用浅层化学耦合配方
- Todo：大型种子生成机

### 1.0.53 新增作物

铬花、砷花、镓花可以在作物架上杂交和收获。泰拉钢花、盖亚魂花、芳纶花只能通过作物培育机、种子生成机或种子合成机获取种子，只能在工业农场收获。泰拉钢花和盖亚魂花需要植物魔法。

六种作物在培育机中每份种子消耗 1 个对应方块或框架，种植时另放底土。加工时每批使用 4 朵花。铬花、砷花、镓花可在单方块化学反应釜或大型化学反应釜中以 MV 电压加工，耗时 10 秒。其余三种花仍需大型化学反应釜。

| 花种 | 作物等级 | 环境喜好 | 亲本 | 底土 | 每批产物 |
| --- | ---: | --- | --- | --- | --- |
| 铬花 | 9 | 炎热、山地 | 红石草 × 红宝石草 | 铬块 | 铬粉 ×8 |
| 砷花 | 8 | 炎热、山地 | 锌叶草 × 银叶草 | 砷块 | 砷粉 ×8 |
| 镓花 | 8 | 炎热、山地 | 锌叶草 × 硫质草 | 镓块 | 镓粉 ×8 |
| 泰拉钢花 | 13 | 魔法、森林 | 钢叶草 × 魔力夜颠茄 | 泰拉钢块 | 泰拉钢粒 ×9 |
| 盖亚魂花 | 14 | 魔法、末地 | 星疣 × 魔力夜颠茄 | 盖亚之魂框架 | 盖亚之魂 ×2 |
| 芳纶花 | 15 | 干燥、末地 | 石油浆果丛 × 无尽催化剂花 | 凯芙拉框架 | 2 号电路出凯芙拉锭 ×1，1 号电路出凯芙拉粒 ×9 |

铬花、砷花、镓花制粉只需投入花朵，无需流体。泰拉钢花和芳纶花每批消耗 2,000 L 邻苯二甲酸。盖亚魂花加工需要 288 L 熔融泰拉钢和 1 个可重复使用的盖亚之魂框架。

### 测试作物

从创造模式物品栏取出测试用种子（`cropsnh:testSeed`），种在普通耕地上的作物架上，即可观察四个生长阶段并收获测试用花（`cropsnhext:flowerTest`）。测试作物没有杂交配方，测试用花没有加工用途。


### 前置要求

- GTNH 2.9.3 (Minecraft 1.7.10, Forge)
- CropsNH 2.0.143
- GregTech 5.09.54.279
- GTNHLib 0.11.60

### 配置

配置文件：`config/cropsnhext.cfg`（首次启动自动生成）。

`debug` 分类可单独调整每个作物的**生长点数**（tick），无需改代码：

```ini
debug {
    # Growth points (tick duration) for each custom crop.
    I:neutronium=20000
    I:cosmicNeutronium=200000
    I:infinity=200000
    I:infinityCatalyst=20000
    I:draconium=20000
    I:awakenedDraconium=20000
    I:bedrockium=20000
    I:chrome=2000
    I:arsenic=2000
    I:gallium=2000
    I:terrasteel=20000
    I:gaiaSpirit=20000
    I:kevlar=20000
}
```

数值越大生长越慢。改完重启游戏生效。

### 构建（JDK 25）

```bash
./gradlew build
```

用 `build/libs/cropsnhext-1.0.53.jar` 替换 `mods/` 文件夹中的旧版本。
从 1.0.52 升级时，可继续使用原有的 `cropsnhext.cfg` 和配方电路设置。

### 许可

Apache License 2.0

