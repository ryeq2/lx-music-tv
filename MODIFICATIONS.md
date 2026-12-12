# TV 分支修改说明

本仓库是非官方衍生项目，基于 LX Music Mobile v1.9.4；不把原作者工作标为本仓库原创。上游来源和许可证见 NOTICE、LICENSE 以及 docs/UPSTREAM_README.md。

| 模块 | 修改 |
| --- | --- |
| `tv/tv.gradle`, `android/app/src/tv/` | TV 构建类型、独立包名、Leanback 入口、横屏、版本号与测试签名 |
| `MainActivity.java` | TV 手机测试横屏、播放栏快捷跳转、进度条按键 |
| `tv/TVPackage.java` | TV 检测、Activity/Modal 焦点事件、键盘方向键路径 |
| `tv/TVLanModule.java`, `assets/tv-lan.html`, `src/core/tvLan.ts` | 手动开启的临时口令 LAN 管理、脚本文件/链接导入、启用删除 |
| `src/components/tv/`, `tv/babel-plugin-focus.cjs` | TV 聚焦控件、二维码、键盘、进度条与导入转换 |
| `src/components/common/Modal.tsx`, `Dialog.tsx` | 避免背景抢焦点、独立窗口焦点与关闭按钮可达性 |
| `src/screens/Home/Horizontal/`, `src/utils/pixelRatio.ts` | 文字侧栏、字号与间距收紧 |
| `src/core/init/index.ts` | TV 跳过首次阻断弹窗；协议内容仍保留；初始化 LAN 与播放按键桥接 |
| 搜索 HeaderBar 与 Search 页面 | 内置字母数字键盘、双击系统输入法、联想区替代旧下拉 |
| `src/utils/tvSearchSuggestions.ts`, `src/vendor/` | 常用词/历史/在线建议合并、拼音首字母索引，第三方许可保留 |
| 播放栏、Progress 组件 | 可聚焦进度条、快退快进、快捷键提示 |

本次仓库整理还增加 README、构建说明、版本历史、第三方许可存档、修改标记，并将 CI 改为 main/手动触发。历史标签基于旧版本源码附加许可/归属声明和修改标记，不修改业务逻辑；main 另有最新维护文档。历史 APK 为原构建产物，不声称后补说明原已存在于旧包内。

没有内置自定义源，没有替用户获取付费内容，也没有把源码缓存、个人 token 或生产签名密钥放入仓库。仓库 debug.keystore 为 Android 调试用途公开测试密钥，非生产凭据。
