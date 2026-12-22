# LayoutLab（实验2：Android 界面布局）

Android 开发基础实验 2 的成果工程：用四种布局各实现一个界面，全部界面从同一个菜单进入，方便逐个对照课件的效果图。

## 四个界面与实现要点

| 界面 | 布局 | 实现要点 |
| --- | --- | --- |
| 线性布局（4×4 网格） | `LinearLayout` | 外层水平 `LinearLayout` 放 4 个竖直 `LinearLayout`，每列 `layout_weight=1`；列内 4 个 `TextView` 高度 `0dp`、`layout_weight=1` 等分，得到 One,One…Four,Four 共 16 格 |
| 表格布局（菜单表） | `TableLayout` | 表头 `Hello TableLayout` 用 `layout_span="2"` 跨两列，`stretchColumns="1"` 让快捷键列自动拉伸；Import / Export 行用 `drawableStart` 加小箭头图标 |
| 约束布局一（计算器） | `ConstraintLayout` | 标题与结果条上下约束铺满；16 个按键每行一条水平链（`chainStyle=spread`），行与行用 `layout_constraintTop_toBottomOf` 纵向串联；按键可实际运算（先乘除后加减） |
| 约束布局二（太空订票） | `ConstraintLayout` | 顶部三个标签用 `LinearLayout` 等分；DCA / MARS 两个色块与中间换向图标水平对齐；One Way 胶囊与开关联动（切换显示 Round Trip）；星球图在标签与 DEPART 之间居中；DEPART 固定底部 |

约束布局二用到的星球、火箭、空间站、漫游车与换向图标均取自课程群文件素材（`galaxy.png`、`ic_rocket.png`、`ic_tab_station.png`、`ic_tab_flight.png`、`ic_tab_rover.png`、`ic_swap.png`）；`single_arrow.png` 在该屏未使用，存为 `ic_next_arrow.png` 备用。

## 实现效果

以下截图由 `app/src/test/java/com/blkwtr000/layoutlab/ScreenshotTest.java` 用 Robolectric 在 JVM 上真实渲染生成，不依赖模拟器；执行 `gradlew :app:testDebugUnitTest` 可重新生成到 `app/build/screenshots/`。

| 菜单 | 线性布局（4×4 网格） |
| --- | --- |
| ![菜单](docs/screenshots/1-menu.png) | ![线性布局](docs/screenshots/2-linear-layout.png) |

| 表格布局（菜单表） | 约束布局一（计算器） |
| --- | --- |
| ![表格布局](docs/screenshots/3-table-layout.png) | ![约束布局一](docs/screenshots/4-constraint-calculator.png) |

| 约束布局二（太空订票） |
| --- |
| ![约束布局二](docs/screenshots/5-constraint-space.png) |

## 工程信息

| 项目 | 值 |
| --- | --- |
| 工程名 | LayoutLab |
| 包名 / applicationId | com.blkwtr000.layoutlab |
| 开发语言 | Java |
| Gradle / AGP | 8.9（wrapper 固定）/ 8.7.2 |
| compileSdk / targetSdk / minSdk | 35 / 35 / 24 |
| 依赖 | appcompat 1.7.0、material 1.12.0、constraintlayout 2.1.4 |

## 目录结构

```
LayoutLab/
├── build.gradle               项目级构建脚本
├── settings.gradle            模块与仓库配置
├── gradle.properties
├── gradlew / gradlew.bat      Gradle wrapper
├── gradle/wrapper/
├── .gitignore
└── app/
    ├── build.gradle
    └── src/main/
        ├── AndroidManifest.xml          四个 Activity 均在此登记
        ├── java/com/blkwtr000/layoutlab/
        │   ├── MainActivity.java        菜单入口
        │   ├── LinearLayoutActivity.java
        │   ├── TableLayoutActivity.java
        │   ├── Constraint1Activity.java 计算器按键逻辑
        │   ├── Constraint2Activity.java 开关与 DEPART 交互
        │   └── Calc.java                纯 Java 表达式求值（可单独测试）
        └── res/
            ├── layout/                  五个界面布局
            ├── values/                  strings / colors / themes / styles
            └── drawable/                边框、胶囊背景、图标、planet.png
```

## 运行

1. Android Studio → File → Open，选择含 `settings.gradle` 的工程根目录。
2. 等待 Gradle Sync 完成，创建模拟器或连接真机，点击 Run 'app'。
3. 应用启动后是菜单页，依次点开四个练习即可。

命令行构建：

```bash
# Windows
gradlew.bat assembleDebug
# macOS / Linux
./gradlew assembleDebug
```

产物：`app/build/outputs/apk/debug/app-debug.apk`，安装命令 `adb install -r app/build/outputs/apk/debug/app-debug.apk`。

## 同步到 GitHub

仓库已初始化并完成首次提交，`build/`、`.gradle/`、`local.properties`、`.idea/` 由 `.gitignore` 排除。

```bash
# 1. GitHub 新建仓库（不要勾 Add a README，避免与非空本地仓库冲突）
# 2. 关联并推送
git remote add origin https://github.com/你的用户名/LayoutLab.git
git branch -M main
git push -u origin main
```

GitHub 已停用账号密码认证，HTTPS 推送时密码处填 Personal Access Token（勾 `repo` 权限）；也可用 SSH 密钥方式。