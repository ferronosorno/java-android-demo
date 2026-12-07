# Android 原生基础交互与生命周期调试实践

基于 **Android Studio + Gradle** 开发的 Android 原生基础实践项目，围绕页面交互、数据持久化、Activity 生命周期观察、运行时动态权限及 Java/Kotlin 混编构建展开，用于验证 Android 原生核心机制与真机/模拟器调试交付流程。

## 功能概览

- **XML 页面布局与双页面跳转**：通过 `LinearLayout` 实现基础表单与状态展示界面，使用 `Intent` 完成 `MainActivity` 到 `SecondActivity` 的页面跳转与字符串传参。
- **本地数据持久化**：使用 `SharedPreferences` 保存用户输入文本，应用退出或进程重启后自动回填最近一次保存的内容。
- **Activity 完整生命周期日志**：在 `MainActivity` 中完整覆写 `onCreate`、`onStart`、`onResume`、`onPause`、`onStop`、`onRestart`、`onDestroy`，通过统一标签 `LifeCycleDemo` 在 Logcat 中验证前后台切换与页面跳转的状态流转。
- **相机运行时动态权限申请**：实现 `CAMERA` 权限状态检查、系统弹窗申请与 `onRequestPermissionsResult` 回调处理，并在 `AndroidManifest.xml` 中补充 `<uses-feature android:name="android.hardware.camera" android:required="false" />` 声明，兼容无相机设备并消除构建告警。
- **Java / Kotlin 混编实践**：主页面采用 Java 编写（`MainActivity.java`），次级页面采用 Kotlin 编写（`SecondActivity.kt`），跑通同一工程下的双语言混编与 Gradle 打包流程。

## 技术栈与环境

- **开发语言**：Java（为主）、Kotlin（次级页面混编）
- **构建工具**：Android Studio、Gradle（Kotlin DSL `build.gradle.kts`）
- **核心组件**：`AppCompatActivity`、`Intent`、`SharedPreferences`、`ActivityCompat` / `ContextCompat`、`Logcat`
- **SDK 配置**：`minSdk = 24`、`compileSdk = 37`、`targetSdk = 37`

## 项目结构

```text
app/src/main/
├── AndroidManifest.xml                            # 应用清单与权限/硬件特性声明
├── java/com/example/myapplication/
│   ├── MainActivity.java                          # 主页面：本地存储、跳转传参、权限申请、生命周期日志
│   └── SecondActivity.kt                          # 次级页面（Kotlin）：接收参数展示与返回
└── res/layout/
    ├── activity_main.xml                          # 主页面 XML 布局
    └── activity_second.xml                        # 次级页面 XML 布局
```

## 构建与运行

1. 使用 **Android Studio** 打开项目目录，等待 Gradle 同步完成。
2. 连接 Android 真机（开启 USB 调试）或启动模拟器，点击 **Run** 安装运行。
3. 在 **Logcat** 中过滤标签 `LifeCycleDemo` 观察前后台切换与权限申请日志。
4. 如需命令行构建 Debug APK：
   ```bash
   ./gradlew assembleDebug
   ```
   生成的 APK 位于 `app/build/outputs/apk/debug/`。
