# HorizonFixClient

GTNH 1.7.10 的纯客户端渲染修复模组，与纯服务端主模组 [HorizonFix](https://github.com/Huaxidesu/HorizonFix) 分开维护与发布。

## 功能

- **RandomThings 能量分配器渲染防护**：`BlockEnergyDistributor.getIcon` 在区块网格重建时直接读取 `te.facing`，当 `IBlockAccess.getTileEntity` 返回 `null` 或朝向未初始化时会抛出空指针并终止客户端区块构建线程，表现为跨服或切维度瞬间客户端崩溃。
- 本模组通过 `MixinRandomThingsEnergyDistributor` 在方法入口判空，异常状态返回 `sides` 侧面图标；正常状态保持原版正面/侧面选择逻辑。
- 仅修改客户端渲染行为，不修改 RandomThings 的 JAR、方块实体或存档数据。

## 安装

- 将 `HorizonFixClient-1.0.0.jar` 放入客户端 `.minecraft/mods/`。
- 服务端不需要安装；服务端继续使用纯服务端主模组 `HorizonFix 1.13.0` 或后续服务端版本。
- 客户端日志应出现 `[HorizonFixClient] 已启用 RandomThings 能量分配器渲染防护`。

## 与 HorizonFix 主模组的关系

- 主模组只保留服务端修复，不再包含任何客户端 Mixin 或物理端判断。
- 客户端防护独立为本模组，独立 modid `horizonfixclient`，不会与主模组 `horizonfix` 冲突。
- 原 `HorizonFix 1.14.0` 因将客户端防护并入主模组并触发专用服务端 `gtnhlib` 初始化问题已撤回；1.14.0 不再提供。

## 构建

```bash
gradlew.bat build
```

环境：JDK 8 + GTNH 版 ForgeGradle 1.2.13 + Gradle 6.9.1。产物位于 `build/libs/HorizonFixClient-1.0.0.jar`。
