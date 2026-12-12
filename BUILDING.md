# 构建与签名

## 环境

推荐 Linux x86_64（GitHub Ubuntu runner/Android Studio）。Google Linux SDK/NDK 的主机工具为 x86_64，手机 ARM64 的 proot/AIDE 不能直接等价替代该构建环境。

- Node.js 20（上游最低 18）、npm、Git；`npm ci` 严格使用 package-lock.json。
- JDK 17；Gradle 8.8 由仓库 `android/gradlew` 自动下载。
- Android SDK Platform 36、Build Tools 35.0.0；依赖模块可能另外请求 34.0.0。
- NDK 26.1.10909125，CMake 3.22.1（如未安装由 Android 工具链请求）。
- 配置 ANDROID_HOME/ANDROID_SDK_ROOT，或在本机 `android/local.properties` 写 sdk.dir；不要提交该文件。须安装和接受所用 SDK 的许可证。

```bash
npm ci
node tv/test-focus.cjs
bash tv/build.sh
```

该脚本构建 ARMv7、ARM64 和通用 APK，包含 JS bundle，无需 Metro 开发服务器。产物目录为 `android/app/build/outputs/apk/tv/`，并生成 SHA256SUMS.txt。底层命令：

```bash
cd android
bash gradlew assembleTv -PtvBuild=true -PreactNativeArchitectures=armeabi-v7a,arm64-v8a --stacktrace
```

Gradle 参数可传给 `bash tv/build.sh`。tv 是不可调试的测试变体，但用公开 debug.keystore 签名。与官方包名和签名不同，不可覆盖官方手机版。

## CI

`.github/workflows/tv-build.yml` 支持 main 推送和 workflow_dispatch。checkout 使用触发时的提交，不硬编码 tv 分支。成功后下载 `lx-music-tv-apk` artifact。CI 只构建并上传 artifact，不自动发布 Release；发布说明应记录对应 commit 和构建验证状态。

镜像 SDK、npm、Maven 下载需要网络，Maven 429 等瞬态故障应先看日志再重试。文件哈希用于核对下载完整性；环境/时间戳/依赖工具差异可能影响重建哈希，不能声称字节级可复现。

## 版本与覆盖升级

基础版本来自 package.json（1.9.4），TV 后缀和基础 versionCode 在 tv/tv.gradle。以 tv.5 为例：基础 versionCode 85，ARMv7=85001，ARM64=85003，通用包=85。包名均为 cn.toside.music.mobile.tv。同架构、同签名、递增 versionCode 可覆盖升级。跨架构切包可能发生降级检查。

正式分发应配置你自己保管的长期签名密钥，并调整 TV 变体 signingConfig；不要提交密钥和密码，也不要把公开测试签名包装成可信发布者身份。历史测试安装要切换签名通常需要卸载或迁移数据，不能承诺直接升级。

## 验证

已执行焦点转换测试、相关源码语法/类型检查及各版 CI。全工程 tsc 有上游既有类型错误。电视验收至少覆盖：键盘输入与候选导航、系统键盘切换、局域网文件和直链导入、播放器快捷跳转、暂停时快进、返回原焦点、重启后源配置持久化。未经执行的项目不能标为通过。
