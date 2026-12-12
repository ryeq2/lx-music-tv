# 历史发布索引

以下迁移保留各版原始 APK，不重新签名或修改；标签基于对应的原始 TV 源码提交并追加仅用于许可/归属说明的提交；原始构建提交另见下表。自动源码归档对应标签，其功能源码与该历史版本一致。每个 Release 附带 SHA256SUMS.txt、来源与校验清单，以及 LICENSE/NOTICE/第三方许可材料压缩包。旧包内置许可展示未做补丁；分发时应随包保留随附许可材料。

全部为非官方测试版；不要将其标为官方稳定版。

| 版本 | 源码提交 | 原 CI 成功记录 |
| --- | --- | --- |
| [v1.9.4-tv.1](https://github.com/ryeq2/lx-music-tv/releases/tag/v1.9.4-tv.1) | [`4132e05`](https://github.com/ryeq2/lx-music-tv/commit/4132e05c1f11aa2dae8ca383621918fbdc344719) | [成功构建](https://github.com/ryeq2/lx-music-mobile/actions/runs/48941579000) |
| [v1.9.4-tv.2](https://github.com/ryeq2/lx-music-tv/releases/tag/v1.9.4-tv.2) | [`81db160`](https://github.com/ryeq2/lx-music-tv/commit/81db1602795c75ee37d19bd6b09ad165226f53a8) | [成功构建](https://github.com/ryeq2/lx-music-mobile/actions/runs/48946762062) |
| [v1.9.4-tv.3](https://github.com/ryeq2/lx-music-tv/releases/tag/v1.9.4-tv.3) | [`19d59d6`](https://github.com/ryeq2/lx-music-tv/commit/19d59d684854a7549ac309ed6ee80e6a4f429540) | [成功构建](https://github.com/ryeq2/lx-music-mobile/actions/runs/48950986412) |
| [v1.9.4-tv.4](https://github.com/ryeq2/lx-music-tv/releases/tag/v1.9.4-tv.4) | [`1aa6d44`](https://github.com/ryeq2/lx-music-tv/commit/1aa6d44cb6f6af65ad2e52651c526f43fef4c6f3) | [成功构建](https://github.com/ryeq2/lx-music-mobile/actions/runs/48955054853) |
| [v1.9.4-tv.5](https://github.com/ryeq2/lx-music-tv/releases/tag/v1.9.4-tv.5) | [`9dd8ff5`](https://github.com/ryeq2/lx-music-tv/commit/9dd8ff57b11ac2e722c01c882b223817d705b09c) | [成功构建](https://github.com/ryeq2/lx-music-mobile/actions/runs/48958017650) |

## 验证边界

tv.1 基础可用、tv.2 扫码文件上传、tv.4 内置键盘已有用户反馈；tv.5 已构建且签名验证通过，快捷跳转和进度控制仍需更多实机反馈。用户反馈不是自动化测试报告，不能推断覆盖所有设备和功能。

main 本次主要做文档、声明、CI 默认分支整理和源码修改标记；迁移附件是原始构建产物，不声称已在新仓库重新构建成相同字节。
