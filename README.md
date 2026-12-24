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
| **2.9.3** | `1.0.56` | ✅ **Recommended** | [Latest](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.56) |
| **2.9.2** | `1.0.41` | ❌ EOL | [1.0.41](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.41) |
| **2.9.1** | `1.0.3` | ❌ EOL | [1.0.3](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.3) |
| **2.9.0** | `1.0.2` | ❌ EOL | [1.0.2](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.2) |
| **<2.9.0** | None | ❌ EOL | None |


### Features

- Up to 24 resource crops with configurable growth points
- The original seven crops still require 64 matching blocks in the Crop Breeder.
- Optional GT Not Leisure recipes for the Shallow Chemical Coupling machine
- Todo: Large Generating Seed Machine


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
}
```

Higher values grow slower. Restart the game to apply.

### Building (JDK 25)

```bash
./gradlew build
```

Replace the previous version in `mods/` with `build/libs/cropsnhext-1.0.56.jar`.

### License

Apache License 2.0

---

一个 GTNH 附属模组，为 CropsNH 添加资源作物。

### 功能

- 联动模组齐全时共有 24 种资源作物，均可单独配置生长点数
- 原有七种作物在培育机中仍每次消耗 64 个对应方块
- 安装 GT Not Leisure 后可使用浅层化学耦合配方
- Todo：大型种子生成机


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
}
```

数值越大生长越慢。改完重启游戏生效。

### 构建（JDK 25）

```bash
./gradlew build
```

用 `build/libs/cropsnhext-1.0.56.jar` 替换 `mods/` 文件夹中的旧版本。

### 许可

Apache License 2.0

