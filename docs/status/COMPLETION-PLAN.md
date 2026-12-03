# 至完成的分会话计划

更新：2026-12-03。活动开发版本为 v1.8.0，优先按现有候选补齐原生测试并复核视觉证据；
验收游标仍在 v1.0.0。分支为 `codex/v1.8.0-classic-content`。
已验证的开发进度按功能提交和非强制推送，不把提交当作 Gate 批准。
本计划只记录现状；历史运行与失败保留在各版本实施日志及证据中。
2026-12-03 起 Root 由 Codex 担任（AGENTS.md 第 13 节），沿用简化流程；
已封存轮次和候选 C6 不改写。当前进度见 [版本状态](CURRENT_VERSION.md)；测试优先级见
[Root 任务队列](../work/v1.8.0-root-queue/QUEUE.md)。
所有者已选择按已接受的 ADR-064 用 Forge 事件实现机器内核（2026-10-11，Claude Code 会话中的
选择题，所有者所选选项原文为 "Follow the accepted ADR-064 (Recommended)"）；ADR-068 及原生/JDI 观察
不再是前置条件。下文各条记录的历史状态仍然有效，只是不再阻塞派活。
内容台账已于 2026-10-13 按 W30/W31 对账（`065c0c36`），之后每次合入由 Root 同步。

## 固定规约

1. 读取 AGENTS.md 要求的文件和当前实施日志；公共契约先审核、接受，再实现。
2. 同版本任务使用独立 worktree 和互不重叠的 write_scope；中央文件由集成者独占。
3. 构建、GameTest、专服前检查空间，低于 10 GB 不启动。保留可复核的命令、
   日志、结果、补丁和清单，不重复打包完整源码；大型制品用明确外部位置和 SHA。
   临时脚本和输出放 `D:/GitHub/ARCE-Task-Evidence`；新验证子进程的 TEMP/TMP
   使用其任务目录，不修改全局环境或注册表。
4. 实际失败不改成通过，不放宽断言或预算；清理只涉及自己的已结束临时副本。
5. 已验证的阶段及时提交、推送；未知归属的未提交文件不接管，版本通过由维护者决定。

`[x]` 表示列明开发范围已有验证和提交，不表示整版发布通过；
`[~]` 表示实施中，`[ ]` 表示未完成，`[H]` 表示需要维护者或真实硬件。

## 已提交的前序开发范围

详细状态和证据分别见 [v1.5 日志](../work/v1.5.0-implementation-log.md)、
[v1.6 日志](../work/v1.6.0-implementation-log.md)、
[v1.7 日志](../work/v1.7.0-implementation-log.md)。继承的发布 Gate 仍开放。

- [x] C1：v1.5 审核修订。
- [x] C2：电梯端点和权限矩阵的开发切片。
- [x] C3：限定原生身份与恢复矩阵。
- [x] C4：按站点天空的开发实现；真实视觉未验收。
- [x] C5：v1.5 开发交付记录。
- [x] C6：v1.6 契约。
- [x] C7：卫星组件与代表类型。
- [x] C8a：任务预算、资源表和持久化策略。
- [x] C8b：资源任务与交付。
- [x] C9：v1.6 限定恢复和开发交付。
- [x] C10：v1.7 契约。
- [x] C11：激光、重力和权限审计框架。
- [x] C12：黑洞能源、电梯物流和目标系统。
- [x] C13：v1.7 破坏边界和限定恢复；参考硬件与刷写预算验收仍开放。

## v1.8.0 经典内容补齐

依据 [版本范围](../versions/V1.8.0-CLASSIC-CONTENT-COMPLETION.md)、ADR-060–066
和 [实施日志](../work/v1.8.0-implementation-log.md)。诊断工具提交为
`f945dc1c33f09199da9d47663e891acf1cf4a475`，已推送；Java 制品绑定见最新证据。

### C14 移植清单与批次 `[x]`

处置、来源和批次契约已接受；不等于剩余内容已实现。

### C15 材料与行星开发切片 `[x]`

C15a 材料、小型压板机及其获取；C15b 地表、地物与行星矿石；C15c 系外世界、
合法非正方形火箭的着陆覆盖和审核修订已有提交。真实客户端与视觉验收未完成。

### C16 机器与科技依赖 `[~]`

> **当前状态（2026-10-14，Root 对账）**：C16b、C16c、C16d 已交付（C16d 的追踪电路、移除 Tau Ceti 后的配方图复跑和再平衡 CHANGELOG 由 W35 完成）；C16a-07b 由 W41 完成（`c954a329`，托管运行 38496718830）。下面的 C16a-03b 物理适配器、guard 链等预交接条目已由 W01 内核（`ab5d9808`）取代。逐行处置与证据见 [W30 第 1 节](../work/v1.8.0-root-queue/records/W30-STATUS-PROPOSAL.md)，批次证据见 `docs/work/v1.8.0-c16b-machines/`、`v1.8.0-c16c-machines/`、`v1.8.0-c16d-components-graph/` 的 VERIFICATION.md。

- [x] C16a-01 源码范围：配方签名、旧任务暂停保留和菜单反馈。
  - [ ] 完整 S1、恶意回调、拆除与原生保存资格验证。
- [x] C16a-02：燃烧发电机开发切片。
- [x] C16a-03a：银行领域与有界模型 codec；仅模型资格。
- [~] C16a-03b：物理适配和共享保存。
  - [x] 01 数据范围：不可变值、原始根保留、固定容量。
  - [~] [原始根无损预检修正](../work/v1.8.0-c16a-hatches/RAW-FIDELITY-TASK-01.md)：
    [四文件源码](../work/v1.8.0-c16a-hatches/RAW-FIDELITY-SOURCE-01.md)经独立审核后
    提交、合并并推送至 `a34de0ad`；作者及独立 Java 定向验证各 75/75 通过。
    精确提交的全部 JUnit 通过；该提交整批 GameTest 曾失败，最新结果见下方回归记录，
    原始字节与计数已由 Root 独立审核。不开放保存 writer，不宣告物理 hatch 交付。
  - [x] K1：复合键排序的纯计算。
  - [x] K2：有界规范字节的私有计算、实际完整自动回归及独立证据审计。
  - [x] K3：私有 SHA-256 计算；源码审核、完整自动回归、独立证据审计与代码推送。
  - [x] 既有保存保护的有界诊断脚本及真实卸载事件观测器，已审核、提交和推送。
  - [x] 测试副本出生点迁移的设定源码，已审核、提交和推送；不作专服运行交付。
  - [x] SETUP05 固定专服诊断：首次真实卸载/实时恢复、第二主机重启拒存和字节保留，
    70.746109 秒实际通过、独立结果审核完成；四次原始失败不改写。
  - [~] [C16a-S1-GUARD-OBS04](../work/v1.8.0-c16a-save-guard/STATE-OBSERVATION-TASK-04.md)：
    固定只读状态观测、完整自动回归和独立结果审核已存证；原 native04 仍失败，清理被策略拒绝。
  - [x] [C16a-S1-GUARD-SETUP05](../work/v1.8.0-c16a-save-guard/SETUP05-VERIFICATION-01.md)：
    测试副本三处近邻标记隔离源码审核、集成与 Root 137 Python 通过；
    仅固定两主机原生诊断及独立结果审核已验证，不改 Java/保存行为、不开放新 writer；清理仍被拒绝。
  - [~] 完整 hash/frame/native codec、GuardTicket 与真实 owner 生命周期：
    owner 与比较器的双 LOAD 记录、EMIT 比较接入已独立审核并组合，
    相关测试已在终态托管回归实际执行；不替代已安装权限、完整 hatch、
    原生重新准入或失败处置验证。中央注册、物理接入和保存运行集成未完成，候选尚未交付。
    出站比较/保留观察提案的原审核 (`D:/GitHub/ARCE-Task-Evidence/v1.8.0/observer-seam-independent-review-20261007/REPORT-01.md`)
    保留历史 Medium；LOAD 记录接口的另版补充已完成独立复审 (`D:/GitHub/ARCE-Task-Evidence/v1.8.0/observer-load-join-independent-review-20261007/REPORT-01.md`)，
    提案文本补全记录接口和见证时序，无新增 C/H/M/L。
    [限定实施记录](../work/v1.8.0-c16a-hatches/LOAD-JOIN-IMPLEMENTATION-01.md)已按条件授权
    采纳私有技术补充；owner、精确根比较及真实区块观察器已在三个独立工作区写成，
    分别完成限定范围源码审核；[原私有检查点](../work/v1.8.0-c16a-hatches/PRIVATE-SOURCE-CHECKPOINTS-01.md)保留为历史。
    后继[未启用保存源码](../work/v1.8.0-c16a-hatches/GUARDED-SAVE-SOURCE-INTEGRATION-01.md)
    已独立核验组合和真实类型依赖，固定源码 139 个生产文件的有界编译通过；
    171 个输入无漂移，生成 189 个 class、保留一项警告；该局部编译不执行测试，
    而[终态托管结果](../work/v1.8.0-ci/RESULT-21.md)实际通过对应全部机器测试。
    49 个实际改动文件合入 `8f7e1d10` 并正常推送，注册/入口不变；
    物理/放置/拆除接入、完整生命周期处置与原生验证仍开放，不据此开放 writer。
  - [~] [公共保存接口](../work/v1.8.0-c16a-hatches/COMMON-GUARD-BRIDGE-SOURCE-01.md)：
    三个方法与五项新 GameTest 已独立审核、提交并正常推送至 `826f5f20`；
    限定缓存编译和五项原有领域单测通过；新五项 GameTest 已在精确提交上执行，
    前序回归的 Planetary 和 Tau 失败保留；最新批次通过不证明唯一原因。
    停服/最终保存/重启资格及物理机器交付未完成。
  - [x] [车床不可变配方行](../work/v1.8.0-c16a-hatches/RECIPE-ROWS-SOURCE-01.md)：
    三个精确冻结 record 经独立审核后提交、推送至 `60f15645`；固定提交单测 9/9，
    独立开发复跑 13/13。完整配方、native 解析、注册和首台车床仍未完成。
  - [x] [共享资源守卫数据与单测](../work/v1.8.0-c16a-hatches/GUARDED-RESOURCE-CHECKPOINT-01.md)：
    五个精确源码后像经独立审核后提交、推送至 `8d521406`；完整托管单测实际执行
    新增八项与原有 39 项资源用例并通过。三次本地失败不改写，作者已清理自有结束输出。
    仅限数据源码/单测范围；整体回归仍因 Tau required 失败，不开放物理 owner、保存 writer，
    不作台账交付或 Gate 批准。
  - [x] [有界原始区块元数据](../work/v1.8.0-c16a-hatches/CHUNK-METADATA-CHECKPOINT-01.md)：
    两个精确后像经源码及集成审核后提交、推送至 `3e2f6f1b`；固定提交定向测试 10/10，
    独立开发复测另有 10/10。只读取不可变坐标/type 记录，不安装 FULL 观察、owner 或保存接口。
    [精确源码完整回归](../work/v1.8.0-ci/RESULT-18.md)已结束，十项新单测也全部通过；
    整批仍因 required Tau 往返失败，不复用前一提交的结果。
  - [ ] [02 真实空 hatch 生命周期](../work/v1.8.0-c16a-hatches/EMPTY-LIFECYCLE-TASK-01.md)（in-progress）：
    [独立空 hatch 权限衔接](../work/v1.8.0-c16a-hatches/EMPTY-REMOVAL-GUARD-IMPLEMENTATION-01.md)
    的[源码检查点](../work/v1.8.0-c16a-hatches/EMPTY-REMOVAL-GUARD-INTEGRATION-01.md)
    已完成独立审核、修正回调后的实际方块状态检查并提交、推送至 `7d7b474e`；
    精确提交的[终态回归](../work/v1.8.0-ci/RESULT-22.md)已通过，新增权限边界测试实际执行。
    这不是物理生命周期交付。保存前置保护、生成/磁盘 Proto 观察、放置/取消/拆除
    期望记录、真实接入、最终卸载、保存 writer 与重启仍未实现或验证。
    [ADR-068](../decisions/ADR-068-V180-CLASSIC-NATIVE-OUTER-OPERATIONS.md)仅为提案：
    固定普通玩家的一个放置、两个拆除调用点，保留原版交互与异常语义。
    用户已于 2026-10-07 [选择限定拦截](../work/v1.8.0-c16a-hatches/OUTER-HOOK-OWNER-DECISION-01.md)，
    条件是独立审核、保存/异常恢复契约及实际验证后才开放物理 hatch。
    ADR 第 2 版的限定架构/决定范围已独立审核，未发现可操作问题，仍为 PROPOSED；
    具体契约、依赖和风险处置仍待审核，不安装 hook、不接受 R-021。
    [完整私有操作研究](../work/v1.8.0-c16a-hatches/PRIVATE-OPERATION-RESEARCH-01.md)
    已按固定源码形成提案；[独立分配审核](../work/v1.8.0-c16a-hatches/PRIVATE-OPERATION-REVIEW-01.md)
    留有两项 Medium：真实放置/结果认证和 provisional LOAD/可用性/终态绑定。
    未知结果与覆盖失败政策、源物品边界及跨存储守恒也未决定或证明；
    [原生放置事实](../work/v1.8.0-c16a-hatches/PLACEMENT-ENTRY-FACTS-01.md)已明确真实 pre-write context
    与同 context 直接调用边界，但未证明来源认证。完整后继契约与拦截兼容事实
    并行处理，不分配未接入的操作 helper。
  - [x] [带电插口格式数据检查](../work/v1.8.0-c16a-hatches/POWER-CARRIER-FORMAT-SOURCE-01.md)：
    三个精确后像经独立源码审核后提交、正常推送并集成至 `257e7b3a`；
    独立开发和固定已发布提交的缓存 javac/Jupiter 各 13/13 通过，后者 49 个输入无漂移。
    只检查稳定私有根的有界格式，不赋予 Item、ticket、放置/掉落或资源使用权限。
    Root 两份结束输出已清理，原统计与另版更正保留；完整回归与实际 FE 守恒未完成。
  - [ ] 服务端 creative 输入的复制/覆盖前拦截与真实客户端、FE 守恒证明。
  - [ ] 03/04 物理 hatch、capability、controller 与首台车床。
- [x] C16a-04：五种流体和气罐开发切片。
- [x] C16a 储罐、泵和容量开发切片。
- [x] C16a-07a：电机和机壳组件定义。
- [x] C16a-R021-DOC01：仅更正 R-021 并提出 ADR 说明；独立事实审核，不是风险接受。
- [ ] C16a-LOAD-BINDING-20：status: in-progress。独立只读资格复核确认两个既有
  Medium 接入前置仍开放。限定 LOAD/可用性/终态绑定的三份文档已返回，
  原字节提交、正常推送至独立草案分支 `932600d9`；未独立审核或接受，未合入主分支。
  U2 的正常 in-Level 放置调度已取得下述限定资格证据；旧稿原字节仍未改动或采纳。
  U1/U3–U7 与 O1/O2/O3、两项完整 Medium 前置仍开放，不授权物理 hatch。
- [x] [C16a-HATCH-NATIVE-LOAD-21](../work/v1.8.0-c16a-hatches/NATIVE-LOAD-ORDER-VERIFICATION-21.md)：
  仅测试侧原生时序资格。精确源码 `3939dd55` 经独立实际 diff 审核和完整复跑，
  合入并正常推送至 `79cb3e91`。新放置的同步 onLoad 与整块 fresh 队列区分；
  两次 hatch LOAD 是一次调用中的新票据，不是两次回调。未证明真实 hatch 准入、
  provisional 可用性或保存/终态绑定，不关闭父任务或两项 Medium。
- [x] [C16a-PLACEMENT-PROVENANCE-22](../work/v1.8.0-c16a-hatches/PLACEMENT-PROVENANCE-VERIFICATION-22.md)：
  仅测试侧原生调用资格。修订源码 `7f5c5b18` 经独立实际 diff 审核及完整复跑，
  合入并正常推送至 `71594573`。三项新测试观察普通 survival/creative 与 first-use
  直接放置；相同实际 context/外层调用不能充当内层来源或终态结果认证。
  初版探针注册副作用已修正并复核，原始通过批次及 Medium 保留。没有生产改动，
  不关闭完整 U1、父任务、两项 Medium 或保存/终态前置。
- [ ] [C16a-COUPLED-CONTRACT-23](../work/v1.8.0-c16a-hatches/COUPLED-CONTRACT-DISPOSITION-23.md)：
  Root 完整后继提案连接真实入口、allocation、双 LOAD、早晚保存与终态发布，
  按固定私有源码和原生归档完成独立只读审核，不调用 Claude。
  原稿两项 Medium/一项 Low 保留；完整修订经新审核确认文档歧义已解决，
  但不视为实际机制运行或前置通过。两个原始分配前置保持开放。
  静态事实明确磁盘 FULL 事件仍传入 LevelChunk；磁盘 Proto 晋升与生成都可能
  标记 isNewChunk，构造时的空观察不能代替真实来源衔接。
  结果取得/预算、真实 Proto/生成 origin 与最终 writer 绑定仍待证明；
  两项 Medium、O1/O2/O3 和全部 Gate 不关闭，不冻结或分配物理接入源码。
- [x] C16a-07b：全部电机等级的机器形成验证（W41，`c954a329`：六台带电机格的机器各用四个等级成形，铜线圈在电机格处被拒绝）。
- [x] C16b：电弧炉、车床、切割机等机器家族；共享依赖先完成。（W01 `ab5d9808`、W05；证据 `docs/work/v1.8.0-c16b-machines/VERIFICATION.md`）
- [x] C16c：结晶器、化学反应器、激光蚀刻机、离心机等。（W10 `7324a7dd`；化学反应器两项特殊配方见 W32；证据 `docs/work/v1.8.0-c16c-machines/VERIFICATION.md`）
- [~] C16d：钢的初始来源、组件/controller/hatch 获取、配方图和进阶平衡。（W15 `f5038f2f`、W19 `3d499253` 已交付；追踪电路、移除 Tau Ceti 后复跑与再平衡未完成）
  - [ ] C16d-ACQUISITION-01：碳砖和用户界面普通获取叶；已审核获取契约，
    独立 `codex/v1.8.0-component-acquisition` 候选已完成
    [本地功能资格与独立结果审核](../work/v1.8.0-c16d-components-graph/ACQUISITION-QUALIFICATION-02.md)，
    被测源码 `8fe5a0ec` 已在所有者确认 HEAD 使用边界后快进合入并正常推送 Main；
    托管回归 `38107189300` 的元数据已为 completed/success；原始 Linux 计数和日志资格
    尚未复核，完整内容资格未完成，较早的运行中观察保留在证据包。
    首次原生/对账失败和严格校验超时保留；后继夹具清理不扩大预期日志规则。
    只新增两个普通 Item、真实合成、碳标签、解锁和原创展示，不改现有电路，
    不关闭整份图、机器、物理 hatch、台账或任何 Gate。
  - [~] [C16d-IO-BOARD-03](../work/v1.8.0-c16d-components-graph/IO-BOARD-QUALIFICATION-03.md)：
    物品 IO 电路板的工作台/精密装配两种生产方式、普通 Item、解锁和原创展示已提交，
    最终精确源码 `50d4a3ea` 完成本地功能资格、独立允许范围内的结果核验及 Main 本地快进。
    原 `fd88` 原生断言通过但对账失败，配置监视器重复表异常和未预期 WARN 保留为失败。
    后继测试夹具使用已有内存开关并在批次后释放，不改原断言、时间或日志规则；
    审核中的一次越出指定命令引擎的 rg 搜索 Low 保留，不作为资格依据或完整独立复跑。
    记录提交和 Main 远程推送另行关联，不把文档后继当作新增 JVM 运行。
    NEW 人工审核、钢初始来源、真实玩家获取/完整图、重启/客户端与全部 Gate 仍开放，
    不改已有电路替代配方，不标记台账交付。
  - [~] [C16d-LIQUID-IO-BOARD-04](../work/v1.8.0-c16d-components-graph/LIQUID-IO-BOARD-QUALIFICATION-04.md)：
    流体 IO 电路板的普通 Item、工作台/精密装配生产、解锁与原创展示已提交；
    精确源码 `0dc14e4f` 已完成功能回归和独立源码、生成资源、原始结果审核，
    源码分支正常推送，Main 本地源码快进已核对原状态与所有者哈希。
    首次生成对账缺少语言文件仍失败，清理被执行前拒绝且未重试；
    相同作者提交的新检出产生完整资源，最终两次生成是缓存幂等/字节一致检查。
    原日志规则、断言、时间和机器接口不变，不作为独立 JVM 复跑或 Gate 批准。
    NEW 人工审核、初始钢、真实玩家/完整图、物理 hatch、重启/V1/V2 仍开放；
    记录提交、最终封存和 Main 远程推送另行观察，不标记整份 C16d 或台账交付。
  - [~] [C16d-CONTROL-BOARD-05](../work/v1.8.0-c16d-components-graph/CONTROL-BOARD-QUALIFICATION-05.md)：
    控制电路板的普通 Item、工作台/精密装配两种原始生产方式、解锁和 NEW 展示已提交；
    精确源码 `c2934b83` 已完成完整功能回归与独立源码、生成文件、原始结果审核。
    源码分支正常推送，Main 本地源码快进；记录后继、最终远程状态和封存另行关联。
    不改已有电路、机器接口、断言、时间或日志规则。CRLF 警告摘要遗漏已独立核对更正，
    原 JSON 与审核者探针失败保留。NEW 人工审核、钢初始来源、真实玩家/完整图、
    物理 hatch、重启/V1/V2、当前 strict 与原始 Linux 资格仍开放，不标记台账或 Gate。
  - [~] [C16d-CIRCUIT-PLATES-06](../work/v1.8.0-c16d-components-graph/CIRCUIT-PLATES-QUALIFICATION-06.md)：
    基础/高级电路板的普通 Item、原始精密装配生产与 NEW 展示已提交；
    精确源码 `b3595a73` 已完成功能回归及独立源码、资源、原始结果核验，
    源码分支正常推送、Main 本地源码快进。原结果审核的读取预算/最终复哈希缺口
    原样保留，另一个新范围审核已复哈希全部 28 个选定文件，不追认原程序合规。
    不修改占位电路或钢来源，不增加异常豁免。C16c 蚀刻机的两种第二生产方式、
    初始钢、完整玩家获取图、物理 hatch、重启、NEW 人工审核与所有 Gate 仍开放；
    最终记录、远程 refs 与封存另记，不标记整份 C16d 或台账交付。
    控制板记录后继 `d6cdb6d8` 的托管回归已于 2026-10-11T09:00:31.846571Z
    观察为 completed/success；这是元数据，不替代原始 Linux 日志资格。
  - [x] C16d-FORWARD-15：status: verified，仅测试侧数学源码/单测。Root 在不同代理限定审核后
    [采纳测试侧纯可达性接口](../work/v1.8.0-c16d-forward-reachability/ADOPTION-01.md)。
    仅两个新增算法/测试文件；[源码任务16](../work/v1.8.0-claude-cli-coordination/DISPATCH-16.md)
    已实际返回，三文件原字节提交、推送至 `00749afa`，经独立源码审核后
    [合入并正常推送](../work/v1.8.0-c16d-forward-reachability/SOURCE-INTEGRATION-19.md)至 `3815db7d`。
    原 Gradle 配置阶段停止和诊断偏差保留；另行事前授权的直接 javac/Jupiter
    实际执行 17 项单测，零失败、错误或跳过。清理被执行前拒绝，61,868 B 类文件仍保留，未重试。
    完整 src/Gradle 输入等同于 Root 被测候选 `e91ddc16`；该批 2,179 项单测通过，
    但有一项 required 气闸失败。独立纯 Java 成功不解决配置、原生或整版 Gate。
    提取器、上下文、循环诊断、
    真实配方覆盖和整份图契约均未完成，不改变 C16d 台账状态。

已确认 controller 统一保存资源、流体 hatch 破坏后保留库存；带电插口在物品中
保留 FE。无法守恒的带电操作拒绝，受支持零电量沿用原版。技术库存审核已完成，
不替代未实现的服务端拦截、保存或 native 验证。

### C17 推进与站点设备 `[~]`

> **实施与证据现状（2026-10-30）**：W11b3 的装载器、绑定与关闭准入的实现已合入，W153 的完整连接器与监控站（`8dee8680`）及 W155 的租约历史修正（`ed1c29fe0`）已合入。N3-A、W151 的 W98-R1 修复（`8cc3a0ed1`）、W150 的 N3-B1/I7（`ef5d60c24`）、W152 系列的 N3-B2 和 W164 的 N3-B3/I6（`45a423a2c`）均已合入；N3-B4/W198（复审于 `ca25c912e`）已于 `be0570136` 合入，不把旧夹具 JAR 当作后续集成源码的证据。卫星舱 W27d1 至 W27d4 已合入，W27e 仍等待所有者对中性来源、乘客离舱与每所有者上限的决定及同一固定 JAR 的集成证据。燃料、各货物种类与卫星舱的新准入分别保持关闭。准入前仍缺 N3-C/W204 的 N2 拒绝及命名着陆台切断、B3-S6 的真实装载器代表用例，以及 W90 的冷目的地、跨区块边界和最大边距就绪/成本实测与预热进程重启。W176（`7c9e5f7e9`）已执行九行 B3-D S1，六行通过、三行历史 JAR 降级失败；完整 S1 活动与降级风险处置仍未完成。所有者于 2026-10-26 接受的是指定燃料残余项，不是签名逐流体核算已实现或所有风险已接受；核算前置条件仍须核对适用范围。R-040 接近容量上限时的完成延迟、参考节点负载、联合四小时 soak 和真实 V1/V2 证据仍开放。合入记录见[任务队列](../work/v1.8.0-root-queue/QUEUE.md)，风险范围见[风险登记](../11-RISK-REGISTER.md)。v1.8 仍为 `IN_PROGRESS`，没有获批的 Required Gate；台账交付标记由 Root 按证据处理。

**历史检查点（2026-10-17，原文保留）**：以下“当前状态”只指该日；其中尚待实现和待验证的说法不再作为今天的待办，以前段的合入与证据范围为准。

> **当前状态（2026-10-17，Root 对账）**：C17a 推进（W02）、C17b 站点控制/着陆台/力场/通知（W07、W13、W24、W04、W22）、C17c 太阳能阵列与信标（W17、W18、W26）已交付；装载器、监控站、连接器（ADR-065 第 4 节）与卫星舱（第 8 节）未完成，依赖 D3-A 托管链（核心 W11b1 与火箭集成 W11b2 的结算、普通对账与受管飞行已合入，`eff6eff3`，准入仍关闭；W90a 与 W90b（受管就绪与目的地预热）、第 1 部分的 N2 与 P1-F3（W91）和 P1-F8（W92）已合入；W83b（到达占地就绪）已合入；准入前还需 W11b3、P1-N3 的修复与其余 N2 切断（W91K 的切断发现 P1-N3）以及 W90 冷目的地成本的实测，风险见 R-035）。下面的 C17 契约前置条目已由 W02、W07 直接按已接受的 ADR 实现所取代。逐行处置见 [W30 第 1 节](../work/v1.8.0-root-queue/records/W30-STATUS-PROPOSAL.md)，批次证据见 `docs/work/v1.8.0-c17a-propulsion/`、`v1.8.0-c17b-station/`、`v1.8.0-c17c-solar-beacon/`。

真实燃料/氧化剂推进、站点连续旋转与逻辑高度、力场已有合入实现；燃料及货物装卸器
已有关闭生产准入的实现，W153 的完整连接器与监控站已合入（`8dee8680`），
卫星舱 W27d1 至 W27d4 的事务切片也已合入，W27d4 的合入提交为 `0cd4f1195`。
这些交付不等于装卸器或卫星舱准入开放；剩余事项是指定的原生与集成证据、风险处置、
W27e 的所有者决定和真实客户端验收，详见[任务队列](../work/v1.8.0-root-queue/QUEUE.md)。
灯与单台太阳能的自动测试和限定夹具记录见下文；尚缺的原生专服、整机恢复、重启和
真实客户端证据仍须分别补齐，不因这些实现已合入而视为通过。
[单台太阳能任务](../work/v1.8.0-c17c-solar-generator/TASK.md) 与原创来源预登记
已独立审核、提交并推送；精确 Space 缓存谓词和两阶段已安装对象校验已选定。
18 个源码/记录、12 项中央绑定及 20 项资源已完成独立实际审核，并由 Root
分别提交和非强制推送；[源码检查点](../work/v1.8.0-c17c-solar-generator/SOURCE-INTEGRATION-01.md)
记录固定已发布提交的定向编译和 36 项 JUnit 通过。独立开发复跑另有 21 项太阳能
和 15 项配置检查通过。历史太阳能地表环境失败保留在 RESULT-09。
仅修正自有测试夹具的天空前提，
不修改生产判定或 40-tick 上限；[夹具源码](../work/v1.8.0-c17c-solar-surface-fixture/SOURCE-INTEGRATION-01.md)
已独立审核、提交并推送至 `e0c601e4`，一次缓存 javac 通过。
该精确源码的[完整回归](../work/v1.8.0-ci/RESULT-10.md)已结束并经 Root 原始字节审核，
保留为历史失败批次；最新 Tau 观察源码批次见下文。
太阳能地表测试不再失败，不证明历史独特原因、整机恢复或真实客户端验收。
原生/重启、视觉、台账及整个 C17c 依赖仍开放。
用户的保存选择仅覆盖太阳能数据，R-021 仍开放。
- [~] [C17-TAU-OBSERVATION-02](../work/v1.8.0-tau-observation/ADOPTION-01.md)：
  限定诊断任务已采纳并发布；[一文件源码](../work/v1.8.0-tau-observation/SOURCE-INTEGRATION-01.md)
  经独立静态审核后已合并、推送至 `c6d60282`。保持原延时、全部断言和另外两项
  地面测试；不是生产修复。新精确源码[完整回归](../work/v1.8.0-ci/RESULT-11.md)
  已经 Root 原始字节审核，仍为 FAILED。PRE/POST 均为 PREPARED/source TRANSIT、
  destination UNASSIGNED 与未就绪实体标记，不能推断唯一原因。
[普通空间站灯](../work/v1.8.0-c17b-station-light/TASK.md) 的限定契约与原创资产
预登记、源码、中央注册和原创资源均已独立审核、提交并推送。8 个 JUnit 实际
通过，重复 Forge DataGen 与已提交资源一致。前序灯批次的两项 required 失败
保留为历史；限定夹具修订已独立审核、提交并推送，最新完整复跑没有灯失败
标题，但整批仍失败；完整 native/
客户端/台账交付仍开放。
[轨道模型资格审核](../work/v1.8.0-c17-contract/ORBITAL-PHASE-ELIGIBILITY-DISPOSITION-01.md)
有一项 Medium：精确 D2-A checked-transition/shared-wire 前置接受未被所列证据证明。
模型提案未采用、未授权源码；[完整前置状态](../work/v1.8.0-c17-contract/SHARED-PREREQUISITES-STATUS-01.md)
已记录开放提案的独立审核。完整 typed 候选独立提案审核无新增 C/H/M/L，
T1–T7 仍是实质性冻结前置项。[推进数值审核](../work/v1.8.0-c17-contract/NUMERIC-REVIEW-DISPOSITION-01.md)
原有一项 Low：已排除的历史算法说明漏写第二次 binary32 舍入；另版成对文字
修订已完成独立审核，仅解决提案文本。22 项原独立有限控制通过。
维护者已在异步回复中选择“采用建议规则：binary64 舍入＋按支持比例节省（推荐）”；
[决定记录](../work/v1.8.0-c17-contract/NUMERIC-OWNER-DECISION-01.md)仅关闭所询问的
数值选择。[C17a-NUM-01 私有计算任务](../work/v1.8.0-c17-contract/NUMERIC-PRIVATE-TASK-01.md)
经不同代理契约审核后，Root 限定采纳未调用计算器的表示、算术域和错误规则；
[源码验证](../work/v1.8.0-c17-contract/NUMERIC-SOURCE-VERIFICATION-01.md)：两文件已在
`9b50488aa987fa47b0683a57ce8fec93f29c0e5c` 提交并非强制推送，独立源码审核无未解决
C/H/M/L；独立已提交 A0 与 Root 固定提交复跑各23/23、零失败/中止/跳过/容器失败。
临时 class/home 已清理，完整集成检查未运行；精确源码已在
[私有源码检查点](../work/v1.8.0-c17-contract/PRIVATE-INTEGRATION-CHECKPOINT-01.md)引入开发分支，完整集成验证与交付仍待完成。
完整适用性、阶段及 schema 的技术接受仍待完成。
完整原生资源 frame 的独立提案审核已完成，无 C/H/M/L；26 项有限控制及 15 项
源码控制通过，Root 校验 50 项审核载荷 /348,435 字节 /51 项校验和。私有 NC1
检查/编码、完整 typed 哈希与运行时 codec 的前置条件分别记录。
`C17a-NC1-01` 的独立私有契约与任务审核完成，限定范围内无未解决 C/H/M/L；
Root 分别校验 55 项审核载荷 /341,877 字节 /56 项校验和及 25 /209,006 字节 /26。
[狭义采纳记录](../work/v1.8.0-c17-contract/NC1-PRIVATE-ADOPTION-01.md)仅接受两个
未调用的计算/测试文件契约，已以 `3fd5df73` 提交并非强制推送。
[独立源码任务](../work/v1.8.0-c17-contract/NC1-SOURCE-ASSIGNMENT-01.md)已分配，隔离
worktree 以该提交为基础，只新增两个 Java 文件。现有修订
`451bddb6450819e1438f516989b68239529ac44a` 已在任务分支提交并非强制推送。
[源码验证记录](../work/v1.8.0-c17-contract/NC1-SOURCE-VERIFICATION-02.md)保留原4264
的 Medium 与六项 NPE 失败；修订在三种公开 null-backed 数组固定拒绝范围内
完成独立审核，无未解决 C/H/M/L。独立已提交 A0 和 Root 固定提交复跑各23/23，
0失败/中止/跳过/容器失败；原样诊断六项观察、零违规。Root 校验68审核载荷
/286,077字节/69校验项。精确更正源码已在同一私有源码检查点引入开发分支；
完整适用集成检查和交付仍未完成。
新外部执行器的原两项 Medium 与失败记录保留；另版 a003 的独立更正审核完成，
Root 读全文并核对原93 /219,545 字节 /94 和更正141 /394,259 字节 /142。
Root 工具资格采纳与后续单类开发/审核执行授权分别记录，不扩大到运行时。
完整 typed 哈希、运行时 codec 和保存契约未采用。
完整 typed O3 的独立审核完成。原 Low 将已确认提交但内存发布失败的处理
误写成维护者问题的原话；[独立审核的版本化文字更正](../work/v1.8.0-c17-contract/O3-ATTRIBUTION-DISPOSITION-01.md)
已仅在替换文本中解决该归属问题，原证据不改动。该处理仍是待采用的技术扩展；
共同契约、技术策略采纳及保存实现仍开放。
C17b candidate03 的独立审核已解决旧版 Medium
零值预算和 Low 字节等价说明问题，仅关闭提案文本问题；O1–O7 和完整 typed
火箭契约仍未冻结，不能以 A0 标签放行。

### C18 生命支持、研究与呈现 `[~]`

> **当前状态（2026-10-14，Root 对账）**：章节标记改为 `[~]`。C18a 大部分设备（W14、W25）、C18b 全部装备含激光枪（W03、W06、W20）、C18c 天文台与处理器（W21b、W21c）及 17 个进度中的 15 个（W12、W15）、C18d HUD/声音/客户端设置（W16）已交付。C18a 的火把与点火器（W33）、非玩家大气效果与真空伤害（W34）、重力缩放摔落伤害（W38）、水下呼吸（W39）、空间安全返回（W40）、C18d 黑洞天空客户端渲染（W43）已于 2026-10-14 合入；化学反应器两项特殊配方已由 W32 合入（`58ca2269`）。C18d 电梯舱效果（W46）、C18c 两个世界首次进度（W44I 至 W44K，`90d0714d`，风险 R-037；剩余原生切割行由 W44L 补齐）已合入。C18a 睡眠准入与行星重生选项（W37 至 W37J，`4f9e6597`，风险 R-036）已合入；W37b（`0e6b8984`）把离星维度类型改为 `natural=true` 并实现 D1 结果 3（离星床保留已有重生点），`sleepEvent` 台账行已交付。未完成：气体充能台（等待所有者对 ADR-066 D4 的决定）、声音的人工试听（所有者；W45 已合并声音命名空间）和 154 项 REVIEW 资产的逐项结案：W47 审计已合入（AUDIT-01），导入工具 W48、类 D 的 NEW 美术 W49、K6 物品图标 W52 已合入；K1 至 K5 等待上游来源发现（所有者），X1 排除等待 ADR-062 修订。生成美术筛查由 W53 修复后全部 CLEAR。W42 已合入机器加工声音的生产者；`machine_large` 的唯一旧来源（大气改造器）不存在，因此没有生产者。预交接的 C18a-SLEEP-01 等条目的处置见 [W30 第 1 节](../work/v1.8.0-root-queue/records/W30-STATUS-PROPOSAL.md) 第 3 节。批次证据见 `docs/work/v1.8.0-c18a-life-support/`、`v1.8.0-c18b-equipment/`、`v1.8.0-c18c-research/`、`v1.8.0-c18d-presentation/`。

契约有条件接受；辅助氧气储量、有限节省、装备工具、独立地面勘测、首次事件、
科技树、声音/模型/GUI 等仍须实现。D4 未证明，不推断接受。

- [~] [C18b-JACKHAMMER-01](../work/v1.8.0-c18b-jackhammer/TASK-01.md)：status: implemented-unverified。
  原生单方块钻锤、钛棒修理、配置禁用和配方/原创开发资源已完成独立静态契约审核，
  [受限采纳](../work/v1.8.0-c18b-jackhammer/ADOPTION-01.md)后由 Root 在独立分支编写并提交；
  [源码资格记录](../work/v1.8.0-c18b-jackhammer/SOURCE-STATUS-01.md)保留原始失败；Root 与独立修订源码
  的构建、数据生成及原生测试已通过，Root 的两次专服原生库存延续已由独立记录审计核实。
  [完整源码报告](../work/v1.8.0-c18b-jackhammer/CORRECTED-REVIEW-STATUS-04.md)与独立通知更正已封存，
  [开发源码已合入并正常推送](../work/v1.8.0-c18b-jackhammer/SOURCE-INTEGRATION-01.md)至 `80bbf16d`；
  合并源码与被测提交相同，不声称在合并 SHA 上重跑。严格校验仍超时、真实客户端和完整工具未验收。
  钛初始来源仍依赖未完成的 C16b 电弧炉，不以创造给予材料替代生存获取。
  - [x] [禁用钻锤的原生 START 服务端反馈修复](../work/v1.8.0-c18b-jackhammer/START-FEEDBACK-VALIDATION-01.md)：
    候选 `d95aa9b5` 经独立实际源码与原始结果审核，已按被测完整树合入并正常推送。
    构建、单独 2202 项测试、DataGen 空 diff、607 项原生与原日志对账通过；
    18 项钻锤批次含新增五项源码断言，原始成功日志没有逐方法名称或独立包值回执。
    仅服务端反馈开发范围已验证；真实客户端、COMMON 提示同步、完整工具和生存来源仍开放。
    严格校验仍在 180 秒超时且已记录链接阶段 failed=1，保留 P1 验证阻塞；2527 ms 卡顿未豁免性能。
    新自有 6351 项运行输出已按单次合规清理，原世界与旧拒绝输出未动；托管新运行 38084795112
    在 GameTest/对账共同步骤失败，仅有官方状态，原始日志下载 403，原因与计数待核对。
    不复制本地数字为 Linux 证据，不关闭原 hosted CME、完整 Python 或 G0–G9。

- [ ] C18a-SLEEP-01：status: in-progress，仅契约、资格研究与集成测试源码。
  可观察目标是玩家在服务端确认有空气的外星房间中真正睡眠；
  用户已选择[这个目标](../work/v1.8.0-c18a-sleep/OWNER-DECISION-01.md)，条件是实施前另行冻结并审核
  维度、出生点和时间行为；[只读契约提案](../work/v1.8.0-c18a-sleep/RESEARCH-STATUS-01.md)已封存，
  [独立审核](../work/v1.8.0-c18a-sleep/CONTRACT-REVIEW-STATUS-01.md)提出床占用导致空气失效、
  Space 上下文两项 Medium；[出生点原因研究](../work/v1.8.0-c18a-sleep/SPAWN-RESEARCH-STATUS-02.md)
  的公开无状态候选尚未通过运行时与失败策略验证；
  [大气适配研究](../work/v1.8.0-c18a-sleep/AIR-RESEARCH-STATUS-02.md)已封存，
  区分注册床的交互前失效与占用/邻门通知，尚未建立安全的中性更新识别。
  两份候选的[独立只读审核](../work/v1.8.0-c18a-sleep/BOUNDARY-REVIEW-STATUS-03.md)已封存，
  新增 R1 回调参数/继承接收者资格细节，仍未授权运行时资格夹具或生产实现。
  用户已[接受原生维度连带行为](../work/v1.8.0-c18a-sleep/OWNER-DECISION-03.md)，
  [D1 约定结果已冻结并完成独立审核](../work/v1.8.0-c18a-sleep/D1-OUTCOME-FREEZE-33.md)；不跳过地球夜晚、不改已有出生点。
  用户的[实际答复 05](../work/v1.8.0-c18a-sleep/OWNER-DECISION-05.md)允许供氧且密闭的站外房间；
  站内逐点校验 VISIT、注册表不可用时拒绝，漂流/安全返回规则不变。
  仍依赖 M1、M2、B1/R1 和 D1 实施资格；原 S01-S21/R01-R02 及新增资格矩阵均未执行。
  不做出生点迁移、全局跳夜或直接躺下的显示替代；尚未改动策略或分配睡眠实现源码。
  - [ ] C18a-SLEEP-B1-OBS01：status: implemented-unverified，仅默认关闭的测试源码。
    [测试专用观测提案](../work/v1.8.0-c18a-sleep/PROPOSED-OBSERVATION-01.md)仅观察主世界
    原生 Java 调用；嵌入连接不是真实 TCP 客户端。
    [独立提案审核](../work/v1.8.0-c18a-sleep/OBSERVATION-REVIEW-STATUS-04.md)已完成，
    [二十项首阶段源码分配](../work/v1.8.0-c18a-sleep/OBSERVATION-ASSIGNMENT-05.md)仅允许隔离测试适配类与编译，
    [修订源码与资格记录](../work/v1.8.0-c18a-sleep/SOURCE-REVIEW-STATUS-08.md)保留原有候选与两个 Medium，
    并记录 5b451320 的实际修正、完整独立源码审核及双方分别执行的短开发回归。
    [最终源码与实际资格32](../work/v1.8.0-c18a-sleep/NESTED-QUALIFICATION-32.md)已合入并推送至 ce64a8eb，
    与被测 d57 的完整 src 和构建输入相同，不声称合并 SHA 重跑。
    守卫/边界 GameTest 在全部594项必需测试中通过；严格校验、日志和旧独立清理问题仍开放。
    二十项控制台观察尚未执行，生产行为未改变。
    [任务 16/17 的完整审核与处置](../work/v1.8.0-c18a-sleep/DRIVER-REVIEW-STATUS-18.md)已完成：
    两项 Medium、一项 Low 契约问题仍开放，另有嵌套接收者预检与整份 trace 节点预算前置项。
    修订驱动契约仍为 PROPOSED；原生 raw stdout 路由及 SpawnDimension 类型已静态核对，不代表实际捕获或磁盘通过。
    驱动、解析器和有限原生执行仍须分别冻结、审核和分配。
    验证需真实命令、原生字段/帧记录及完整独立审核；不关闭 B1 或改动生产睡眠策略。
    记录审核另有十五处既存历史日志链接指向未入库 ZIP；本地文件不接管，不声称整个日志可从 Git 复现。
    - [ ] C18a-SLEEP-CHAT19：status: implemented-unverified。
      [最终 d57 修正与完整独立审核](../work/v1.8.0-c18a-sleep/NESTED-BOUNDARY-STATUS-27.md)已封存，
      历史接收者问题已在源码修正，作者三次与审核者两次编译通过；这些源码审核任务仅编译六个新增测试。
      新的固定提交回归 28 已封存并由 Root 核对：build/test 各 2192 项 JUnit、两次 DataGen、594 项 GameTest 通过。
      已集成测试源码，未借用旧 5b 的结果；二十项观察、严格超时和日志问题仍开放。
      两代独立输出清理被策略拒绝并保留，不重试或接管。
    - [ ] C18a-SLEEP-DRIVER20：status: in-progress。提案03及完整独立审核26已封存；
      压缩日志轮转的 Medium 已通过明确拒绝规则在契约层处理，运行时资格仍未证明；
      标识符可达上限的 Low 文案已更正，不改变解析器上限。
      未接受、冻结或授权驱动/解析器执行；OS硬分配、运行权限与
      包含新增证据的实际容量清单仍必需。外部37字节误建文件的一次纠正被策略拒绝，事故未清理。
      [完整独立审核 35 与限定处置 39](../work/v1.8.0-c18a-sleep/NATIVE-LOG-DISPOSITION-39.md)已完成：
      只冻结压缩或不明确轮转的不完整捕获拒绝规则，不解压原生日志；整份驱动未采纳或实现。
      保留固定预算、实际累计容量不满足、日志编码/EOF/文件身份及运行分配等开放项。
      - [x] C18a-SLEEP-LOG-CONTRACT39：status: verified，仅限定拒绝规则及独立静态审核。
        不包括捕获实现、原生执行、错误豁免、运行容量或版本 Gate。
      - [ ] C18a-SLEEP-JSON-CORE37：status: in-progress。有界离线 JSON 的
        [契约与诊断约定已限定冻结](../work/v1.8.0-c18a-sleep/OFFLINE-CORE-CONTRACT-FREEZE-52.md)。
        独立审核 40/49 已完成；Low R01 仅在约定层处理，纯功能源码已集成，完整资源资格尚未完成。
        不处理源码 schema/Gson、帧关联、NBT/日志或原生运行。
        - [x] C18a-SLEEP-JSON-REVIEW40：status: verified，仅候选的独立静态审核与实际证据封存。
          未发现 Critical/High/Medium 契约矛盾，不等于实现、资源资格、原生行为或 Gate 通过。
        - [x] C18a-SLEEP-JSON-DIAGNOSTICS43：status: verified，仅约定冻结及独立静态复审。
          输入、资源与时间上限不变；不代表实际解码、诊断断言或 Gate 通过。
        - [x] C18a-SLEEP-JSON-COUNTER44：status: verified，仅三次本机自身进程查询的测量评估。
          退出后覆盖未由这三次查询证明；R49-01/U01/U02 及完整资源资格仍开放。
        - [x] C18a-SLEEP-JSON-TERMINAL50：status: verified，仅两次作者观察及独立 55 的两次本机正常退出查询。
          [完整限定记录62](../work/v1.8.0-c18a-sleep/FUNCTIONAL-REVIEW-CHECKPOINT-62.md)
          不采用平台辅助实现、不关闭 R49/U 或完整终态/解码器资源资格，不提供 OS 硬分配权限。
        - [ ] C18a-SLEEP-JSON-FUNCTIONAL53：status: implemented-unverified。
          独立工作树候选 fa83657f 已提交推送，作者 32 项、独立 57 的 32+42 项通过。
          两项 Low 由测试后继 a1ea5b35 增补；独立 63 的 33+5 项通过并处理这两项覆盖问题。
          [纯功能集成65](../work/v1.8.0-c18a-sleep/FUNCTIONAL-INTEGRATION-65.md)已正常提交推送至 f7f02cda，
          两文件与后继逐字节一致，Root 33 项与相邻 166 项、另行提交后 33 项通过。
          固定提交集成复核 66 已封存，独立 33+52 项通过，未发现新的实质集成问题。
          仅采用纯功能组件，不接原生驱动、不交付完整资源资格；原只读审计失败和独立更正保留。
          原报告的整叶 4 MiB 更正和作者 oracle 首次哈希晚于测试的限制保留。
        - [ ] C18a-SLEEP-JSON-RESOURCE61：status: in-progress，仅固定 12 类有限资源资格协议准备。
          修订 02 的整叶 4 MiB 约定及独立 64 静态复核已完成；12 类/16 次调用只核对静态算式。
          traced 包含范围的 Medium 仅在约定层由下述明确修订处理；历史采集器 drain 截止的 Low
          与实际运行资格仍开放，未运行资源测试。
          用户已[选择明确双窗口](../work/v1.8.0-c18a-sleep/OWNER-DECISION-07.md)：启动 tracing 至退出前最终采样，
          加原始句柄退出后的原生生命周期峰值；各限 256 MiB，不声称全生命周期 traced。
          [ADR-069 修订](../decisions/ADR-069-V180-OFFLINE-JSON-MEMORY-WINDOWS.md)经完整独立审核后
          [限定采纳](../work/v1.8.0-c18a-sleep/MEMORY-WINDOW-ADOPTION-69.md)，只处理约定窗口，
          尚未采用 counter/helper、实现执行器或运行解码器资源测量；数值预算不变。
      - [x] C18a-SLEEP-LOG-PROVENANCE38：status: verified，仅既有原生日志的独立静态来源审查。
        完整报告/发生记录已封存；五次注入式原生保存失败与二十六次直接事件拒绝分别记录。
        三条配方诊断归因、日志政策和 R-021 验收缺口仍开放；未重跑、抑制、降级或豁免错误。
      - [ ] C18a-SLEEP-LOG-DISPOSITION42：status: in-progress。错误政策、生产保存影响/
        日志预算/恢复决定及缺失的运行时证据仍须分别冻结、审核和分配。
    - [ ] C18a-SLEEP-D1-29：status: in-progress。按用户明确选择单独准备维度/出生点/时间子契约；
      [提案29与完整独立审核31](../work/v1.8.0-c18a-sleep/NESTED-QUALIFICATION-32.md)已封存；
      未发现新的实质契约问题；Root 已按用户明确范围冻结约定结果，十三项 D1 验证未执行。
      不解决 B1/R1/M1/M2、不选 Space 政策、不授权生产实现。
      - [x] C18a-SLEEP-D1-CONTRACT33：status: verified，仅约定结果冻结和独立静态审核。
        [处置33](../work/v1.8.0-c18a-sleep/D1-OUTCOME-FREEZE-33.md)绑定完整提案29、审核31及原始用户决定。
        验证范围不包含资源作者实现、原生运行、旧世界、客户端、完整睡眠或版本 Gate。
    - [x] C18a-SLEEP-M1-FEASIBILITY56：status: verified，仅完整静态研究及独立 60 的限定审核。
      未在已检查公共入口建立完整普通床操作及邻居更新完成凭据，不等于证明所有公共 API 不可能。
      M1 生产机制未实现或授权，不改生产代码、不采用 private instrumentation、不增加预算。
      B1/R1/M1/M2 仍未合格；[Space 站外供氧房间选择](../work/v1.8.0-c18a-sleep/OWNER-DECISION-05.md)
      已由实际用户答复确定，不代表已实现、运行资格或生产授权。
      D1 历史待选语句已补明确取代说明，原封存文本不改。
      49 份睡眠 ZIP 的保守展开加预留为 135375842 字节，仍失败；不是运行准入或预算豁免。

- [~] C18a-THERMITE-01：status: implemented-unverified。
  普通热剂/火把契约第 4 版经独立审核后限定采纳；Claude 四文件源码、Root 中央接入、
  外部标签适配夹具、九项原生测试及原创生成资源已分别提交和正常推送。
  [源码已合入并正常推送](../work/v1.8.0-c18a-thermite/SOURCE-INTEGRATION-09.md)至 `a6675a4e`，
  与独立被测 `230afbf0` 的源码及 Gradle 输入完全相同。实际 clean build 通过
  2,146 项单测；两次 runData 和差异检查通过；540 项 required GameTest 全部通过。
  最终不同代理审核未发现修订引入的缺陷；编译使用缓存，但测试实际执行。
  62 ERROR / 零 FATAL 尚未放行；历史运行偏差和失败证据保留，不追认授权。
  严格仓库校验因既有缺失或不安全的证据链接失败；台账、bootstrap 来源和空白检查通过。
  自有结束 build/run-data 清理被工具策略拒绝，仍待正常允许的清理，不改称已清理。
  两个已释放的干净源码副本已正常移除，不等于清理被拒绝的构建或世界输出。
  生存菜单补测的前序 `f535a130` 已随修订后继合入；其原两项 Low、作者规约偏差和
  前序运行证据保留在实施日志与原封存包，不作为未合入的现状。
  生命周期修订和 Root 错误分支补充的最终 `4fedf295` 独立审核无新增 C/H/M/Low，
  2,146 项单测、542 项原生测试通过，已[合入并推送](../work/v1.8.0-c18a-thermite/SOURCE-INTEGRATION-13.md)
  至 `ead0ece2`；正常缓存清理已实际执行，异常注入和平台全部引用释放未证明。
  Root 对集成提交 `ead0ece2` 实际完成 clean build、2,146 项单测、两次 DataGen/干净差异；
  编译使用缓存，测试实际执行。原生测试仍绑定独立被测、源码等价的 `4fedf295`；
  S1、重启、真实 V1/V2、美术和来源批准及整版 Gate 仍开放。

- [x] [C18a-AIRLOCK-EXPOSURE-01](../work/v1.8.0-c18a-airlock/EXPOSURE-REPAIR-VERIFICATION-01.md)：
  status: verified，仅服务端大气暴露判定修订及四项原生回归。
  已独立审核、提交并正常推送；完整回归现状见下方“当前自动回归与风险”。
  不改变原气闸测试、期限或预算，不证明全部历史偶发失败的唯一原因；
  不关闭整项气闸的打包、重启、真实客户端与交付义务。
- [ ] [C18a-AIRLOCK-01](../work/v1.8.0-c18a-airlock/TASK-01.md)：
  status: implemented-unverified。双半气闸门第二版技术契约经独立复审，无未解决 C/H/M；
  放置接口及 null-to-FAIL 原生顺序已另行核对。Root 按已有有条件授权限定采纳，
  原两项 Medium 和原版证据保留。原创来源与独立工作树写入范围在实现前登记，
  六个新增文件经 Root 提交至 `c263f7d9` 并原样 fast-forward 集成。
  行为、provider 测试、中央接入及资源的独立静态审核均未发现可操作缺陷；
  [集成记录](../work/v1.8.0-c18a-airlock/SOURCE-INTEGRATION-01.md)保留精确关联与限制。
  完整源码与资源已正常推送至 `61ae5001`，精确提交 hosted CI 已启动；自有结束工作树已清理。
  精确提交的十四项新单测及重复原生生成通过；七项原生测试执行但两项失败，
  失败记录保留；两文件夹具修订已经独立审核、提交并正常推送至 `01521d6c`，
  精确提交完整复跑仍失败，不改变断言、期限或预算。有限采样不再列为失败；
  供气仅增诊断，状态为 OPEN、资源仍在，原因未定。
  完整 GameTest、重启或 V1/V2 未交付，不依赖未接受的物理 hatch 接入。
- [ ] [C18a-AIRLOCK-FIXTURE-02](../work/v1.8.0-c18a-airlock/FIXTURE-TIMING-TASK-01.md)：
  status: implemented-unverified。仅做有限的建房与首轮安装/扫描 tick 分离实验；
  六组断言、原期限及预算不变，异步结束、异常及超时清理必须独立审核。
  两文件经独立实际差异审核后，[原字节提交、集成和正常推送](../work/v1.8.0-c18a-airlock/FIXTURE-TIMING-INTEGRATION-01.md)
  至 `22f7d1ca`；独立 126 项源/有限模型和 16 项映射标量检查通过。
  自有结束工作树已正常清理；`22f7d1ca` CI 七项气闸均未列为失败，固定源码在成功前
  执行六组原始供气/撤销/恢复断言和正常清理。[独立原始审核](../work/v1.8.0-ci/RESULT-34.md)已完成且一致；
  无独立 native PASS XML、异常/超时清理或崩服恢复证据，不宣告生产原因或修复。
  后续 `10eb561a` 完整回归再次失败在下半门/phase 1 的首次供气，后续组合未获验证。
- [~] [C18a-AIRLOCK-SUPPLY-DIAG-01](../work/v1.8.0-c18a-airlock/SUPPLY-DIAGNOSTIC-TASK-01.md)：
  status: implemented-unverified。仅在原供气失败分支观察保留扫描结果、有限邻接分类和两半门状态，
  不改变生产服务、原断言、期限、预算或六组顺序。独立实际源码审核完成；
  [四文件原字节提交与正常推送](../work/v1.8.0-c18a-airlock/SUPPLY-DIAGNOSTIC-INTEGRATION-01.md)
  至 `2a59cfac`。自有已结束工作树正常移除，源码与 D 盘薄证据保留；
  精确提交 hosted CI 的构建/单测/重复生成通过，完整 GameTest 失败；
  原供气失败诊断分支已触发，但唯一原因、修复与全部 Gate 仍未证明。
- [~] [气闸当前种子输入补充](../work/v1.8.0-c18a-airlock/SEED-INPUTS-TASK-02.md)：
  status: implemented-unverified。只在旧诊断之后增加有界种子身份、sky/height 原生标量，
  原断言、期限、预算及六组顺序不变。不同代理实际五文件审核与独立静态检查完成后，
  [原字节提交、正常推送和自有工作树移除](../work/v1.8.0-c18a-airlock/SEED-INPUTS-INTEGRATION-02.md)
  已完成；精确源码 b8136f0b 的托管构建/单测/重复生成通过，完整 GameTest 仍失败。
  新当前种子标量分支已触发，不宣告唯一原因、生产修复或 Gate。
- [~] Tau 冷目标调查：生产与夹具独立读证一致，失败停在目标实体就绪前，
  源火箭和 PREPARED 事务仍在。原生静态事实已核对正常 tick 与就绪处理调用关系，
  实际加载 future/inbox 尚未观测，未证明唯一原因或修复；
  原延时、就绪谓词与完整往返测试保留，不据此勾选功能或 Gate。
- [ ] [装载器掉落实测数量诊断](../work/v1.8.0-regression-observation/FUEL-DROP-DIAGNOSTIC-TASK-01.md)：
  status: implemented-unverified。仅给现有失败断言补已查询列表的数量，不新增世界查询、
  过滤实体或更改原守恒断言。独立实际审核无新增问题后，[两文件原字节发布](../work/v1.8.0-regression-observation/FUEL-DROP-DIAGNOSTIC-INTEGRATION-01.md)
  至 `10eb561a`，自有结束工作树已正常清理。[精确源码终态](../work/v1.8.0-ci/RESULT-36.md)
  的构建/单测/两次生成通过，完整 GameTest 失败在 Tau 与气闸；装载器未列为失败，
  未触发数量消息，不能据此声明复现诊断、唯一原因或修复。[独立原始审核](../work/v1.8.0-ci/RESULT-37.md)
  已完成且一致、输入无漂移；仅诊断源码/检查/回归/审核部分已发布。

- [~] [V180-FUEL-DROP-02](../work/v1.8.0-fuel-loader-readiness/TASK-01.md)：
  status: source-qualified-and-integrated。独立只读调查发现掉落查询缺少实体区域就绪前提；
  不能由此证明历史失败的唯一原因或生产丢失。两文件候选 `30ca28ef` 复用既有
  EntitySections，并只给五个掉落/放置测试启用节奏等待；全部六项 20-tick 期限、
  原生操作和原守恒断言不变。[实际源码和完整回归资格记录](../work/v1.8.0-fuel-loader-readiness/SOURCE-INTEGRATION-01.md)
  已完成，正常合并并推送至 `ba680996`；独立 10 场景/22 断言通过，候选原生回归通过。
  首次 CMD 启动语法失败发生在 JVM 启动前，原回执保留，修正包装器另记结果。
  原绝对邻域数量的归因局限、完整原生恢复/玩家验收及版本 Gate 仍开放。

- [ ] [C18d-SKY-01](../work/v1.8.0-c18d-sky-switches/TASK-01.md)：status: implemented-unverified。
  仅实施 ADR-066 已接受的 planet/station 两项 CLIENT 开关。按既有 effects 注册分类，
  关闭后还原对应 fallback hook、云高度与雾处理，不更改原始选择、环境或环境音。
  独立工作树四项适配/测试文件与 Root 三项配置/注册文件互不重叠；
  五个 worker 文件经 Root 提交、原字节 cherry-pick；三项中央绑定也已经独立审核，
  [完整集成](../work/v1.8.0-c18d-sky-switches/SOURCE-INTEGRATION-01.md)保留源码关联。
  完整组合已正常推送至 `cbbb78e1`，[精确提交 CI](../work/v1.8.0-ci/RESULT-30.md)的
  构建、十项适配/配置单测和重复原生生成通过；完整 GameTest 仍失败。
  Root 与[独立原始审核](../work/v1.8.0-ci/RESULT-31.md)一致且输入无漂移。
  自有已结束工作树已正常清理，
  client 实际分发及 V1/V2 未验证。

- [~] [C18d-HUD-ENV-O2-01](../work/v1.8.0-c18d-hud-layout/TASK-01.md)：
  status: implemented-unverified，源码已审核并提交、正常推送至 `f9f2d9d2`，固定提交完整 CI 失败，原始结果已独立核验。
  只覆盖环境/氧气八项 CLIENT 布局设置；
  原契约三个 Medium 已经独立后续审核处理，投影的测试矩阵 Medium 已另行修订；
  [技术采纳记录](../work/v1.8.0-c18d-hud-layout/ADOPTION-01.md)保留原证据及清洁性文字更正。
  [事后交接登记](../work/v1.8.0-c18d-hud-layout/ASSIGNMENT-01.md)绑定 Claude 外部三个新文件；
  [源码检查点](../work/v1.8.0-c18d-hud-layout/SOURCE-INTEGRATION-03.md)记录原 patch 按原字节应用。
  用户转交交互会话报告；未事前登记/隔离工作树和禁止的作者 JVM 检查仍记录，不追认授权。
  [后继技术补记](../work/v1.8.0-c18d-hud-layout/ADOPTION-02.md)关联独立源码审核并明确接受两个边界常量和内部候选入口。
  Root 已补独立候选生成器和现有 HUD/config 绑定；合并后六个源码/测试后像经不同代理审核，
  Root 未提交时的 28 项定向 JUnit 仅作中间检查；不同代理在干净固定提交另跑 28/28 通过。
  固定提交完整 CI 已执行并失败；真实文件重载、Font/pose 客户端、V1/V2 和 Gate 均开放。

- [~] [C18a 生物重力与摔落](../work/v1.8.0-c18a-living-gravity/TASK-01.md)：
  A 的[完整源码](../work/v1.8.0-c18a-living-gravity/SOURCE-INTEGRATION-01.md)已独立审核、
  提交并正常推送至 `1b6071d1`；测试观察 Low 修复后独立复审通过。
  新增七项 controller、三项 config 单测及九项 GameTest。
  原批次的 controller/config 单测通过，但配置总数检查失败，DataGen/GameTest 未执行。
  总数夹具的严格修订经独立审核后已提交、推送至 `8b3fdca9`，新单测与重复 DataGen 通过。
  九项新增原生测试已执行，没有列入终态失败；完整 GameTest 仍因既有 Tau 往返失败。
  完整回归、实际维度转移、自然 tick、打包/客户端和重启资格仍开放；自有已结束 worktree 已清理。
  原生事实已证明载具向乘客传入修改后的参数，但一次缩放的补救与 Medium 未解决，
  B 未分配摔落监听器；两项台账与整版 Gate 不变。

- [~] C18 D1 辅助氧气储量：保留已接受的 API/HUD 2,000 工作缓冲。
  原独立提案审核 (`D:/GitHub/ARCE-Task-Evidence/v1.8.0/c18-oxygen-reserve-proposal-review-20261007/REVIEW-01.md`)
  的两项 Medium 保留为历史；后继独立复审 (`D:/GitHub/ARCE-Task-Evidence/v1.8.0/c18-oxygen-reserve-successor-independent-review-20261007/REVIEW-01.md`)
  已在提案文本中补全元数据/空罐保真和拒绝充气路由规则，无 C/H/M，但有一项 Low：
  回调变化的拒绝承诺大于列明的可观察输入。另立的[可观察见证措辞修订](../work/v1.8.0-c18-contract/OXYGEN-WITNESS-CLARIFICATION-01.md)
  已完成独立复审，无新增 C/H/M/L，Root 仅采纳技术措辞；原 Low 和证据保留为历史。
  四档容量/配置和配对充气仍待已有维护者选择，未授权装备运行时。
  - [x] C18b-RESERVE-15：status: verified，仅未调用的纯计算源码。不同代理审核无 C/H/M/Low 后，Root
    [限定采纳纯计算接口](../work/v1.8.0-c18b-reserve-transition/ADOPTION-01.md)。
    只允许新增未调用的参数化储量转换及测试，不修改 engine、API/HUD 或保存。
    [独立 Claude 源码任务16](../work/v1.8.0-claude-cli-coordination/DISPATCH-16.md) 已返回；
    原字节提交、推送至 `707c389b`，另版仅注释/证据措辞修正至 `78347054`。
    [实际源码审核和定向21 JUnit](../work/v1.8.0-c18b-reserve-transition/SOURCE-INTEGRATION-17.md)
    无 C/H/M/Low、零 F/E/S，精确后像合入并正常推送至 `eb90c643`。
    验证只限 A0 计算；装备原生适配、保存和交付仍未完成，不改变内容台账。
  新工作台的拒存与 R-021 扩展也未接受，不把文本模型检查记作原生交互证明。
- [~] [C18a-SEAL-01](../work/v1.8.0-c18a-seal-detector/ADOPTION-01.md)：
  ADR-067、限定任务与 NEW 来源已独立审核并发布于 `513f2ffb`。
  独立固定 worktree 的十三个新增源码/测试文件及 Root 的六个中央绑定文件和新增资源测试
  已完成独立实际源码静态审核，该范围未发现新增 C/H/M/L。
  [源码与资源](../work/v1.8.0-c18a-seal-detector/SOURCE-INTEGRATION-01.md)已分别提交并正常推送
  至 `9cd5890b`；限定五源码编译和普通 Java 生成成功，六项资源经独立像素/JSON 审核。
  限定本地生成不等于完整物品适配验证；原 tooltip 单测夹具失败保留为历史。
  [限定测试修正](../work/v1.8.0-c18a-seal-detector/SOURCE-UNIT-FIX-01.md)
  经独立实际差异审核后已提交并正常推送至 `33a3156e`；原断言及产品不变。
  新精确回归已有原始结果审核，修正单测通过；完整物品的额外运行时覆盖、
  原生/重启、真实客户端和台账交付仍未完成。
  自建 D 生成目录清理在启动前被策略拒绝，目录保留，未重试或换机制。
  先前未运行的已安装 runtime 规则验证由下面的独立限定证据补充，原局部 catalog 测试不改名。
  完整自动检查、打包原生、真实客户端和台账交付仍开放。
  - [x] [C18a-SEAL-INSTALLED-RUNTIME-02](../work/v1.8.0-c18a-seal-detector/INSTALLED-RUNTIME-VERIFICATION-02.md)：
    两个原生主手/副手用例经实际源码独立审核、双侧禁缓存完整复跑，
    已在 `c554e810` 合入并正常推送。结构化回复检查启动安装的第三方状态规则，
    不改生产、注册或资产。原 Medium 渲染投影证据缺口已修正；
    实施日志准备时序的 Low 偏差保持明确、未豁免。仅此测试切片完成，不交付完整物品。
  - [x] [C18a-SEAL-ADMISSION-03](../work/v1.8.0-c18a-seal-detector/ADMISSION-VERIFICATION-03.md)：
    限定玩家/线程拒绝、局部句柄关闭与查询后的实际持有身份检查。
    准备和修正范围分别在编写前发布；修正源码 `452fd2a0` 经实际独立审核、
    双侧禁缓存完整复跑，在 `b0013161` 合入并正常推送。
    原 Medium 按异常夹具保留契约修正，不宣称自动恢复、不延长预算。
    原独立报告的数据生成计数错误以新更正文件保留，未修改封存证据。
    精确前像的证据记录独立审核完成，无新增限定记录问题；封存包随记录保留。
    审核者清理启动被策略拒绝，未执行删除；未封存临时副本保留，不重试或接手清理。
    仅此测试切片完成，不交付完整物品或批准 Gate。
    不替代已安装生命周期、打包重启或真实客户端证据。

  - [ ] [C18a-SEAL-SPATIAL-04](../work/v1.8.0-c18a-seal-detector/SPATIAL-TASK-04.md)：
    status: in-progress，仅已有服务的真实 Level、selected-cell 和拒绝顺序资格。
    Root 的原候选 fd585a98 已提交推送，固定源码强制构建通过；独立源码审查
    提出距离断言被未加载区块拒绝掩盖的问题。修订范围已在源码更正前登记，
    保留原用例并补已加载的超距目标，不改变生产或原预算。
    后继 `770b3134` 的 Root build/test 各 2192 项 JUnit、两次 DataGen/差异通过；
    [完整原生597项运行失败](../work/v1.8.0-c18a-seal-detector/SPATIAL-VERIFICATION-04.md)，
    Root 唯一失败为既有激光目标注册前改所有者用例，严格校验仍超时。
    独立04已完整读取、验哈希并封存；其 build/test 各 2192 项通过，原生597项
    则失败于挂载方块的世界物品断言，另有 COMMON 重复表 watcher 异常，严格超时。
    两项 Medium 的物品来源/畸形文件生产者仍未证明；不得当作污染或生产缺陷定论。
    Root 清理只部分成功，最终 scratch 启动被策略拒绝，不重试或接手。
    测试源码已在 Main `2f137f99` 集成推送；仅按精确源码和十项构建输入绑定候选运行，
    不声称 Main SHA 复跑。完整物品与 Gate 仍未完成。

  - [ ] [C18a-LASER-OWNER-FIXTURE-05](../work/v1.8.0-c18a-seal-detector/LASER-OWNER-VERIFICATION-05.md)：
    status: in-progress，仅完整回归中注册前改所有者的测试夹具更正。
    一文件范围在编辑前发布；作者释放写入后，Root 完整读取实际源码并提交推送
    `0b02c513`。同一发起调用校验实际未注册状态并执行原命令，保留两个所有者、
    命令结果、目标身份及有界诊断，保持原断言与200 tick，不改生产或配置。
    固定后继 Root 强制构建/测试各2192项、重复 DataGen/差异及全部597必需 GameTest
    通过，命令/注册有精确新所有者回执；62条 ERROR 未豁免，严格180秒超时，
    原 taskkill255 不等于成功终止整树。新临时输出只清理一次，旧拒绝目录不动。
    独立05最终报告已完整读取并封存，859项哈希已复核；构建/测试各2192项及原生597项
    通过，但严格校验也超时、taskkill255 部分失败。两文件测试源码已集成推送至
    [Main `2f137f99`](../work/v1.8.0-c18a-seal-detector/TEST-SOURCE-INTEGRATION-05.md)。
    固定对象独立07已完成实际差异、源码/十项输入和原始回执审核；其四项清单哈希
    已复核，不视为 Main SHA 的构建、校验器、API consumer 或 JAR 复验。
    Root06 以独立更正包说明原缓存位置错误，删除实际 v1.8 缓存和已复制的自有日志；
    旧拒绝目录不动，独立05残留日志/缓存998742字节不接手删除。
    静态诊断03完成：末尾缓冲报告和嵌套 Git 查询无界限为两项 Medium，实际超时阶段
    与原因仍未证明。挂载物品来源、COMMON watcher、日志及全部 Gate 仍开放。

- [ ] 首次事件：source/receipt/ACK 和完整 typed 着陆字段尚未冻结。
  维护者于 2026-10-05 在异步答复中选择“保护首次记录，暂停不确定窗口的旧数据重写（推荐）”。
  仅首次事件相关的不确定窗口暂停旧数据重写，校验重载或修复后恢复；其他动作必须证明一致。
  限定 ADR 修订、风险登记、独立审核和实际恢复验证仍未完成，不据此开放运行时或接受 R-021。
- [x] Task04 其余私有报告字段：status: verified，仅私有单行字段实现。
  独立契约审核无未解决 C/H/M/L；[私有任务](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-TASK-04-REPORT-STAGES.md)
  与[限定处置](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-REVIEW-DISPOSITION-04-REPORT-STAGES.md)
  冻结字段与范围，已在 `6bddc0326247ba79df845bcd8c0c606f447854d2` 提交并推送。
  四个新文件已独立实际源码审核，无新增 C/H/M/L，200 测试及 14 项附加控制通过。
  Root 原样提交、推送 `5582e3c49d548c5c002ef6c7cd45b1296f2f2703`，
  [固定提交复跑](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-PYTHON-VERIFICATION-05-REPORT-STAGES.md)
  35 +40 +52 +39 +34 测试 /0FES，24 个指定输入未改变；新 D 测试夹具已清理。
  独立审核的原清理失败仍保留；另行核验的更正已移除其两个新临时目录。
  作者四份 55,219 字节副本和工作树仍保留：原清理预检定位错误，另版 native 脚本被执行策略拒绝，
  两次均未删除文件；不改执行策略、换 shell 重删或强制退役工作树。
  这不授予文件读取、cohort、ownership、receipt、停服或原生权限，不完成 C18c。

- [ ] 水下生命支持：互斥 LivingTick/Breathe/END 方案已独立技术审核；
  全部已连接存活玩家的同 tick 延后采样待维护者确认。未连接 ServerPlayer
  保留旧立即模式的说明修订尚待定稿；未授权或开始源码实现。

- [~] [C18c-01](../work/v1.8.0-c18c-tutorial-inventory/TASK.md)：六项库存教程成就，
  精确审核源码已提交、推送；前序限定自动回归与实际库存监听已有记录，
  打包原生重启和台账交付仍开放。前序 Source27 通过保留为历史；最新回归失败见下文。
  旧离线文件所有权及构造/join 资格问题保留历史证据。
  [第三版独立复审](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-REVIEW-DISPOSITION-03.md)
  有两项 Medium：原生启动重写配置哈希、重启重复强制加载命令拒绝。
  两项冲突的[第四版限定处置](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-REVIEW-DISPOSITION-04.md)
  经独立审核无 C/H/M/L，契约已在 `d04a116e` 提交并推送；旧第三版仍未接受。
  [phase01 精确源码](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-SOURCE-REVIEW-DISPOSITION-04-PHASE01.md)
  已独立审核无 C/H/M/L，四文件原样提交推送 `d0f9cbde`；Root
  [已提交 Python 回归](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-PYTHON-VERIFICATION-01.md)
  旧 phase01 检查通过并获限定独立结果复核，CLI2 仍明确拒绝完整驱动。工具/原失败保留，119 成员薄包已核验。
  其余文件角色/live 读取、JSON/NBT/transport/Java、适用干净主机和原生执行仍待验证。
  [phase02a 只读文件契约](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-REVIEW-DISPOSITION-04-PHASE02A.md)
  已按独立0 C/H/M/L限定接受，61成员证据核验；仅四新private路径、静止副本有界properties读取。
  契约已提交并推送 `b6299c86`，四文件隔离实现经独立实际源码审核无 C/H/M/L，
  Root 原样提交推送 `254af9e4` 并完成固定提交 34 + 39 方法 /0FES；
  [限定采用](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-SOURCE-REVIEW-DISPOSITION-04-PHASE02A.md)
  仅为静止副本的私有 properties 读取，不赋予 live、ownership、JSON/NBT、receipt 或 native 权限。
  Root 新夹具已清理 99,375 字节；首次清理预检失败和修订记录分别保留。
  [纯 JSON 任务](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-TASK-04-JSON.md)
  已独立审核无未解决 C/H/M/L 并冻结，契约提交推送为 `e091f1b0`。
  四文件源码经独立审核无新增 C/H/M/L，125 测试及 14 项独立控制通过；
  Root 原样提交推送 `7affd485`，固定提交复跑 52 + 39 + 34 测试 /0FES。
  [限定源码采用](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-SOURCE-REVIEW-DISPOSITION-04-JSON.md)
  与[实际结果](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-PYTHON-VERIFICATION-03-JSON.md)
  仅证明私有纯字节解析；不授予文件/live/native 权限。Root 新夹具已清理
  99,375 字节和六个别名；其他字段、JSON 读取、NBT 和完整驱动仍未实现。
  - [x] [终态报告字段](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-SOURCE-REVIEW-DISPOSITION-04-REPORT-TERMINALS.md)：
    私有 READY_FOR_STOP/FAILED 四新文件已独立审核无新增 C/H/M/L；
    Root 原样提交推送 `3c5f20dc`，固定提交复跑 40 + 52 + 39 + 34 测试 /0FES。
    [实际结果](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-PYTHON-VERIFICATION-04-REPORT-TERMINALS.md)
    仅验证私有字段叶；Root 新 D 夹具已清理 99,375 字节和六个别名。
    只观察字段形状，不授予完成、停服、receipt 或 native 权限。
    [临时副本清理](../work/v1.8.0-c18c-tutorial-inventory/NATIVE-TEMP-CLEANUP-04-REPORT-TERMINALS.md)
    已删除作者四份源副本并正常非强制移除干净工作树；首次统计预检失败保留，旧拒删欠项不变。
- [~] [C18a-01](../work/v1.8.0-c18a-atmosphere-analyzer/TASK.md)：单项手持大气分析仪的
  只读契约经独立审核无 C/H/M/L，并按既有授权限定接受；原创资源已登记，
  精确源码及八项中央集成已独立审核，真实独立 19 单测通过。Root 已集成，
  中间检查后已提交并推送；原完整 GameTest 的四项分析仪失败保留在历史证据中。
  [单 GT 精确修复](../work/v1.8.0-c18a-atmosphere-analyzer/FIX-REVIEW-DISPOSITION-01.md)
  已独立复核无新增 C/H/M/L；真实独立 477 GT 和另行禁用缓存的 19 JUnit 通过。
  Root 已提交并推送三个原样后像，新 Source27 完整回归通过；原失败、断言和预算不改写。
  打包原生使用/重启、真实客户端与台账交付仍开放，其他生命支持持久事务不在此项范围。

### C19 矩阵、审核与交付 `[ ]`

> **当前状态（2026-10-15，Root）**：内容台账 19 个单位仍为 PLANNED（`--require-accepted` 通过；逐批次数见 `CURRENT_VERSION.md`）。治理工作流的完整 Python 套件已通过（W49F 后的运行 38616170516）。W58 审计见 `records/W58.md`；验证器链与 `d605be33` 已合入（C19-A，`9677edb2`、`6bde40e0`），`a8dcd5f7`、`82f82b1f`、`7f8c9203`、`d7f4e69b` 作为被托管运行取代而不合入。此后 W60（可移植证据链接）、W61（更正文件与 R32-03）与 W52F（v1.8 导入根）已合入，托管治理运行 38671573901 在 `0e368a10` 首次全程通过（完整 Python 套件、上游与原版检查、美术筛查和严格验证器）。未完成：证据引用修复、`PORTING_MATRIX`、ADR-068/070/071 决定、R32-03、台账 `--closure`、154 个 REVIEW 资产的逐项结案，以及最终统一活动中的 S1、V1、V2。见 [W30 第 1 节](../work/v1.8.0-root-queue/records/W30-STATUS-PROPOSAL.md) 第 5 节。

- [x] [C19-INVENTORY-TEST-11](../work/v1.8.0-c19-strict-validator/INVENTORY-TEST-TASK-11.md)
  的限定测试源码：一文件修正已提交、独立审核、集成并推送至 Main `ffadaca3`。
  [检查点](../work/v1.8.0-c19-strict-validator/INVENTORY-CHECKPOINT-11.md)记录固定候选
  Root 17/148、独立 17/148/18 方法通过；保留历史非空输入及负向/分发断言。
  不改变生产白名单、来源判定或原 180 秒预算。完整 Python/strict 仍超时，C19 未完成。
- [x] R11-OPS01：独立清理 launcher 未启动，exit 125，零删除/重试；四份缓存
  535508 bytes 和十个自有临时目录保留。源码审核不等于操作任务全部接受，Root 不接管。
  2026-10-15 Root（C19-E，W58 归类 C）按操作历史关闭：无代码可合入，残留只在本机，不影响产品。
- [x] R14-OPS01（Medium）：Root12 清理只检查目标/后代及三个自有根至卷根，
  未单独检查嵌套 .cache 的每级父目录；词法 GetFullPath/prefix 不等于物理解析。
  未观察到重定向或越界删除。另立更正记录，未来 helper 需补齐，旧清理/封存包不重试或修改。
  2026-10-15 Root（C19-E，W58 归类 C）按操作历史关闭：本地验证改由托管运行承担，旧 helper 不再使用；
  若将来新增清理 helper，须逐级检查父目录。
- [~] [C19-CHECKSUM-INPUT-16](../work/v1.8.0-c19-strict-validator/CHECKSUM-INPUT-TASK-16.md)：
  status: in-progress。三文件源码 `0cefe86e` 的精确后像已集成、正常推送至 `a38f1dc9`；
  [检查点](../work/v1.8.0-c19-strict-validator/CHECKSUM-INPUT-CHECKPOINT-16.md)
  记录本地/Git 准入、完整父目录检查和普通读取稳定性，保留完整覆盖与原 artifact 判定。
  排序/显式输出/相对深度的前序审核发现已有后继修订；最新 Root 43/148 通过，
  独立25实际差异审核无 material 源码发现，原八项夹具设定错误与四项既有跳过保留。
  较早 `804c4a18` 的十三项标准子集已通过，不冒充最新 SHA 的运行。
  最新十三项标准子集已通过，实际构建/单独测试各 2192 项，原生 597 项通过；
  最新完整 Python/strict 各 180 秒超时仍失败，原生日志各 62 ERROR 未豁免。
  独立30实际运行包审核及最新清理 helper 的限定检查完成；最新十目标清理已有
  完整父目录证明、显式主机/退出回执和实际结果，两份最新证据包已封存。
  独立31已复核最新包、21 份回执/42 份输出及源码别名，未发现新的实质问题；
  Root 已完整阅读、复核其封存包。旧操作证明、委托 ZIP 资源和完整资格仍开放。
- [x] [C19-G4-PROFILE-33](../work/v1.8.0-c19-strict-validator/G4-PROFILE-TASK-33.md)：
  status: reviewed-observation-only。固定 `63149455` 的 G4 调用约 53 秒、原 G0 确定性测试约 7 秒通过；
  [检查点33](../work/v1.8.0-c19-strict-validator/G4-PROFILE-CHECKPOINT-33.md)保留两份回执、
  四份输出及 3226 项输入前后哈希；独立35包复核完成，Root 已完整阅读并复核封存包。
  历史 Low R35-01 的模块归属解释由独立更正记录修正，缺失的归属数据未恢复；
  仅完成有限观测任务，不当作全量资格、C19 或版本 Gate 通过。
- [~] [C19-GIT-OBJECT-SESSION-34](../work/v1.8.0-c19-strict-validator/GIT-OBJECT-SESSION-TASK-34.md)：
  status: implemented-unverified。三文件候选 `607c626d` 已在独立分支提交、正常推送，未合入 Main。
  原 bootstrap90 和候选完整93 项均在原 180 秒窗口超时；
  写代码前冻结 4096 次请求、16 GiB 总字节及 180 秒 session 上限，原逐次 15 秒不变。
  实现留在已绑定 validator 文件内，避免增加未绑定运行依赖；保留每次请求的类型、
  大小、OID 和哈希验证、终态/尾部字节拒绝，不缓存 approval 或可变 bundle。
  Root 协议26、定向24 通过，最初协议23 项的一项夹具错误保留；原90 方法 AST 不变。
  固定607 的 G4 约7 秒结束，两模块各507 次验证、各启动一个对象传输；
  strict 完整结束，44 PASS/1 Markdown FAIL，不再超时；广泛 Python 仍超时。
  独立37 的26/19/5 项通过，但 packet 夹具 clone 退出128，测试正文未执行；
  其历史原因未查明，Medium R37-01 原回执保留；Root 已完整阅读并复核封存包。
  原90 方法的三组测试均通过，不替代完整93 项的超时结果。
  [检查点34](../work/v1.8.0-c19-strict-validator/GIT-OBJECT-SESSION-CHECKPOINT-34.md)
  记录封存 Root34 的11 次实际命令；独立38证据包审核完成，未发现新的实质一致性问题。
  Root 已完整阅读、复核其封存包；旧失败快照只有哈希/回溯，不能完整独立还原。
  [标准资格39](../work/v1.8.0-c19-strict-validator/OBJECT-STANDARD-QUALIFICATION-TASK-39.md)
  启动器失败保留；[另行修订41](../work/v1.8.0-c19-strict-validator/OBJECT-STANDARD-LAUNCHER-REVISION-TASK-41.md)
  的固定 607 标准命令全退出 0：build/test 各 2192 项、两次 DataGen 空差异、597 项 required 通过。
  每份原生日志仍有 62 ERROR 未处置；自有结束输出已按明确范围清理，独立证据审核 44 完成。
  Root 已完整阅读、复核其封存包；审查未发现新的实质证据问题，不批准日志或整版 Gate。
  [检查点41](../work/v1.8.0-c19-strict-validator/OBJECT-QUALIFICATION-CHECKPOINT-41.md)
  区分标准子集、完整Python失败、历史操作和Gate；不改原Main的完整资格字段。
  独立40的单次观测保留clone128/Ran0及255条长文件名错误，不补造37的缺失stderr。
  [夹具43](../work/v1.8.0-c19-strict-validator/PACKET-SEED-CHECKOUT-TASK-43.md)
  两行修正单独提交、推送至 `e28fd8a6`，原四方法实际通过；35 项断言/正文不变，未合入 Main。
  独立 45 未发现限定源码问题，但其四方法 OK 输出缺少原 child 退出状态，Medium 证据缺口保留；
  [另行终态资格46](../work/v1.8.0-c19-strict-validator/PACKET-SEED-TERMINAL-TASK-46.md)
  在已提交的 `e28fd8a6` 单次运行四方法通过，原 child wait 退出 0、完整双 EOF，Root 已完整复核封存包。
  仅证明后继候选规定正文的终态，不重写旧回执或替代其余 31 项、全量资格及 Main 集成。
- [~] [C19-BOOTSTRAP-FIXTURE-49](../work/v1.8.0-c19-strict-validator/BOOTSTRAP-FIXTURE-CANDIDATE-TASK-49.md)：
  status: implemented-module-qualified-whole-open。单文件候选 `8062781c` 已提交、正常推送，未合入 Main。
  [检查点55](../work/v1.8.0-c19-strict-validator/BOOTSTRAP-FIXTURE-CHECKPOINT-55.md)记录实测准备成本、
  类内原始夹具与完整独立副本；原93方法/37条准备语句不变，新增两项字节/模式/状态隔离检查。
  初始观察器准备失败及完整95项的新测试 PermissionError 均封存；独立51同源 Medium 保留。
  明确单行权限修正后，Root 前提交95项和实际已提交806的95项均在原180秒内通过；
  独立54的两项检查通过，原封存助手排序失败用附加更正记录，不覆盖原结果。
  Root 已完整阅读、复核其报告和声明的封存范围；独立证据审核57完成，未发现新的实质一致性问题。
  Root 已完整阅读、复核其封存17份载荷；六份原始合同按匹配哈希留存，不当作运行时或ABA证明。
  原全仓命令仍180秒超时，child退出未观测、输出不完整和自有残留TEMP未清理；
  不把模块通过、相同src树或源码提交当作全量资格、Main交付、C19或版本Gate通过。
  既有测试类超过800行的[ADR-070说明](../decisions/ADR-070-BOOTSTRAP-FIXTURE-LIFECYCLE-AND-SIZE.md)
  仅为 PROPOSED；规模问题由下方独立组织候选处理，Main 集成和完整资格仍开放，
  不接受长期或继续增长豁免。
- [~] [C19-G4-ADR-64](../work/v1.8.0-c19-strict-validator/G4-MALFORMED-ADR-TASK-64.md)：
  status: committed-focused-qualified-main-open。R32-02 的负向复现确认数组/对象 TypeError
  及两记录的解析 RecursionError；三行修正与三方法回归已单独提交、正常推送至 d605be33。
  [检查点68](../work/v1.8.0-c19-strict-validator/G4-MALFORMED-ADR-CHECKPOINT-68.md)
  区分原64观察器失败、另立65的实际负向退出1、修正17项/仓库20项/独立17项及实际提交后17项通过。
  原14方法/23断言不变；未合入Main，不批准整版资格。独立66未发现限定源码问题，
  但其自有C:临时目录与指定D:目录不符；附加69确认 Medium R69-01，Root已读取、复核更正。
  原记录不改，不宣称完整写入范围合规；该历史偏差不由测试通过关闭。
  Root已读取、复核五份封存包；两项手工证据耗时观察和独立61静态分类不当作全仓超时原因。
- [~] [C19-SOURCE-BLOB-73](../work/v1.8.0-c19-strict-validator/SOURCE-BLOB-SESSION-TASK-73.md)：
  status: committed-scoped-qualified-whole-open。三文件候选 `18bde6da` 已提交、正常推送，未合入 Main。
  [检查点78](../work/v1.8.0-c19-strict-validator/SOURCE-BLOB-SESSION-CHECKPOINT-78.md)记录原样全仓逐例观察、
  独立72读取契约分析，以及已有有界 Git 对象传输在两个源文件读取中的复用；无对象/审核缓存。
  原138/95/26测试文件、源提交/HEAD/干净工作区检查及全部发布前复验均保留。
  独立74指出初始32 MiB与冻结16 MiB不符；明确76修正保留16 MiB源读取上限，既有32 MiB来源上限不变。
  初始测试和修正测试分别封存；新读取器继承已有 Git 环境/所有权策略，不宣称环境等价。
  修正后Root9/26/95、独立9/26/138及实际已提交候选9项通过；原分析CRLF误判用附加77纠正，原助手保留。
  实际已提交候选的原样完整命令仍180秒超时，无完整摘要；298条完整OK输出不作全量通过。
  新终止回执/完整输出不修补历史缺口，自有非空TEMP保留；有限证据审核80完成，Root已完整读取、复核。
  Low R80-01保留：旧clean仅证明tracked/index；附加82改正解释，后来的完整空status不补证历史状态。
- [~] [C19-MANUAL-FIXTURE-86](../work/v1.8.0-c19-strict-validator/MANUAL-FIXTURE-CANDIDATE-TASK-86.md)：
  三测试文件候选 `f2587b54` 已提交、正常推送，未合入 Main；
  [检查点87](../work/v1.8.0-c19-strict-validator/MANUAL-FIXTURE-CHECKPOINT-87.md)保留原137/1方法、
  全部非setUp助手和发布复验，仅把初始仓库改为类级构造、每例完整独立原始复制，无审核缓存。
  Root3/138/9/26、独立3/138和实际提交3项通过；88.14/87.07秒不是受控性能对比。
  实际原样全仓仍180秒超时，无最终摘要；338条完成输出不作全量通过，自有非空TEMP保留。
  独立88静态助手执行期间改动已披露，不宣称全部助手不变；运行器/源码/原始输出未变。
  有限证据审核89完成并保留上述限制，Root已完整读取、复核五份封存包；不作Gate裁定。
  原3,784行手工测试类组织问题由下方独立审核候选处理；ADR071仍为PROPOSED，
  相邻ADR070、合入和完整资格均开放，历史助手改动记录不变。
- [~] [C19-MANUAL-DECOMPOSITION-92](../work/v1.8.0-c19-strict-validator/MANUAL-DECOMPOSITION-TASK-92.md)：
  独立候选 `17bb40bc` 已提交、正常推送，未合入 Main；
  [检查点94](../work/v1.8.0-c19-strict-validator/MANUAL-DECOMPOSITION-CHECKPOINT-94.md)
  保留原138选择及160函数节点源码/AST，把场景与助手分成非TestCase mixin；
  最大类439行、原运行类60行，均低于500行，不采用大小豁免。
  Root组织3/隔离3/手工138、独立组织3/手工138、实际提交组织3项通过；
  独立93读取超限、早期采集限制及Main状态变化如实保留，测试源码/任务/助手不变。
  实际提交原样全仓仍180秒超时，无最终摘要，339条完成输出不作全量通过；
  单独拥有的退出1/完整输出及非空TEMP保留，不补证历史失败。
  不改生产、预算、Gate、台账或睡眠/保存启用状态。
  独立有限证据审核95核对源码与提交对象归属、160函数、七次原始命令和封存清单，
  无新增重大不一致；Medium全仓失败/读取超限、Low早期采集/Main状态限制仍开放。
  其自有解析诊断及附加更正保留；Root完整读取报告，另立96复核四份封存包。
- [~] [C19-FINAL-INPUT-FIXTURE-97](../work/v1.8.0-c19-strict-validator/FINAL-INPUT-FIXTURE-TASK-97.md)：
  独立三测试文件候选 `df91c714` 已提交、正常推送，未合入 Main；
  [检查点99](../work/v1.8.0-c19-strict-validator/FINAL-INPUT-FIXTURE-CHECKPOINT-99.md)
  保留原场景、助手和构造/模块语句，普通仓库物理复制与特殊构造、模块隔离不变。
  聚焦资格及只读对象/观察器失败的完整历史见检查点与实施日志；不改生产、Gate或台账。
- [~] [C19-FINAL-REVIEW-FIXTURE-101](../work/v1.8.0-c19-strict-validator/FINAL-REVIEW-FIXTURE-TASK-101.md)：
  独立两测试文件候选 `d34ed03d` 已提交、正常推送，未合入 Main；
  [检查点103](../work/v1.8.0-c19-strict-validator/FINAL-REVIEW-FIXTURE-CHECKPOINT-103.md)
  保留原28场景、12助手、构造语句、TOOL/PNG与验证 patcher；模块初始仓库每例物理复制。
  未绑定种子时沿用原构造，可变仓库/报告独立；新增五项覆盖复制、隔离与失败清理，类均低于500行。
  Root5/28、独立5/28和实际提交5项通过；完整命令仍180秒超时且无最终摘要。
  348条完成输出不作全量通过，两处自有非空TEMP保留；独立初始观察器与早期采集限制保留。
  Root的CRLF摘要分析失败另立新助手修正，原始输出、断言和预算不变，没有重跑测试。
  Root完整读取审核报告，另立104复核两份封存包；不改生产、Main资格、Gate或台账。
- [~] [C19-BOOTSTRAP-ORGANIZATION-108](../work/v1.8.0-c19-strict-validator/BOOTSTRAP-ORGANIZATION-TASK-108.md)：
  独立 16 个测试文件候选 `be2abdff` 已提交、正常推送，未合入 Main；
  [检查点110](../work/v1.8.0-c19-strict-validator/BOOTSTRAP-ORGANIZATION-CHECKPOINT-110.md)
  保留原 123 个函数节点、95 个选择，场景和助手均为非 TestCase mixin，最大类 403 行、原运行类 16 行。
  Root 组织 3/原 95、独立组织 3/原 95 和实际提交组织 3 项通过；不改正文、断言或夹具隔离。
  ADR-070 仅候选组织前置项已处理，仍为 PROPOSED；Main 集成、完整资格和历史限制未关闭。
  实际提交完整命令仍 180 秒超时，无最终摘要，352 条完成输出不作全量通过。
  原退出 null、单独拥有的 wait 1/完整双流与非空 TEMP 保留，不归因性能变化或补证历史。
  Root 完整读取独立 109 报告并复核 33 份封存文件；早期读取/呈现和旧助手前像缺口保留。
  Root 原始观察器不改，另加总 10 秒结束等待/排空版本；原 180 秒、目标参数和源码不变。
- [~] [C19 候选续验检查点 114](../work/v1.8.0-c19-strict-validator/CANDIDATE-NEXT-SCOPE-CHECKPOINT-114.md)：
  `be2abdff` 原 final-input 模块单次插桩运行 19 项通过，原退出 0、耗时 42.0657011 秒；
  配对输入相等、完整原始双流保留，不作完整发现通过或旧超时原因证明。
  独立审核 115 确认候选为九个源码/测试提交，不包含独立 `d605be33` 的 G4 修正。
  - [ ] 集成选择必须明确处理这份独立两文件修正，不移植候选文档树。
  - [ ] Medium：继承的 packet 测试类 1606 行；限定已跟踪记录搜索未找到适用规模 ADR。
    Task119 的独立 f87ff4c3 候选已将最大类降到407 行，原52 方法及加载身份不变；
    Main 未集成，完整模块和整体资格仍超时，不能作交付或规模豁免。
  - [~] [Git 提交探测任务124](../work/v1.8.0-c19-strict-validator/GIT-METADATA-TASK-124.md)
    已冻结并形成候选；保留原提交权威校验、断言和 180 秒预算，完整资格仍开放。
    插桩聚合值不是受控基准，不能相加或据此归因完整命令超时。
  最新组合的完整 Python/strict、标准与原生资格仍待实际执行，历史操作与托管缺口保留。
  审核 116 的 330 组文件身份及八组 Git 端点相等；其最终名称比较因排序问题退出 1，
  最终名称数组未保留，不能声称截止时目录名称完全相等。这项审核自身限制仍开放。
- [~] [C19-PACKET-ORGANIZATION-119](../work/v1.8.0-c19-strict-validator/PACKET-ORGANIZATION-TASK-119.md)：
  Root 在独立 worktree 中保留原 35 个测试、17 个助手及全部加载/夹具语义，拆分职责。
  [检查点119](../work/v1.8.0-c19-strict-validator/PACKET-ORGANIZATION-CHECKPOINT-119.md)：
  12 个测试文件提交并正常推送；52 原方法及3 嵌套函数逐字/AST 不变，最大类407 行。
  Root、独立121、实际提交组织3 项均通过；完整原模块两次分别超时，提交整体仍180 秒超时。
  350 条整体 OK 输出无最终摘要，不作通过；独立121 未发现可归因的拆分缺陷，但验证未完成。
  新提交 clean build 和强制 test 各 2192 项零 F/E/S，两次 DataGen 哈希相等、diff 空；
  未筛选 GameTest 的 597 项通过，两份原生日志各有 62 个未豁免 ERROR；独立证据审核 123 已结束，
  未发现新增可归因的拆分或冻结记录问题，原超时与错误处置仍开放。控制台行政失败的完整原始回执
  不在限定审核材料中，保留 Low 审核限制。Root 完整阅读报告和清单，复验 218 文件 / 2204350 字节。
  此审核状态补记晚于 04:13:26.833170 UTC 截止，不声称补记本身已经独立审核。
  原始 XML、两次 DataGen 日志已归档，限定自有输出已清理；Main 未集成，资格与 Gate 仍开放。
- [~] [C19-GIT-METADATA-124](../work/v1.8.0-c19-strict-validator/GIT-METADATA-CHECKPOINT-124.md)：
  两文件候选 a8dcd5f7 已独立审核、提交并正常推送；成功 raw 校验避免额外 type 查询，
  无结果缓存。Root/独立新增 9 与原 95 项、实际提交新增 9 项通过；原 packet 两次与整体仍 180 秒超时，
  整体 362 条完成输出没有最终摘要，不作资格。既有负向 runner 缺少流量上限，失败会使同一
  session 后续查询拒绝；两项边界明确保留。零行数推导错误与首个纠正原件保留，另加逐行推导。
  原 128 启动器 exit 1、无可观察的 Gradle 输出；新 130 保持源码/参数/JDK/预算，仅修订命令处理器路径。
  build/test 各 2192 项零 F/E/S，原始 XML 已复验；首个 DataGen 1200 秒超时，双 EOF 为 false，
  独立停止/采集耗时 10.012037 秒超过 10 秒上限，observer exit 1；后续 diff、DataGen、GameTest 未执行。
  失败 runtime 与生成目录保留，不检查/清理；128/130 已分别封存并复验，原件不改。
  独立证据审核 127 已结束，未发现新的代码/记录/身份不一致；完整资格失败、采集失败和审核者两次
  显示预算超限保留，不称完整预算合规。Root 完整阅读报告，复验 17 文件 / 1041465 字节。
  此状态补记晚于 05:30:04.006875 UTC 截止，不声称补记本身独立审核。
  Main 未集成，G4 选择、完整资格、台账与全部 Gate 仍开放。
- [~] [C19-WINDOWS-OBSERVER-132](../work/v1.8.0-c19-strict-validator/WINDOWS-OBSERVER-CHECKPOINT-132.md)：
  冻结当前标准命令需要的 Windows 采集与新进程所有权观察工具；保留原 128/130 失败。
  两份源码在 `7f8c9203` 提交并正常推送，Root/独立各 12 项测试通过，精确后像已绑定。
  首次测试前启动错误与修订回执保留；独立 135 未发现可操作问题，15 文件封存包已复验。
  固定提交的标准 136 全部命令退出 0：构建/测试各 2192 项，两次 DataGen 零 diff/输出一致，
  原生 597 项通过，双流完整。每份原生日志 62 条 ERROR 未豁免。
  原操作器 137 三项 Medium 以原件保留；后继准入与调用器见 139/150，不改写旧结论。
  独立 138 完整报告已阅读，33 文件 / 1726678 字节封存包已复验；未发现新增采集/记录不一致。
  核验后仅清理新 136 自有结束输出，旧失败目录不动；此补记、清理与后续记录提交晚于读入截止，未自动审核。
  尚未集成 Main，不改变 Gate。
- [~] [C19-VALIDATION-ADMISSION-139](../work/v1.8.0-c19-strict-validator/VALIDATION-ADMISSION-CHECKPOINT-139.md)：
  两份文件准入工具已在独立分支 `d7f4e69b` 提交并正常推送，尚未集成 Main。
  Root、独立 146、实际提交各完整 21 项测试通过；原 142 两项 Medium/一项 Low 保留，
  修订补充底层读取、ADS/名称与硬链接回归。原测试前失败及重建字节的来源区别保留。
  原调用器 v3 的独立 148 报告一项 Medium 与 12 项有限假适配结果保留；
  60 文件 /491823 字节封存包已复验，实际标准 143 仍是未执行的历史原件。
  后继 150 单独冻结并审核命名外部输入和固定 CMD/Git 的私有双硬链接读取；
  原通用拒绝规则不变，不给旧调用器补写资格。
  独立阶段观测 141 完整 19 项通过，仅有父进程的重叠计时，不证明全套资格或旧超时原因。
  标准 152 的限定命令资格见下项；完整 Python/strict、Main 集成、台账及全部 Gate 仍开放。
- [~] [C19-INVOCATION-ADMISSION-150](../work/v1.8.0-c19-strict-validator/INVOCATION-ADMISSION-CHECKPOINT-150.md)：
  固定来源 d7f4e69b 与外部调用器 v5 绑定 3287 份跟踪输入、七个命名镜像、
  不可变 binding 和环境摘要；固定 CMD/Git 私有读取已独立审核，通用硬链接拒绝不变。
  新标准 152 八条原始命令退出 0、双流完整，构建/测试各 2192 项零 F/E/S，
  两次 DataGen 各 1241 份输出相同且 diff 为空；原生 597 项通过，每份日志 62 条 ERROR 未豁免。
  Root 12 项有限方法与独立 158 的 38 案例/223 断言通过；原 157 采集失败，
  只有 53 条完整记录，不称独立全套成功回执。独立 159 保留四条窄范围断言失败；
  独立 160 核对实际 src/generated 对应关系与 9420 项限定检查，但其额外 XML 字节一致断言
  失败使原始命令退出 1，仍不称无条件审核 PASS；启动元数据协议缺口保留。
  Root 完整阅读报告并复验全部封存包；只在最终读入截止后检查并清理新 152 自有结束输出。
  旧失败目录、夹具、未知材料和封存原件不动；清理与中央补记未自动获得独立审核。
  完整独立回执、Python/strict、原生日志、可移植证据、Main 集成及全部 Gate 仍开放。
- [~] [C19-PYTHON-PAYLOAD-161](../work/v1.8.0-c19-strict-validator/PYTHON-SUITE-CHECKPOINT-161.md)：
  仅包生成器和新增传输测试在候选 82f82b1f 提交并正常推送，尚未集成 Main。
  每个普通 payload 仍独立解析来源、读取响应、复核 hash 和计入预算；不缓存成功结果。
  最终 EOF/零退出后才发布；原 163 的 Medium 保留，后继完整实际 diff 经 164 独立审核无发现，
  独立新 18 项通过。Root 提交后新 18 项和未改动 facade/组织 38 项通过，开发态相邻 48 项通过。
  提交后完整 Python 仍在 180 秒超时；strict 完整结束为 44 通过 /1 Markdown 失败，
  256 条只是诊断前缀，不是全仓错误总数。新 SHA 的标准资格另行开放；首个提交后模块缺少外层调用器镜像绑定，
  不当作完整调用器资格。早期超时、17 项夹具失败、管理错误与观察器局限均保留。
  Root 完整读报告并复验封存包，不执行封存 helper；无睡眠/内存实现、台账交付或 Gate 接受。
- [~] [C19-PAYLOAD-STANDARD-166](../work/v1.8.0-c19-strict-validator/PAYLOAD-STANDARD-CHECKPOINT-166.md)：
  为已提交候选 82 编写新调用器，V4 显式绑定外部 immutable binding 与 3295 份输入，
  包括 Python tests/ 和实际 JUnit 加载的两份准备 JSON。早期草案遗漏与有限测试失败保留；
  独立 169 新 13 项通过，完整报告和回执经 Root 阅读后，仅授权一次原预算标准命令。
  八条原始命令退出 0 且采集完整，构建和显式测试各 2192 项零 F/E/S，两次 DataGen 各 1241 份相同、diff 为空。
  原生 597 项通过，每份同次日志仍有 62 ERROR /161 WARN，项目 logger 精确计数为 10 ERROR，全部未豁免。
  初始 namespace 子串计数 26 保留；独立 170 已核对实际回执、XML、生成物、日志与现有 JAR 字节对应。
  首个数据读取器退出 1，独立更正读取器退出 0；两份记录保留，不重跑标准目标。最终记录审核结论另行存证，不替代全部 Gate。
  后续自有输出清理在累计 5000 项清单上限被拒绝，退出 1，未删除任何内容；全部新输出保留，不重试、不拆分。
  此清理阻塞与状态补记晚于 170 截止，另由新只读记录审核 171 检查，不隐含此前审核已覆盖。
  独立 167 只读静态计数与树传输候选不构成超时归因或源码修改授权。
- [ ] R32-03（Low）：G4 文件系统/delegation wrapper 直接覆盖仍待另项实施验证；
  R32-02 的 focused 通过不关闭该项，也不证明旧超时原因。
- [ ] C19 可移植已提交证据引用：实际 Markdown 检查在 256 错误前缀后停止。
  绝对/越界及缺失 ZIP/manifest 需逐项核对所有者；不拷贝未知归属的未跟踪材料。
- [x] [C19-STRICT-DIAGNOSTICS-08](../work/v1.8.0-c19-strict-validator/DIAGNOSTICS-TASK-08.md)
  的限定诊断源码已在 Main `af363704` 提交并正常推送。
  [检查点](../work/v1.8.0-c19-strict-validator/DIAGNOSTICS-CHECKPOINT-08.md)
  保留其历史测试、限定审核和失败记录；原检查、判定、顺序和预算不变。
  历史资源适用性由上述限定修正处理；嵌套 Git、完整资格及 Gate 仍开放，
  不实施睡眠或资源 helper，不把限定源码交付当作 C19 完成。
- [ ] C19 完整 Python/strict 资格：Main 的历史0ce 两项180 秒超时仍失败；
  最新候选82 的完整 Python 180 秒超时，strict 完整结束但 Markdown 失败，仍未集成 Main。
  新607 候选的广泛 Python 仍超时，strict 已完整结束但 Markdown 失败。
  新 strict 有33 个进入/33 个返回；历史13 个进入/12 个返回保持原记录，
  不据此归因旧超时或内部调用。来源审核、链接与全部 Required Gate 不能由标准子集替代。

最新短回归与独立复验见下方“当前自动回归与风险”。
[历史组合回归17](../work/v1.8.0-claude-cli-coordination/REGRESSION-17.md)的 required
气闸失败和原始 ERROR 保持原样，不因后续通过而改写。
[先前 Claude 分析任务18](../work/v1.8.0-claude-cli-coordination/DISPATCH-18.md)
及后继观察规范仅作为历史输入，不是原因确认、修复或已接受的实施契约。
其审核、提交和清理记录保留在实施日志与原始证据中；此处不再重复旧检查点数字。

台账剩余 **19 PLANNED /154 REVIEW**（2026-10-15）。内容可达性、来源资产复核、代表科技流程、
整包专服/客户端/性能及 G0–G9 均未结束。

### 后续执行与已取回的 Claude 输入 `[ ]`

根据 2026-10-08 用户最新指示，后续由 Root 直接继续 v1.8，实现、验证、提交后再做另一切片。
不再按先前约三分之二的 Claude 分配计划自动派活；必要时才安排独立审核。
[旧分工建议与逐项清单](../work/v1.8.0-claude-parallel-handoff.md)保留为历史输入，
其分配数不代表当前领取或完成比例；原分配数字已移入实施日志。
已有源码的续验、待复核资产和 C19/Gate 工作没有被删除或宣告完成。
Root 继续负责共享保存/hatch、typed 推进、站点核心、生命支持权威、真实旅行首次事件与中央集成/提交。
HUD Root 绑定仍处于 implemented-unverified 源码检查点。以下是已登记任务的返回记录，
不是新的并发领取或运行指令。
独立工作树、逐文件范围和公共契约须先冻结；仅既有库存/天空/来源只读续验可直接准备，
已事前登记三个独立工作树和各三个新增文档的契约任务：
[配方图 10 项](../work/v1.8.0-c16d-components-graph/TASK-01.md)、
[音效 10 项](../work/v1.8.0-c18d-audio/TASK-01.md)、
[装备模块 20 项](../work/v1.8.0-c18b-equipment/TASK-01.md)。
只允许契约/测试设计/交接文档。九份原稿按原字节归档；第 1 版独立审核已归档，
具体历史发现见 Root 审核关联；第 2 版的当前发现及状态见下文。
[Root 审核关联与 TASK-02](../work/v1.8.0-claude-return-review/REVIEW-01.md) 已事前登记三组后继文档范围；
作者工作树与原封存包不改，音效历史封存缺口保留。装备生产实现仍 DEPENDENCY_BLOCKED。
20 份旧配方正文已独立核验；用户已选择显式验证下界入口及标签互操作/数据包额外配方。
这只解决输入和两项选择，不冻结整份契约、接受新 ADR 或交付内容。
此前 Root 按用户授权直接派发有范围、时间和成本估算上限的小 Claude 会话；
不授予广泛生产写入、不建未使用框架，不复用原大会话。
[CLI 实际回执](../work/v1.8.0-claude-cli-coordination/REPORT-01.md)记录新会话和短追问成功、
第 2 版九份原字节归档及独立发现：图 1 High/3 Medium/1 Low、装备 2 Medium/1 Low、
音效 6 Medium/4 Low，均仍 PROPOSED/CHANGES_REQUESTED。天空两项只读续验已取回；
实际 bootstrap 绑定测试作者返回两份新增文件，候选 493df490 经独立审核无新增发现，
已于 d2b4324f 合入并正常推送；[源码/证据关联](../work/v1.8.0-c18d-sky-switches/BINDING-INTEGRATION-01.md)
证明合并后 src/构建输入等同于被测候选，不声称重新执行了合并提交。
另行授权的定向执行在该 SHA 通过 20 个实际 JUnit 用例（新增 5/适配器 7/配置 8）；
真实客户端、打包和完整回归仍未资格确认，不作内容交付。
较小的 [图访问](../work/v1.8.0-c16d-components-graph/TASK-03.md)、
[音效生命周期](../work/v1.8.0-c18d-audio/TASK-03.md)、
[装备完整输出边界](../work/v1.8.0-c18b-equipment/TASK-03.md)草案任务已直接并发派发，
[实际会话登记](../work/v1.8.0-claude-cli-coordination/DISPATCH-03-01.md)关联三个新会话；
三组均已返回、写入范围/终态检查通过，但作者自述未读完必读治理文件；
配方图交接的交互会话身份也与实际新 CLI 回执不符。偏差保持 OPEN，
不因 I/O 检查通过而豁免规约。[第三版限定审核](../work/v1.8.0-claude-cli-coordination/REVIEW-03-01.md)
已完成：图 3 Medium/1 Low、音效 4 Medium/1 Low、装备 3 Medium/1 Low，均 CHANGES_REQUESTED；
先前整份契约的问题仍开放。九份原稿已在三个分支提交并推送，但没有合入或接受。
三个更小的双文档 TASK-04 已实际派发、返回，原字节分别提交推送；
[直接派发记录](../work/v1.8.0-claude-cli-coordination/DISPATCH-04-01.md)保留会话、范围及 EOF 计数更正。
[第四版限定审核](../work/v1.8.0-claude-cli-coordination/REVIEW-04-01.md)与源码采纳分开，
不作内容交付。铝热后继草稿 a8133ec1 已单独提交推送并独立审核：0 C/H/M、1 Low；
原 2 Medium/1 Low 仅在替换提案文字中处理，原稿/遗漏不追改。
T12 输入范围说明、原生放置、模型/掉落和真空夹具仍须核验；不授权源码实施或共享保存。
Root 选择新鲜着陆位置重力查询与受控供气空间输入，精确端口/协议仍须审核。
其他包保持规划状态；共享保存/hatch、装备持久化、资产和全部 Gate 的依赖不解除。
环境/氧气八项的外部 helper 返回、实际作者基线/位置、执行偏差与待审核状态见 HUD ASSIGNMENT-01；
原 CSV 的 readiness 不自动升级。上述任务以已发布 TASK 为执行边界，禁止 JVM/缓存/中央文件写入；
其余任务和后续源码实施仍须分别登记，不以三组文档授权代替实现契约。

## 当前自动回归与风险

截至本次对账基线 `254c89bda`，[任务队列](../work/v1.8.0-root-queue/QUEUE.md)记录的最近一次共享分支成功回归是
`30e99dc4` 的托管 run `40904199282`，首次尝试通过，包含 W200、W201，并通过了此前失败的
W196 双声明夹具。W202 分支 `69a6abdc0` 的托管 run `40923684993` 也已通过；Root 在其
试合并源码上通过 5,678 项单测后，以 `00d179351` 合入。这些是各自固定源码的记录，
不声称精确 `254c89bda` 已跑托管回归，也不把分支测试称作后续共享提交的实跑结果。
[W202 记录](../work/v1.8.0-root-queue/records/W202.md)中的合成负载，含已观察回调的
平均/P95/P99 为 13.167/34.088/63.826 ms，最坏证明 tick 为 63.989 ms，超过 100 ms 的
证明 tick 为零；这是后继样本，不改写 W200 的五个慢 tick 或其历史失败，也不替代 W90
的受管预热测量、参考节点、重启、四小时 soak、真实地形和客户端证据。完整 S1 活动未完成，
W176 的三行降级失败仍失败，R-040 接近容量上限时的完成延迟仍开放；没有获批的 Required Gate。

### 历史自动回归检查点（原文保留）

以下“最新”“当前”和测试数量均指各自旧检查点，不是上述对账基线的最新回归；原有失败、
命令结果和证据边界保留，不以新结果改写旧结果。

最新精确被测源码为 `b3595a73`；[基础/高级电路板获取资格](../work/v1.8.0-c16d-components-graph/CIRCUIT-PLATES-QUALIFICATION-06.md)
记录实际执行的 clean build、两次 runData/空 diff、完整 GameTest 和单独原日志对账均退出 0。
实际 XML 为 2247 个 testcase 元素、387 份文件、零 F/E/S，原生完成/必需通过摘要为 637 项，日志为
62 ERROR /160 WARN /0 FATAL，37 条规则原样保留。两次最终生成是缓存幂等检查，
不声称两次冷缓存再生成。先前配置与资源对账失败仍失败，
新样本不证明历史配置对象/线程或 IOWorker CME 唯一原因；不作为全版 Gate 验收。
新增八项单测与六项原生夹具不证明真实玩家材料消费、初始钢或完整获取图。
独立只读核验保留显示超限、读取账本和最终复哈希缺口，不改变目标测试。
新范围审核已复哈希包括三个大产物在内的全部 28 个选定文件；原审核程序偏差仍未豁免。
构建仍有 69 条编译警告；前次控制板 CRLF 摘要遗漏与更正保留在其历史资格记录。
前次物品 IO 的记录后继 `7beccfcf` 对应托管 regression job `114397107064`
已于 2026-10-11T05:38:15.903789Z 元数据观察中 completed/success；不外推到较新源码。
前次流体 IO 记录后继 `b3ad9020` 的 run38120569634/job114414258216 也已在
2026-10-11T07:28:52.370446Z 元数据观察中 completed/success，不外推到新控制板源码。
当前 Python/strict 与新源码托管原始 Linux 资格未执行/复核，历史超时和链接失败保持开放。
Main 源码快进前已核对原 149 项状态、空暂存区和所有者文件哈希；最终保存核对、
远程推送与记录后继另记，不把文档后继当成新增 JVM 被测提交。

前次本地 Java/原生回归见[装载器实体就绪审核与集成](../work/v1.8.0-fuel-loader-readiness/SOURCE-INTEGRATION-01.md)。
用户于 2026-10-10 要求审核已有 Claude 修复分支后有条件合并；没有调用 Claude 新实施。
该次本地实际被测候选为 `30ca28ef`，正常合并至 `ba680996`，完整 src/Gradle/Wrapper 输入相同；
不声称合并 SHA 本地复跑或文档敏感严格校验等同。独立审核无新增源码发现，10 场景/
22 断言通过；此前 pacing 审核的“至少十秒”注释 Low 精度问题仍保留。
Root 构建/强制单测各执行 2192 项 JUnit/381 XML，全部 597 项必需 GameTest、
两次 DataGen/空 diff 通过。该次原生日志有 62 ERROR /161 WARN /零 FATAL；
这是当时尚未分类的原始输出，后续限定重放的对账决定见下文，不改写其他日志的要求。
托管 Linux run38056013604 在精确提交 `30e89b0a` 已终态成功，官方元数据中的构建、
两次生成和完整 GameTest 步骤均成功；未取回原始 Linux 个案数量或错误日志。
这仅替代此前 pacing 的待确认状态，不批准 Gate。装载器合并 SHA 的 hosted run38058625712
也于 14:23:12Z 终态成功，14:23:30Z 官方 REST 观察已核对成功的完整 GameTest 步骤；
先前 14:12 和 14:20 待确认记录被该新观察取代。两次运行的身份分开，生产逻辑没有改动。
此次装载器新输出在运行前冻结的 50000 项累计边界内删除 6383 项，保留日志、结果和哈希；
此前 pacing 的 5000 项清理拒绝没有重试或拆分，其旧输出、旧世界与历史证据未动。
旧客户端报告的制品和选定原始记录相符，但旧世界未使用，不替代新制品的 V1/V2/G8。
完整 Python/strict 未在该候选重新资格验证；旧超时、Markdown 失败、256 条有界诊断前缀
及部分终止失败仍保留。Task172/173 因本次用户请求暂缓，其孤立未测源码不合入。
前序[校验器16检查点](../work/v1.8.0-c19-strict-validator/CHECKSUM-INPUT-CHECKPOINT-16.md)
及其源码/运行身份保留为历史，不再作为最新 Java/原生回归。
前序[库存11检查点](../work/v1.8.0-c19-strict-validator/INVENTORY-CHECKPOINT-11.md)
保留历史源码审核与完整运行；Root11/12 的父目录证明缺口不能补造旧观察。
独立11清理未启动的 R11-OPS01 及四份缓存保留；源码、旧拒绝目录、独立05残留
和继承债务不接管。历史诊断08/09与原 Low 更正保持封存，不能替代最新资格。
独立固定对象14的历史审核及 R14-OPS01 Medium 操作证明缺口继续保留。
（R11-OPS01 与 R14-OPS01 已于 2026-10-15 由 Root 按操作历史关闭，见 C19 节；本段保留当时状态。）
checksum 的限定本地/Git 源码已有独立审核、正常推送和标准子集验证；
最新封存包/源码别名已有独立复核；旧操作证明、委托归档资源和可移植引用仍开放。
不能扩大白名单、删断言、盲目合并不同历史身份或延长预算。
此前05通过和更早原生失败仍作为历史证据，物品来源/COMMON watcher 等风险不关闭。
上述自动测试和观察夹具不替代物理 hatch、资源验收、真实客户端或打包 S1/S2。

共享保存 R-021、真实放置/结果认证、provisional LOAD 与生命周期终态绑定、
完整 S1/S2、迁移、V1/V2、性能、完整科技流程和资产交付仍未完成。
两项完整 Medium、完整 U1 与 U3–U7、O1/O2/O3 仍开放；已记录的所有者选择
不代替对应实施、资格证据与 Gate。
v1.8 保持 IN_PROGRESS / IMPLEMENTING；没有批准任何 Required Gate。

### GameTest 日志对账的限定集成

Claude 的 `e2ed43eb` 和 `30419f76` 未原样接受。Root 修正日志完整性、畸形事件识别、
真实栈帧/注入异常及不同配方、恢复状态和批次来源的核对后，候选 `3e93c2c3`
经独立审核于 `52a29c1e` 正常合入并推送。详见
[审核与集成记录](../work/v1.8.0-gametest-log-expectations/ROOT-INTEGRATION-01.md)。
Root 的 54 项日志检查测试和 17 项 CI 主机测试通过；最终独立审核的 54 项测试、
七份完整日志和四份负例核验通过。Low 的任意损坏格式识别边界保留，不声称穷尽解析
或因果认证。[ADR-072](../decisions/ADR-072-V180-GAMETEST-LOG-EXPECTATIONS.md)
只接受固定 Forge userdev GameTest 日志的 38 条分类规则；专服、客户端、原生 harness、
共享保存 R-021、性能预算和全部 Required Gate 不豁免。维护者须在同次提交中更新新增
故意日志测试的规则与原因。此次审核没有启动本地构建或 GameTest JVM。

首次带对账检查的托管运行是
[run38064322640](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/38064322640)，
被测 SHA 为 `52a29c1e`。官方 REST 已确认 15:48:50Z 终态 FAILURE，取代最初待确认状态。
完整构建、重新执行的单测、制品审计和两次生成通过；包含原生 GameTest 与后续对账的
步骤失败，原始证据已上传为 artifact11674276944。独立审核者通过公开下载取得原包并
验证官方 SHA-256：597 项必需原生测试全部通过，随后对账退出 1，正确拒绝一条新的
`IOWorker` 区块保存 `ConcurrentModificationException`。最新原始计数为 63 ERROR、
161 WARN、零 FATAL；原有 62 条错误均匹配，唯一新增异常不纳入清单。日志上下文为
`endgame_gravity_station` 批次、区块 `[-13, 7]`，不能据此确定异步保存的调用来源或维度。
三份[独立引用调查](../work/v1.8.0-gametest-log-expectations/STORAGE-ALIAS-INVESTIGATION-01.md)
已完成：确认条件性嵌套保留引用和固定 Forge 事件/能力边界，但没有找到实际修改者；
完整原生交接方法体、失败对象身份与因果证据仍缺失。两处 ChunkSaveWatcher 只有成功时
注销的夹具生命周期问题在该调查截止时另记为开放项，不归因于该异常；后续源码集成
及仍未资格验证的 native 覆盖见下节。该只读调查没有产品修复、JVM 执行、
断言/预算变更或挑选绿灯的重跑。该次 Linux 日志资格失败，完整 CI 不通过。
证据已在 Root 外部包 `ci-failure/` 保留，服务到期不影响复查。
旧 Linux 失败日志只作为负例，不作为新源码平台确认。严格仓库校验在原定 180 秒内未
退出，保留失败；完整 Python 未重新资格验证。Root 的审计驱动将读取计账按进程重置，
三次重放加具名归档已超过其事前任务累计 64 MiB 上限；该操作偏差记录在外部更正文件，
不宣称 Root 累计资源资格，也不扩大限额或重跑原始日志。最终独立审核有单独冻结的预算。
先前回归数字和详细风险历史已移入[实施日志](../work/v1.8.0-implementation-log.md)，
不再作为本文件的现状指标。

### 区块存档调查的原生探针检查点

后续独立分配的原生 `IOWorker` 探针已在实验分支提交、正常推送至 `23729a00`，
但没有合入产品或主开发分支。Root 的唯一一次定向 JUnit 执行通过：一项测试、零失败、
错误或跳过；四个固定且提交后不再修改的 NBT 样本均观察到初次读取的根和直接子对象
就是提交对象，其写回调在另一线程调用。独立审核核对了源码、原始流、原生终态回执及
原件/保留 XML；详见[检查点](../work/v1.8.0-native-storage-ownership/PROBE-CHECKPOINT-01.md)。
这补充的是该 API 和样本的引用事实，不是完整 ChunkMap 交接契约、真实修改者、磁盘
持久性或托管 CME 原因。唯一目标命令退出零；该实验的完整构建、DataGen、GameTest、
专服、客户端和重启未执行。自有构建目录在结果审核后清理，原始证据已封存。

watcher 生命周期源码切片已独立审核、正常合入并推送至 `4af53f8b`，被测源码为 `37229ce7`。
其构建、DataGen、原生测试和日志对账属于已封存的历史检查点；完整结果保留在
下述源码验证记录，现状指标由新的包装器验证取代。
普通 Required 验证器在自己的成功前核对驱动测试的真实成功通知，`AfterBatch` 只清理状态。
原生失败/超时清理和实际 EventBus 注销仍是 Medium 未资格验证项，不能称为完整生命周期证明
或 CME 修复。清理命令在启动前被工具拒绝，自有输出仍保留；独立核对原件/副本的固定证据
另行封存。详见[源码验证记录](../work/v1.8.0-chunk-save-watcher-cleanup/SOURCE-VALIDATION-03.md)。

另一次只读审核确认本地版本化原生 `ChunkStorage.read/write` 直接交给 `IOWorker`，
上下文注入会修改传入根对象；这不是已观察到的并发调用或托管异常原因。公共包装器和
独占输入的转换实验分别具备可行性；当时的“尚未实施”状态已由
[包装器验证记录](../work/v1.8.0-native-storage-ownership/WRAPPER-VALIDATION-04.md)取代。
新增两个 Required GameTest 的源码 `2881679a` 已独立审核、正常合入并推送至 `5db6d1b7`，
完整集成树与被测树相同。最新 clean build 实际执行 2202 项 JUnit，零失败、错误、跳过；
DataGen 后 diff 为空；602 项 Required 原生测试和原规则日志对账通过，保留
62 ERROR / 161 WARN / 0 FATAL。独立审核逐一核对原始/保留 XML 和完整原生日志，
并作一次有界对账复验；新任务自有输出在读取截止后完成退役，旧拒绝目标未重试。
四个标记样本的初次根/子引用相同，flush/reopen 后不同；独占当前版本转换保留值。
另一个只读调查确认普通 ChunkMap 读取后选择后台 executor 作转换、随后选择主线程
executor 作反序列化，但 direct-executor 分支和实际对象/线程重叠仍需运行证据。
没有修改产品、已发布 NBT、既有断言/预算或日志清单，不归因或关闭托管 CME。
[新集成 CI 38079333190](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/38079333190)
已成功完成。官方 API 于 2026-10-10T19:34:09.2773320Z 核对运行及 regression job：
构建、制品审计、DataGen 和包含严格对账的 GameTest 步骤通过；尚未下载原始托管输出或
核对其计数，一次成功不关闭区块保存异常的因果调查。较早 in_progress 观察保留在证据包。
独立客户端交付审核也已结束：已知 pacing 与 loader 源码均已合入，无需重复合并；
Low 的等待时长注释和原客户端 UI、配置、火把、天空及首次连接观察仍开放。
先前原生 597 通过而日志对账失败的托管结论不变；新集成 CI `38074995485` 已成功完成，
官方运行及 job 元数据确认构建、制品审计、DataGen、GameTest/日志检查步骤通过；
尚未取得新原始输出或核对新托管计数，一次成功不关闭先前 CME 的因果调查。
后续[根对象审核](../work/v1.8.0-native-storage-ownership/ROOT-KEY-ITERATOR-AUDIT-05.md)
根据完整保留栈和独立查验的 writer 成员，将失败迭代器定位到存档根的 key map；
托管加载字节对应仍是明确条件。pending 根共享与 terrain 转换的上下文注入是
可达的具体根修改途径，但事故的分支、对象、修改者和线程尚未关联。所查安装事件
回调没有找到 event NBT 的结构修改；本地兼容 lane 的 IOWorker 成员字节相同，
不能把升级或嵌套 BE 引用复制当作已证明的修复。
[逐 hook 的 entry-only JDI 观察](../work/v1.8.0-native-storage-ownership/JDI-HOOK-CENSUS-08.md)
已在固定已提交源码执行；实际工具修订经独立审核，编译后的 19 个类逐一绑定，
17 项离线代理检查通过。这不是产品测试或异常存档修复。事件计数在 49,743 次触及
预留上限后停止，记录 3 个已发布根对象的原生序列化入口，6 次选定正常读取中 5 次为空、
1 次磁盘读取返回不同的根对象；该新读取根没有纳入 writer/conversion 观察。
没有识别后续修改者或原 CI CME。原生因采集不完整被取消，宣布 607 项测试但只记录
8 个批次开始，完整 cohort 与对账均未完成。固定断点交付 49,729 次，其中拒绝 49,705 次；
本地处理器累计 23.448 秒不等于完整 VM/目标开销，不能据此归因延迟或证明改进。
独立结果和设计审核确认这些原始结果及覆盖边界；111 份文件加清单已封存，
审核截止后的 Root 清理、封存和记录不算独立运行放行。
[writer/read 静态复核与外部工具修正](../work/v1.8.0-native-storage-ownership/JDI-WRITER-READ-AUDIT-09.md)
确认本地 CompoundTag 有 16 个调用 Map.put 的方法，其中 15 个 typed overload 绕过
generic put hook；live key view、原始 map 引用和 writer 完成/异常结果仍未完整覆盖。
六次读取返回只保留五次 arm payload，context 5 的 arm 被聚合，不能补造其事件编号或时间。
外部工具已接纳合格读取返回的新根，并复用此前捕获的 worker 元数据；编译及原有 17 项、
新增 33 项离线代理用例实际通过。未新增原生观察，不改变历史运行的根对象计数。
独立源码/测试/结果审核保留了成功 read-entry、publication、独立 Map-copy 和 fresh
conversion-return 的覆盖缺口；执行前没有单独处置说明，后续说明不冒充事前批准。
若另行冻结阶段性缩减观察，须明确覆盖损失；完整 writer 和原 CME 归因继续开放。
不扩大预算或预期日志规则，不重跑终止的工具。先前观察及封存证据保留为历史。
R-021、完整 Python 资格和全部 Required Gate
继续开放，v1.8 保持 IN_PROGRESS / IMPLEMENTING。

## 后续版本：只保留既有计划

- [ ] C20（v1.9）：全系统、迁移链、模组包和复制/恢复回归。
- [H] C21（v1.9）：长时 soak、真实多人和多 GPU/OS。
- [ ] C22（v1.9）：教程、已知问题和支持政策。
- [ ] C23（v2.0）：完整对等矩阵、可重现发布和人工批准。

不得提前实现后续版本。继续 C16a 的共享保存与物理依赖，以及已采纳检测器的剩余验证；
机器依赖完成后才实施 C16b/c。实际状态保持 IN_PROGRESS /IMPLEMENTING，不创建标签或批准发布。
