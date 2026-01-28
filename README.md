# EPUB Reader Demo

## 项目预览

| ![][1] | ![][2] | ![][3] |
| ------ | ------ | ------ |
| ![][4] | ![][5] |        |


## 一 项目介绍

EPUB Reader Demo是一个基于Android平台的EPUB电子书阅读器应用，使用现代Android开发技术栈实现，提供了简洁直观的用户界面和丰富的阅读功能。

## 二  功能特性

### 2.1 核心功能
- **EPUB文件解析与加载**：支持解析和加载EPUB格式的电子书
- **章节浏览**：显示电子书的目录结构，支持点击章节快速跳转
- **阅读设置**：
  - 字体大小调整（A- / A+）
  - 文字颜色选择
  - 背景颜色选择
  - 夜间模式切换
- **章节导航**：支持左右滑动切换章节
- **响应式布局**：适配不同屏幕尺寸的设备

### 2.2 用户界面
- **主界面**：简洁的启动页面，显示应用名称和"Start Reading"按钮
- **阅读器界面**：
  - 顶部工具栏：显示应用名称、设置和目录按钮
  - 主内容区域：显示EPUB内容
  - 目录抽屉：从左侧滑出，显示章节列表
  - 设置抽屉：从右侧滑出，显示阅读设置选项

## 三 技术栈

### 3.1 开发语言
- **Kotlin**：现代、安全、简洁的JVM语言

### 3.2 UI框架
- **Jetpack Compose**：Android官方推荐的现代UI工具包，使用声明式API构建UI

### 3.3 核心库
- **WebView**：用于加载和显示EPUB内容
- **Jsoup**：用于解析HTML内容，提取EPUB目录结构
- **AndroidX**：Android官方支持库，提供现代Android开发所需的组件

### 3.4 构建工具
- **Gradle**：现代化的构建系统
- **Kotlin DSL**：使用Kotlin编写构建脚本

## 四 项目结构

```
Android-epub-demo/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── assets/
│   │   │   │   ├── epub/           # 内置的EPUB示例文件
│   │   │   │   │   ├── META-INF/
│   │   │   │   │   ├── OEBPS/       # EPUB内容文件
│   │   │   │   │   └── mimetype
│   │   │   │   └── sample-epubs/    # 示例EPUB文件
│   │   │   ├── java/
│   │   │   │   └── com/
│   │   │   │       └── pgzxc/
│   │   │   │           └── epub/     # 主代码目录
│   │   │   │               ├── ui/
│   │   │   │               │   └── theme/  # 主题相关代码
│   │   │   │               ├── EpubParser.kt      # EPUB解析工具
│   │   │   │               ├── EpubUnzipper.kt    # EPUB解压工具
│   │   │   │               ├── MainActivity.kt    # 主界面
│   │   │   │               └── ReaderActivity.kt  # 阅读器界面
│   │   │   └── res/         # 资源文件
│   │   ├── androidTest/     # 集成测试
│   │   └── test/            # 单元测试
│   └── build.gradle.kts     # 模块构建脚本
├── build.gradle.kts         # 项目构建脚本
└── Readme.md                # 项目说明文档
```

## 五 核心功能实现

### 5.1 EPUB文件处理
- **EpubParser.kt**：解析EPUB文件的目录结构，提取章节信息
- **EpubUnzipper.kt**：处理EPUB文件的解压操作
- **ReaderActivity.kt**：从assets目录复制EPUB文件到应用内部存储并加载

### 5.2 阅读体验
- 使用WebView加载HTML格式的EPUB内容
- 支持JavaScript执行，实现动态样式调整
- 通过水平滑动手势实现章节切换
- 使用Compose的状态管理实现设置的实时预览

### 5.3主题与样式
- 使用Compose的Material3主题系统
- 支持浅色和深色模式
- 可自定义文字颜色和背景颜色

## 六 使用方法

### 6.1 运行应用
1. 克隆项目到本地
2. 使用Android Studio打开项目
3. 同步Gradle依赖
4. 运行应用到Android设备或模拟器

### 6.2 阅读电子书
1. 启动应用，点击"Start Reading"按钮
2. 应用会自动加载内置的EPUB示例文件
3. 使用顶部工具栏的"目录"按钮查看章节列表
4. 使用顶部工具栏的"设置"按钮调整阅读设置
5. 左右滑动屏幕切换章节

## 七 技术亮点

1. **现代UI架构**：使用Jetpack Compose构建响应式、声明式UI
2. **模块化设计**：清晰的代码结构，易于维护和扩展
3. **流畅的用户体验**：平滑的动画和过渡效果
4. **灵活的阅读设置**：提供多种阅读偏好选项
5. **本地文件处理**：高效的EPUB文件解析和加载机制

## 八 未来扩展

- [ ] 支持从外部存储加载EPUB文件
- [ ] 实现书签功能
- [ ] 添加阅读进度保存和恢复
- [ ] 支持字体类型选择
- [ ] 实现文本搜索功能
- [ ] 添加注释和高亮功能

## 九 系统要求

- Android 7.1 (API Level 25) 及以上
- Android Studio Hedgehog或更高版本
- Kotlin 1.8.0或更高版本
- Jetpack Compose 1.4.0或更高版本

## 十 依赖库

- **AndroidX Core**：提供核心Android功能
- **Jetpack Compose**：现代UI工具包
- **WebView**：用于加载EPUB内容
- **Jsoup**：用于解析HTML

## 十一 许可证

本项目采用MIT许可证，详见LICENSE文件。


[1]:resources/epub-az-1.png
[2]:resources/epub-az-2.png
[3]:resources/epub-az-3.png
[4]:resources/epub-az-4.png
[5]:resources/epub-az-5.png
