<h1 align="center">CropsNH Extension</h1>
<p align="center"><strong><em>GTNH社区mod</em></strong></p>

> [!NOTE]
> 这是一个非官方mod，讨论此mod时请注意场合。
> **GTNH新手群严禁私货内容讨论。**
> 
fork from https://github.com/ny3a/cropsNH-extension

A GTNH addon that adds endgame mineral crops to CropsNH.

## 📥 Downloads & Compatibility

| GTNH Version | Mod Version | Status | Download |
|:------------:|:-----------:|:------:|:---------|
| **2.9.3** | `1.0.52` | ✅ **Recommended** | [Latest](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.52) |
| **2.9.2** | `1.0.41` | ❌ EOL | [1.0.41](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.41) |
| **2.9.1** | `1.0.3` | ❌ EOL | [1.0.3](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.3) |
| **2.9.0** | `1.0.2` | ❌ EOL | [1.0.2](https://github.com/ramify-ame/cropsNH-extension/releases/tag/1.0.2) |
| **<2.9.0** | None | ❌ EOL | None |


### Features

- 7 brand-new endgame crops
- Configurable growth points for the seven mineral crops
- Machine breeding consumes 64 matching blocks per cross
- Optional GT Not Leisure recipes for the Shallow Chemical Coupling machine
- Todo: Large Generating Seed Machine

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
}
```

Higher values grow slower. Restart the game to apply.

### Building (JDK 25)

```bash
./gradlew build
```

Replace the previous version in `mods/` with `build/libs/cropsnhext-1.0.52.jar`.
When upgrading from 1.0.51, keep your existing `cropsnhext.cfg` and circuit settings.

### License

Apache License 2.0

---

一个 GTNH 附属模组，为 CropsNH 添加终局矿物作物。

### 功能

- 7 个全新终局作物
- 7 种矿物作物可单独配置生长点数
- 机器杂交每次消耗 64 个对应方块
- 安装 GT Not Leisure 后可使用浅层化学耦合配方
- Todo：大型种子生成机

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
}
```

数值越大生长越慢。改完重启游戏生效。

### 构建（JDK 25）

```bash
./gradlew build
```

用 `build/libs/cropsnhext-1.0.52.jar` 替换 `mods/` 文件夹中的旧版本。
从 1.0.51 升级时，可继续使用原有的 `cropsnhext.cfg` 和配方电路设置。

### 许可

Apache License 2.0

