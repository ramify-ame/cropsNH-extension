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
| **2.9.3** | `1.0.7` | ✅ **Recommended** | [Latest](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.7) |
| **2.9.2** | `1.0.41` | ❌ EOL | [1.0.41](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.41) |
| **2.9.1** | `1.0.3` | ❌ EOL | [1.0.3](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.3) |
| **2.9.0** | `1.0.2` | ❌ EOL | [1.0.2](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.2) |
| **<2.9.0** | None | ❌ EOL | None |


### Features

- With all integrations enabled, the addon provides 34 resource crops and one test crop. The resource crops include 7 bulk-bred crops, 20 field crops and 7 industrial crops.
- Each resource crop has its own growth setting. Industrial crops require a crop breeder for crossing and an industrial farm for harvesting.
- GT Not Leisure enables the existing Shallow Chemical Coupling recipes.

### Breeding and processing

The breeder uses one analyzed seed from each parent, enriched fertilizer and the specified sub-soil block. Royal Jelly uses one royal jelly sample in place of the gold block in the breeder. The farm still requires a gold block. Pyrotheum and Cryotheum each require one matching dust as well as their respective obsidian or packed ice block in the breeder.

The following flowers use directed crosses. To duplicate a seed, supply one matching Forestry product or one full dust. Both chemical reactors process these batches without a circuit. Only the Royal Jelly batch uses water.

| Flowers per batch | Product per batch | Voltage | Ticks |
|:---|:---|:---:|---:|
| 4 Honey, Pollen or Propolis | 2 honey drops, normal pollen or normal propolis, respectively | LV | 200 |
| 4 Beeswax | 4 beeswax | LV | 200 |
| 4 Royal Jelly + 250 L water | 1 royal jelly | LV | 200 |
| 4 Magnesium | 8 magnesium dust | MV | 200 |
| 2 Dark Steel | 1 dark steel dust | HV | 128 |
| 2 Enderium | 1 enderium dust | EV | 128 |
| 4 Pyrotheum or Cryotheum | 1 matching dust | HV | 200 |

Knowledge can be crossed in the field. Its machine cross needs four item slots for the two seeds, bookshelf and knowledge fragment, so use at least an HV breeder even though the recipe is rated MV.


### Requirements

- GTNH 2.9.3 (Minecraft 1.7.10, Forge)
- CropsNH 2.0.143
- GregTech 5.09.54.279
- GTNHLib 0.11.60

The five bee flowers require Forestry with Apiculture. Enriched Fertilizer only needs Forestry core. Dark Steel and Enderium require Ender IO for their parent crops. Magnesium is independent of Ender IO. Terrasteel requires both Botania and Twilight Forest, while Gaia Spirit requires Botania.

### Configuration

The first launch creates `config/cropsnhext.cfg`. Existing values are retained on upgrade.

The `debug` category sets **growth points** for each resource crop. Entries for optional crops remain in the file even when their integrations are disabled.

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
    I:prismatic=1200
    I:knowledge=2000
    I:mysticEssence=1600
    I:manyullyn=2000
    I:enrichedFertilizer=2000
    I:fluix=2000
    I:certusQuartz=2000
    I:redAlloy=1600
    I:redstoneAlloy=2000
    I:energeticAlloy=2400
    I:vibrantAlloy=3200
    I:honey=1200
    I:beeswax=1600
    I:pollen=1600
    I:propolis=1800
    I:royalJelly=3200
    I:magnesium=2000
    I:darkSteel=3200
    I:enderium=8000
    I:pyrotheum=4800
    I:cryotheum=4800
}
```

Higher values grow slower. Restart the game to apply.

### Building (JDK 25)

Use JDK 25 with the project wrapper. The build targets Java 8.

```powershell
.\gradlew.bat clean spotlessApply build --no-daemon
```

```bash
./gradlew clean spotlessApply build --no-daemon
```

For a local installation, replace the previous addon in `mods/` with `build/libs/cropsnhext-1.0.7.jar`.

### License

Apache License 2.0

Some crop concepts and silhouettes were inspired by [CropsNH-ExtraCrops](https://github.com/WAP2080560553/CropsNH-ExtraCrops) by WAP2080560553. The corresponding sprites were drawn independently. The reference project retains its own [license](https://github.com/WAP2080560553/CropsNH-ExtraCrops/blob/HEAD/LICENSE) and is not required to play.

---

一个 GTNH 附属模组，为 CropsNH 添加资源作物。

### 功能

- 联动齐全时有 34 种资源作物和 1 种测试作物。资源作物分为 7 种批量育种、20 种田间栽培和 7 种工业栽培。
- 每种资源作物均可单独配置生长点。工业作物需用培育机杂交，在工业农场收获。
- 安装 GT Not Leisure 后可使用原有的浅层化学耦合配方。

### 育种与加工

培育机默认消耗两种已分析的亲本种子各 1 份、富集肥料和 1 个对应底土。蜂王浆花在培育机里用 1 份蜂王浆替代金块，种植时仍需金块。炽焱花和凛冰花分别消耗黑曜石和浮冰，培育机还需消耗对应的完整粉 1 份。

下表中的花均通过定向杂交获得。复制种子时，蜂花使用对应的林业产品 1 份，其余使用对应的完整粉 1 份。单方块和大型化学反应釜的批次相同，均无需电路，只有蜂王浆花加工用水。

| 每批投入 | 每批产物 | 电压 | 耗时（tick） |
|:---|:---|:---:|---:|
| 蜂蜜花、花粉花或蜂胶花 4 朵 | 分别产出蜂蜜滴、普通花粉或普通蜂胶 2 份 | LV | 200 |
| 蜂蜡花 4 朵 | 蜂蜡 4 份 | LV | 200 |
| 蜂王浆花 4 朵和水 250 L | 蜂王浆 1 份 | LV | 200 |
| 镁花 4 朵 | 镁粉 8 份 | MV | 200 |
| 玄钢花 2 朵 | 玄钢粉 1 份 | HV | 128 |
| 末影合金花 2 朵 | 末影合金粉 1 份 | EV | 128 |
| 炽焱花或凛冰花 4 朵 | 对应粉末 1 份 | HV | 200 |

知识花可在田间杂交。机器配方标称 MV，但两种亲本种子、书架和知识碎片共需 4 个物品输入槽，实际需要至少 HV 级培育机。


### 前置要求

- GTNH 2.9.3 (Minecraft 1.7.10, Forge)
- CropsNH 2.0.143
- GregTech 5.09.54.279
- GTNHLib 0.11.60

五种蜂花需要 Forestry 及其养蜂模块，富集肥料花只需 Forestry 核心。玄钢花和末影合金花的亲本依赖 Ender IO，镁花可以独立启用。泰拉钢花需要植物魔法和暮色森林，盖亚魂花只需植物魔法。

### 配置

首次启动会生成 `config/cropsnhext.cfg`，升级时保留已有的配置值。

`debug` 分类可单独调整各资源作物的**生长点数**。即使未加载可选联动，对应的配置项也会保留。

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
    I:prismatic=1200
    I:knowledge=2000
    I:mysticEssence=1600
    I:manyullyn=2000
    I:enrichedFertilizer=2000
    I:fluix=2000
    I:certusQuartz=2000
    I:redAlloy=1600
    I:redstoneAlloy=2000
    I:energeticAlloy=2400
    I:vibrantAlloy=3200
    I:honey=1200
    I:beeswax=1600
    I:pollen=1600
    I:propolis=1800
    I:royalJelly=3200
    I:magnesium=2000
    I:darkSteel=3200
    I:enderium=8000
    I:pyrotheum=4800
    I:cryotheum=4800
}
```

数值越大生长越慢。改完重启游戏生效。

### 构建（JDK 25）

使用 JDK 25 运行项目自带的 Gradle Wrapper，编译目标为 Java 8。

```powershell
.\gradlew.bat clean spotlessApply build --no-daemon
```

```bash
./gradlew clean spotlessApply build --no-daemon
```

本地安装时，用 `build/libs/cropsnhext-1.0.7.jar` 替换 `mods/` 文件夹中的旧版本。

### 许可

Apache License 2.0

部分作物的题材与轮廓参考了 WAP2080560553 的 [CropsNH-ExtraCrops](https://github.com/WAP2080560553/CropsNH-ExtraCrops)，对应贴图独立绘制。参考项目沿用其[原许可](https://github.com/WAP2080560553/CropsNH-ExtraCrops/blob/HEAD/LICENSE)，游玩本扩展无需安装它。

