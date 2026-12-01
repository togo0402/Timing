# 变更记录

## 1.4.3（2026-12-02）

- W1 布局 `Chronometer` 改成普通 `TextView`，去掉旧计时控件残留文本。
- 启动计时时先刷新小部件再启动 Service，减少短暂显示上一段计时。
- 保留墙钟每秒只刷新 W1。

## 1.4.1（2026-12-02）

- W1 彻底移除 Chronometer：该 ROM 的 widget host 会把正向 base 显示为负数。
- 改为设备墙钟静态文本；TimerService 计时中每秒只刷新 W1（W2/W3 仍按分钟）。
- 实测问题设备 `05:48 → 05:53` 正常递增。

## 1.3.7（2026-12-01）

- W1 负计时最终修复：现场日志显示 `elapsed` 正常，但该 ROM 的 `Chronometer` 即使 base 为正仍显示 `-318`。
- W1 改为完全按设备墙钟计算，`setTextViewText` 静态显示；TimerService 每秒刷新，因此仍每秒走。
- 文本 <1h `MM:SS`，≥1h `H:MM:SS`，18sp，避免 88dp 宽度截断。

## 1.3.4（2026-12-01）

- 覆盖安装后自动刷新所有小部件：新增 `WidgetRefreshReceiver`（MY_PACKAGE_REPLACED）+ `MainActivity.onResume`。
- 修复“版本已是 1.3.3 但 W1 仍显示旧负计时”：launcher 缓存的旧 RemoteViews 不会自动重绘，需刷新/重加。
- 保留 W1 base clamp 与跨重启静态文本。

## 1.3.3（2026-12-01）

- 分类导入页新增「格式说明 / AI 提示词」超链接：样板 JSON + 可复制 AI 提示词，支持从 AI 生成可导入 JSON。
- 小部件 W1 修复跨重启负计时（`Chronometer` base 为负）：base clamp ≥0，跨重启改为静态 `HH:MM:SS`。
- 保持 1.3.2 的 NFC 空白 NTAG 修复。

## 1.3.2（2026-12-01）

- 修复空白 NTAG215 无法写入：ReaderMode 去掉 `FLAG_READER_SKIP_NDEF_CHECK`，否则 Tag 缺少 `Ndef/NdefFormatable`。
- `writeNdef` 支持 `Ndef` 覆盖、`NdefFormatable.format(message)`、失败后「空格式化 + Ndef 写入」兜底。
- 增加 `TimingNfc` 日志（tech 列表、NDEF 状态、写入大小/异常）。
- 实测两张 NTAG215：写入 79 字节，桌面可拉起。

## 1.3.0（2026-11-27）

- 新增「记录导入 / 导出」：设置 → 数据。
- 导出可选时间范围（默认最近 7 天）与事件范围（分类树多选）；已结束记录按区间裁剪；JSON 文件/剪贴板。
- 导入支持文件/粘贴，按 path 补建分类，同 typeId+startAt+endAt 去重；报告导入/跳过/创建/非法。
- 新增域层单测 `RecordsImportExportTest`。

## 1.2.1

- 统计页支持切换其他日/周/月：左右导航 + 玻璃月历 + 回到今天。
- 计时页非今天时显示「今天」快捷胶囊。
- 分类批量选择后长按拖动移动：拖到分类=子级，拖到空白=一级；子树保持关系；禁止自身/子孙。

## 1.2.0

- 计时页改为横向 Gantt：0–24h 默认，双指缩放 30min–24h，单指横拖，纵向滚动。
- 日期胶囊 + 6×7 月历弹层。
- NFC/分类批量删除；NFC 单删确认。
- 全页面 Fluid Glass（统计/分类/NFC/导入导出/权限）。

## 1.1.4

- NFC 注册 `TECH_DISCOVERED` + tech filter：无 NDEF 卡也能被系统拉起（需确认）。
- NFC 标签诊断（可写/只读/无 NDEF）。

## 1.1.3

- 统计/分类/NFC/导入导出/权限页 Glass 化。

## 1.1.2

- 小部件添加失败时引导开启 HyperOS「桌面快捷方式」权限。
- 关闭 predictive back，修复侧滑返回叠影。

## 1.1.1

- 统计「未统计」灰环/灰行；导航 tab 根跳转修复；导入 JSON 框限高；W2 环前进端圆头；目标时长（分类默认/本次/计时中修改）；短事件甘特条；分类叶子去掉「叶子」。

## 1.1.0

- 通知计时条（标准通知 + Chronometer）；NFC 后台 AAR；小部件重做；深色模式；设置层级；关于页；时间轴视觉；R8。

## 1.0.0

- 首个可用版本：分类树、计时、统计、NFC、小部件、导入导出。
