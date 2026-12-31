# 05 — Master Test Plan / 总测试方案

## 1. 测试层次

| 层次 | 目标 | 是否自动化 |
|---|---|---|
| Pure Java unit | 数值、状态机、验证、迁移 | 是 |
| Codec/NBT round trip | 数据格式完整性 | 是 |
| Forge GameTest | 方块、机器、多方块、房间、火箭 | 是 |
| Data/asset validation | JSON、模型、纹理、来源 | 是 |
| Dedicated server smoke | 物理端隔离、启动、网络 | 尽量自动 |
| Persistence/restart | 保存、重启、恢复 | 半自动/自动 |
| Multiplayer | 并发、权限、掉线 | 半自动 |
| Client visual/manual | GUI、模型、反馈、流程 | 人工 |
| Performance/soak | tick、内存、网络、长时间稳定 | 半自动 |
| Compatibility | Forge 版本、可选模组、最小冲突集 | 半自动 |

### 按验证目标选择最小前置

每个用例先记录目标、最早必须观察的动作和判定证据。从该动作之前最近的
合法状态开始。判断方法是：跳过某步会不会掩盖要检出的缺陷？会就保留，
否则优先复用已核实的场景。不要让一个准备失败阻塞所有无关场景。

| 目标 | 可以直接准备 | 必须实际发生 |
| --- | --- | --- |
| 数据、单元与 GameTest | 参数、房间、结构、库存和能源 | 计算、拒绝、成型、加工、消耗、产出和守恒中被测的部分 |
| 界面、模型、音效、JEI | 有效装备、环境、合格站点、可查配方 | 打开、点击、渲染、听音、切换、重载及相应回执 |
| 安装、生产、采集 | 未安装组件、合法原料或待勘探世界，三者分开 | 工作站安装和库存变化；真实配方和加工；自然生成、采集和掉落 |
| 跨系统交接 | 已组装火箭、空间站、未结算任务 | 所选的加注、起飞、转移、降落、提交、结算或授权交接 |
| 科技路线与连续实玩 | 仅原用例许可的初始资源与世界 | 解锁、材料可得性、指定片段、顺序和进度连续性 |
| 可靠性与性能 | 指定历史存档、基准机和负载 | 冷启动、真实重启、故障恢复、多人竞争、计时和规定的完整时长 |

仅在隔离副本允许预制状态、创造模式、测试初始化或控制台发物、传送、布置方块。
不得写入预期读数、结算结果或通过标记，不改真实世界、生产开关或发行包。
准备后以服务端核实模式、权限、装备、成型、所有权、环境和配置。若直接发物
不能创建合法内部状态，改用合格存档或最短合法初始化。非默认配置不外推默认体验。

登记候选提交与 JAR 哈希、Forge/JEI、配置、只读基准和关键状态；每次用新副本。
候选、输入、依赖或观测方式变化时按影响范围复核。只有所属连续测试验证成功、
正常停服且完成绑定的导出才能作为指定重启父档。失败副本、私有诊断和独立短测禁止替代。
按原清单步骤记录实做、预期、实测、日志或画面、耗时、未覆盖条件及失效条件；
预检数、命令数和脚本数不是通过数。同等有效证据不重跑，部分证据只覆盖对应子项。

准备失败注明目标未执行，保留最后成功动作、首个失败和样本，区分产品、脚本、
场景、自动化、环境、偶发或待查原因。连续两次同类失败即复评，已有更严格限制时
从严；先做正反对照，输入、修复或待验证假设有变化才重排长测。严重度和发布规则不变。

### 完整测试的执行时机

按 [ADR-018](decisions/ADR-018-PARITY-FIRST-FULL-ACCEPTANCE-SCHEDULING.md)，
以 `docs/PORTING_MATRIX.md` 为准，全部原有机械和维度完成实现后，再执行
长时间负载、完整远程专服、真实 GPU、双真实客户端及全机械/全维度集成测试。
仅将清单项标记为 `DEFERRED`、`REJECTED`、`MISSING` 或 `UNKNOWN` 不算完成；
单个切片或中间版本完成也不触发这套完整测试。

开发期间仍须完成各切片的短周期构建、定向自动测试，以及新增行为对应的
存档迁移、资源守恒、安全和恢复验证。延期项目不得记为通过；版本发布前
仍须取得对应 Required Gate 的实际证据和人工批准。

## 2. 通用构建命令

每个版本至少：

```bash
./gradlew clean build
./gradlew runData
git diff --exit-code
./gradlew runGameTestServer
```

`runData` 后出现 diff，说明生成内容未提交或生成不稳定，Gate 失败。

`v0.0.1` 尚未建立 Forge/Gradle 工程，以上命令在该版本记录为 `NOT_APPLICABLE`。治理基线改为运行：

```bash
python scripts/validate_repository.py --require-approved-identity
git diff --check
```

自 `v0.0.2` 建立 Gradle Wrapper 后，通用构建命令恢复为必跑项。

## 3. Pure Java 单元测试

优先覆盖：

- 火箭质量、推力、燃料和可达性；
- 飞行状态合法转移；
- 天体父子关系和环检测；
- 轨道/任务时间；
- 数据迁移；
- XML 导入映射；
- 结构限制；
- 权限和范围验证；
- 恢复事务决策。

要求：

- 成功路径；
- 边界值；
- 非法输入；
- 超大输入；
- 缺字段；
- 重复 ID；
- 旧 schema；
- 不可逆状态。

## 4. Codec/NBT 测试

所有持久化对象必须测试：

```text
object → encode → decode → equivalent object
```

以及：

```text
old schema → migration → current schema
```

重点对象：

- `CelestialBodyDefinition`
- `CelestialBodyState`
- `RocketStructureSnapshot`
- `RocketFlightState`
- `RocketTransferJournal`
- `StationState`
- `SatelliteMissionState`

必须测试：

- 缺失字段；
- 未知字段；
- 非法 ResourceLocation；
- 超大列表；
- 损坏 NBT；
- 未来版本；
- 降级加载；
- 默认值。

## 5. GameTest 分类

命名：

```text
<system>_<behavior>_<expected>
```

示例：

```text
machine_valid_recipe_produces_output
machine_restart_preserves_progress
celestial_invalid_parent_rejected
atmosphere_sealed_room_becomes_breathable
atmosphere_open_room_stays_vacuum
rocket_valid_structure_assembles
rocket_failed_spawn_rolls_back
rocket_disassembly_restores_inventory
station_allocator_avoids_overlap
```

每个版本文档列出最低必需测试，不得用一条大测试覆盖全部行为。

## 6. 专用服务端

必须验证：

- 无图形环境启动；
- common 代码不加载客户端类；
- 玩家加入和同步；
- 两玩家同时操作；
- 玩家掉线；
- 区块卸载；
- 世界保存；
- 服务器停止并重启；
- 配置不一致时给出清晰错误；
- 没有可选客户端模组时仍启动。

日志判定：

- 项目来源 `ERROR` 为失败；
- 重复且无法解释的 `WARN` 为失败；
- 已接受警告必须记录到版本 Known Issues。

v1.8 开发 GameTest 的故意拒绝与注入故障日志另按
[ADR-072](decisions/ADR-072-V180-GAMETEST-LOG-EXPECTATIONS.md)逐条核对来源、批次和次数，
并要求完整正常结束及原生测试通过；这不改变专服、原生验证主机或客户端的上述规则，
不接受 R-021 保存风险，也不豁免性能预算或任何 Required Gate。

## 7. 重启矩阵

对持久化功能，在关键状态执行：

```text
save
→ stop server
→ restart
→ assert state
→ continue action
```

火箭 `v0.6.0` 至少在：

```text
ASSEMBLED
FUELED
COUNTDOWN
ASCENT
TRANSIT_PREPARED
DESTINATION_SPAWNED
DESCENT
LANDED
```

分别测试。

## 8. 复制/丢失不变量

操作前后统计：

```text
world blocks
container items
fluid amount
energy where applicable
rocket snapshot contents
passengers
entities
transaction journal
```

除明确消耗（燃料、配方材料）外：

```text
before = after
```

任何“偶尔多一份/少一份”都是阻断级问题。

## 9. 网络与恶意输入

至少测试：

- 远距离请求；
- 未加载区块坐标；
- 不存在对象；
- 错误 BlockEntity 类型；
- 超长字符串；
- 超大列表/NBT；
- 重放请求；
- 状态机不匹配；
- 无权限玩家；
- 高频请求；
- 客户端谎报燃料/质量/目的地。

预期：

- 安全拒绝；
- 不加载区块；
- 不崩服；
- 不修改世界；
- 记录有限且不刷屏的诊断。

## 10. 性能测试

### 大气

- 节点访问受 `maxAtmosphereNodesPerTick` 限制；
- 16 个活跃 vent、每房间不超过 4096 方块时，服务端持续运行；
- 打开墙体后不进行无界同步重扫；
- 未加载区块不被强制加载。

### 火箭

- 最大允许结构的扫描和快照不会冻结服务器到 watchdog；
- 渲染缓存只在结构变化时重建；
- 同步数据分块或压缩，不发送到无关玩家；
- NBT 大小在限制内。

### 空间站/卫星

- 不因任务计时强制加载区块；
- 100 个离线任务不逐 tick 扫描全部世界；
- 区域索引查询有边界。

性能报告必须写明：

- CPU、内存、JVM；
- Forge 和模组版本；
- 测试世界；
- 实体/方块数量；
- 采样时长；
- 平均、P95、最大 tick；
- 分配/GC 观察；
- 结论和预算。

## 11. 人工验收

人工测试不是随意游玩。每个用例必须有：

```text
ID
前置条件
步骤
预期
实际
截图/录像
测试人
日期
构建哈希
```

视觉验收包括：

- 无缺失纹理；
- GUI 缩放正常；
- 错误原因可读；
- 模型方向和碰撞合理；
- 发射/着陆状态可理解；
- 专服两名玩家看到一致状态。

## 12. Forge 版本矩阵

发布基线：

```text
Forge 47.4.10
```

兼容通道：

```text
Forge 47.4.23
```

Gate 规则：

- 基线失败：阻断发布；
- 最新通道失败：必须调查并记录；若是 Forge 回归可暂时标记不支持，但需证据；
- 不在未评估的 Forge 版本上自动改变发布基线。

## 13. 缺陷严重度

| 级别 | 示例 | 发布影响 |
|---|---|---|
| Critical | 复制、存档损坏、远程崩服、火箭永久丢失 | 阻断 |
| High | 核心闭环不可完成、多人状态严重不同步 | 阻断 |
| Medium | 次要机器/GUI 功能异常，有绕过 | Beta 可记录，1.0 通常阻断 |
| Low | 文案、轻微视觉、非核心体验 | 可记录发布 |

## 14. 测试证据不可伪造

v1.0 起还适用 [质量预算](17-V1PLUS-QUALITY-BUDGETS.md)和具体版本的
真实 GPU、双真实客户端、迁移恢复与压力场景。Linux 软件渲染只计 `V0`
补充冒烟，不能替代 `V1/V2`；历史视觉豁免按 ADR 到期，不自动继承。

不接受：

- 未实际运行却填写 PASS；
- 用“理论上可用”代替专服测试；
- 删除失败用例；
- 把断言改为仅打印日志；
- 用无限超时掩盖死锁；
- 用人工修改世界恢复结果；
- 只保留最后一段日志而无构建哈希。
