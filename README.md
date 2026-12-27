# {{PROJECT_NAME}}

这是一个由 Kotlin Multiplatform for OHOS 模版生成器生成的项目

## 模块介绍

| 模块名称                  | 介绍                                    | kmp-module-sync 插件                                  |
|---------------------------|-----------------------------------------|-------------------------------------------------------|
| kmp-app/androidApp        | Android 项目                            | 不需要                                                |
| kmp-app/iosApp            | iOS 项目  (Xcode)                       | 不需要                                                |
| kmp-app/desktopApp        | 桌面端项目                              | 不需要                                                |
| kmp-app/webApp            | Web 端项目 (wasmJs/js)                  | 不需要                                                |
| kmp-app/shared            | kmp 多平台模块                          | `io.github.free-appstore.kmp-module-sync.source`      |
| harmony-app/harmonyApp    | 鸿蒙项目 (DevEco Studio)                | 不需要                                                |
| harmony-app/shared-bridge | kmp ohos 桥接层 (仅需 build.gradle.kts) | `io.github.free-appstore.kmp-module-sync.ohos-target` | 
| harmony-app/core-bridge   | kmp core 桥接层 (仅需 build.gradle.kts) | `io.github.free-appstore.kmp-module-sync.ohos-target` |
| server/ktor-app           | Ktor 服务端项目                         | 不需要                                                |
| server/spring-boot-app    | Spring Boot 服务端项目                  | 不需要                                                |
| core                      | kmp (包括 ohos) + 服务端                | `io.github.free-appstore.kmp-module-sync.source`      |

## IDEA 插件介绍

### 工具窗口

1. 将 source 和 ohos-target 关联
2. 右键模块可进行：`同步公共源集至目标`、`发布 Debug/Release 至 harmonyApp` 等功能
3. 设置中可以开启或关闭依赖项按组分类
4. 依赖版本在 source 和 ohos-target 之间对比，右键可快速定位至 source 或 ohos-target 的依赖版本
5. 选中层级可快速展开或折叠

此工具窗口插件可快速在 KMP 官方项目 和 ohos CPF-KMP-CMP 项目中进行同步公共源集，发布至 harmonyApp 等操作

### 模版生成器

1. 支持创建包含 ohos 目标的 KMP 项目，简化用户配置一个支持 KMP 全平台的项目（包括 ohos）
2. 弥补 CPF-KMP-CMP 开源社区未发布 desktop, web 等目标的库, Kotlin 社区未发布 ohos 目标的遗憾，无法在同一个项目中复用
   Kotlin 和 Compose 代码，并且同时支持全部 KMP 平台（包括 ohos）的遗憾
3. 支持选择 模板来源、依赖来源、AGP 版本、最小 SDK、编译 SDK、创建 Git 仓库、包含测试 等个性化选项

### IDEA 设置 -> 工具 -> KMP Module Sync

1. 工具窗口的设置
2. 模版生成器的设置

## 支持作者

前往仓库
[Github](https://github.com/free-appstore/kmp-module-sync)
[GitCode](https://gitcode.com/free-appstore/kmp-module-sync)
点个 Star 呗