# 第三方许可与来源

本项目保留上游 LX Music Mobile 的 LICENSE 与声明；上游、npm、Gradle 依赖各自许可证不因 TV 修改而消失。以下为本分支直接新增/内嵌组件的明确清单，不声称是 APK 所有传递依赖的完整法律审计。

| 组件 | 版本 | 许可 / 权利人 | 用途与位置 |
| --- | --- | --- | --- |
| LX Music Mobile | 1.9.4 | Apache-2.0；lyswhut 与上游贡献者；另见上游补充声明 | 主工程；根目录 LICENSE、NOTICE、docs/UPSTREAM_TERMS.md |
| qrcode-generator | 1.4.4 | MIT；Copyright (c) 2009 Kazuhiko Arase | 二维码，src/vendor/qrcode.js 与 qrcode.d.ts；完整许可在 third_party/licenses/qrcode-generator.txt |
| pinyin-pro | 3.26.0 | MIT；Copyright (c) 2022-present zh-lx | 本地首字母转换，src/vendor/pinyin-pro.js；许可在 src/vendor/pinyin-pro.LICENSE 及 third_party/licenses/pinyin-pro.txt |
| NanoHTTPD | 2.3.1 | BSD-3-Clause；组件作者见许可原文 | Gradle 依赖 org.nanohttpd:nanohttpd:2.3.1；局域网 HTTP 服务；许可在 third_party/licenses/NanoHTTPD.txt |

来源：

- https://github.com/lyswhut/lx-music-mobile
- https://github.com/kazuhikoarase/qrcode-generator （npm qrcode-generator@1.4.4）
- https://github.com/zh-lx/pinyin-pro （npm pinyin-pro@3.26.0）
- https://github.com/NanoHttpd/nanohttpd/tree/nanohttpd-project-2.3.1

内嵌 QR 组件保留原文件头与许可引用；pinyin-pro 保留发行包文件与 MIT 原文，没有把它们改署名为本仓库作者。二维码商标权属于 DENSO WAVE INCORPORATED。

其余依赖包括 React、React Native、react-native-navigation、TrackPlayer、QuickJS 等；依赖版本见 package-lock.json 和 Gradle 文件。构建/再分发时应保留各包附带的 LICENSE/NOTICE、APK 内归档元数据和所需声明，并检查各依赖及原生子依赖的完整许可要求。本文件不重新授权它们，也不将许可证不同的组件统一描述为 Apache-2.0。

`third_party/npm-lock-licenses.json` 是 package-lock.json 里的依赖元数据快照；缺失许可证字段明确标为未记录，不能将此机器快照当作完整许可证文本或完整依赖审计。
