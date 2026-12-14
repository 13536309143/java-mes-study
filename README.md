# Java 21 与晶圆厂 MES 学习笔记

**当前在第 1 周**，已整理 18 章 Java 基础笔记，待本人复核。下一步是把输入校验、分支和循环用在批次录入与统计上。

[继续第 1 周](week-01/README.md) · [打开代码](week-01/code/README.md) · [在线复习](week-01/summary.md) · [下载 Word](week-01/summary.docx) · [记录学习进度](docs/progress.md)

## 按周学习

点击主题查看章节和原始笔记。最后一列记录笔记整理状态，实际学习时间、完成情况和验收证据以[总进度](docs/progress.md)为准。

<!-- weeks:start -->
| 周 | 主题与笔记 | 练习方向 | 本周入口 | 笔记 |
|---|---|---|---|---|
| 01 | [环境、语法和第一个批次程序](week-01/README.md) | 批次录入与统计 | [计划](week-01/plan.md) · [代码](week-01/code/README.md) · [复盘](week-01/review.md) | [待复核](week-01/summary.md) |
| 02 | [方法、数组和面向对象](week-02/README.md) | Lot、Wafer 与 Equipment | [计划](week-02/plan.md) · [代码](week-02/code/README.md) · [复盘](week-02/review.md) | 待记录 |
| 03 | [接口、集合、泛型和对象比较](week-03/README.md) | 按批次号查找并拒绝重复 | [计划](week-03/plan.md) · [代码](week-03/code/README.md) · [复盘](week-03/review.md) | 待记录 |
| 04 | [异常、文件、JSON、测试与第一阶段验收](week-04/README.md) | 命令行程序和 JSON 存档 | [计划](week-04/plan.md) · [代码](week-04/code/README.md) · [复盘](week-04/review.md) | 待记录 |
| 05 | [SQL 基础与生产数据建模](week-05/README.md) | 表结构、约束与统计查询 | [计划](week-05/plan.md) · [代码](week-05/code/README.md) · [复盘](week-05/review.md) | 待记录 |
| 06 | [关联查询、事务入门和 JDBC](week-06/README.md) | 跨表查询与 JDBC 读写 | [计划](week-06/plan.md) · [代码](week-06/code/README.md) · [复盘](week-06/review.md) | 待记录 |
| 07 | [Maven、HTTP 与 Spring Boot 接口](week-07/README.md) | 批次 HTTP 接口 | [计划](week-07/plan.md) · [代码](week-07/code/README.md) · [复盘](week-07/review.md) | 待记录 |
| 08 | [分层、参数校验、异常、日志与 Hold/Release](week-08/README.md) | 参数校验与 Hold/Release | [计划](week-08/plan.md) · [代码](week-08/code/README.md) · [复盘](week-08/review.md) | 待记录 |
| 09 | [状态机、规则校验与批次流转](week-09/README.md) | 开工、完工与设备占用 | [计划](week-09/plan.md) · [代码](week-09/code/README.md) · [复盘](week-09/review.md) | 待记录 |
| 10 | [事务一致性与失败回滚](week-10/README.md) | 失败回滚与一致性 | [计划](week-10/plan.md) · [代码](week-10/code/README.md) · [复盘](week-10/review.md) | 待记录 |
| 11 | [拆批、数量守恒、关联与审计](week-11/README.md) | 拆批与晶圆身份追踪 | [计划](week-11/plan.md) · [代码](week-11/code/README.md) · [复盘](week-11/review.md) | 待记录 |
| 12 | [集成、重构、统计和第三阶段验收](week-12/README.md) | 路线流转与统计演示 | [计划](week-12/plan.md) · [代码](week-12/code/README.md) · [复盘](week-12/review.md) | 待记录 |
| 13 | [并发、锁、版本号与资源争用](week-13/README.md) | 并发开工与冲突处理 | [计划](week-13/plan.md) · [代码](week-13/code/README.md) · [复盘](week-13/review.md) | 待记录 |
| 14 | [幂等、超时、重试与消息基础](week-14/README.md) | 重复请求与安全重试 | [计划](week-14/plan.md) · [代码](week-14/code/README.md) · [复盘](week-14/review.md) | 待记录 |
| 15 | [运行、部署基础、监控与故障定位](week-15/README.md) | 启动脚本与故障复现 | [计划](week-15/plan.md) · [代码](week-15/code/README.md) · [复盘](week-15/review.md) | 待记录 |
| 16 | [综合验收、文档与项目答辩](week-16/README.md) | 完整演示和验收记录 | [计划](week-16/plan.md) · [代码](week-16/code/README.md) · [复盘](week-16/review.md) | 待记录 |
<!-- weeks:end -->

## 怎样记录一周

每周独立保存笔记和练习。用 `week-01/` 举例：

```text
week-01/
├── README.md             章节导航、本周目标和下一步
├── plan.md               时间预算、任务与验收标准
├── notes/
│   └── 01-first-program/
│       ├── raw.md        自己的原始想法、问题和材料
│       └── note.md       规范整理、补充解释和纠错
├── code/                 个人练习、独立项目和补充示例
├── summary.md            整周知识总结，适合在线阅读
├── summary.docx          同一份总结的 Word 版
└── review.md             自己的复盘与验收证据
```

1. 先看本周计划，按自己的时间安排。进入对应章写 `raw.md`，把可运行的程序放在当周 `code/`。
2. 整理时按[统一 AI 提示词](AGENTS.md)更新同章 `note.md`，整周有材料后再生成总结。后续周的空框架只表示计划。
3. 用正常输入和失败场景验证练习，将证据写进复盘。确认完成情况后更新[总进度](docs/progress.md)和首页当前周。

跨周功能集中维护在 [Mini MES](mini-mes/README.md) 和 [共用 SQL](sql/README.md)，每周的代码页链接到相应实现或提交。私有草稿放在本机 `.local/inbox/`。

## 工具与参考

[环境](docs/environment.md) · [新增章节和检查](scripts/README.md) · [笔记规范](docs/note-standard.md) · [AI 使用示例](docs/ai-workflow.md) · [Git 同步](docs/git-workflow.md) · [规划原文](docs/plan/README.md)

[术语](docs/glossary.md) · [制造流程](docs/manufacturing.md) · [业务规则](docs/business-rules.md) · [验证场景](docs/verification.md)

## 运行第一个 Java 示例

在克隆后的仓库根目录运行：

```powershell
java -version
javac -version
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\run-week01.ps1
```

预期输出：`Hello, Java 21! Welcome to Mini MES study.`
这只是环境示例，批次管理等练习由本人逐步完成。

## Mini MES 迭代目标

| 周次 | 目标版本 | 目标能力 | 当前状态 |
|---|---|---|---|
| 第 4 周 | V0.1 | 命令行管理批次，文件或 JSON 持久化 | 未开始 |
| 第 8 周 | V0.2 | 数据库、HTTP 接口、校验、日志、Hold/Release | 未开始 |
| 第 12 周 | V0.3 | 路线流转、事务、拆批、履历、基础统计 | 未开始 |
| 第 16 周 | V1.0 | 并发、幂等、运行、故障记录和演示 | 未开始 |

## 教学模型边界

- 少量产品、固定路线、预建设备和配方；一台教学设备同时只加工一个批次。
- 普通流转中每批晶圆使用同一路线，拆批保留单片身份与来源。
- “沉积 → 量测 → 刻蚀”用于软件演示，不代表通用制造工艺顺序。
- 开工占用设备并记履历；完工释放设备并推进步骤。
- Hold 独立于主状态，仅待加工批次允许 Hold/Release；有有效 Hold 时禁止开工。
- 不连接真实设备，不包含完整前端、真实认证、生产排程和消息中间件部署。
- 教学操作人用于审计展示；真实系统应从可信身份上下文取得操作人。
- 业务功能尚未实现，教学规则不能当作真实工厂的统一规则。

公开仓库：[13536309143/java-mes-study](https://github.com/13536309143/java-mes-study)。
