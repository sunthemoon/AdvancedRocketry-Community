# W623：从独立场景验证客户端行为

2026-12-31，Codex Root。按[专项任务](../v1.8.0-test-strategy-audit-20261231.md)
执行。开发分支起点 `a29559a22`，实测对象仍为冻结 C6。沿用
[桌面安排](records/OWNER-DECISIONS-20261124.md)与重型 JVM 互斥规则。

1. 先验证 [J14](records/CAMPAIGN-CHECKLISTS-J.md#j14--hud-layout-and-worn-component-rendering)
   第 6 步的 F3 子项。复制 K16/v2，以合法装备和实际补氧建立场景。
   核对普通玩家、月面、服务端读数、真实显示设置及切换前中后三帧。
   对照独立入场条件、错误装备、读数、模式和父档。F1 和重载分别取证。
2. 检查 W598 的 30 个会话，结合 A–J 清单、实际调度和失败证据，
   逐类区分准备、观测和连续性要求。已完成项不再排队。
3. 把最小前置原则写入测试计划、入口和交接，更新中文审计与进度记录。

`write_scope`：本任务、`records/W623.md`、任务队列、实施日志、当前状态、
交接、`AGENTS.md`、`docs/05-MASTER-TEST-PLAN.md` 和
`D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/w623*`
内的新脚本、副本与独立证据。其余输入只读。不得修改候选、历史封包、
玩家世界或生产开关，不为 W601 生成父档，不改变版本、Gate 或发布批准。

**独立入口入库。** 首例完成后的工具切片基线为 `2266c119b`，专用工作树
`D:/GitHub/arce-v180-w623`，分支 `codex/v1.8.0-w623-observations`。
该工作树的 `write_scope` 仅为 `scripts/campaign_client/hud_scene.py`、
同目录 README 和 `tests/test_campaign_client_hud_scene.py`。生成的请求须能
与首例原始发送内容核对，能独立指定显示组合并拒绝非法状态和父档。
只运行离线单元测试及原始请求比对；实机仍用原协议和外部预约。
