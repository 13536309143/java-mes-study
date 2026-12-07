# Java 与晶圆厂 MES 学习仓库

依据 16 周学习规划，逐步学习 Java 21、SQL、Spring Boot 和晶圆厂 MES 业务，完成 Mini MES：简化晶圆批次管理系统。

当前阶段：仓库初始化。开始日期待填写，所有学习验收均未完成。HelloMes 只是用于验证环境的最小示例。

## 从这里开始

1. 打开 [第 1 周任务](docs/plan/week-01.md)，确认当天目标。
2. 在仓库根目录运行下面的环境示例。
3. 在 `exercises/week-01/` 独立完成练习，在 `mini-mes/` 逐步整合项目。
4. 更新 [总进度](docs/progress.md)、[环境记录](docs/environment.md)和[第 1 周复盘](docs/weekly/week-01.md)。

```powershell
Set-Location E:\java-mes-study
java -version
javac -version
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\run-week01.ps1
```

示例预期输出：`Hello, Java 21! Welcome to Mini MES study.`

运行脚本会优先使用 `JAVA_HOME` 中的 JDK，并要求版本为 21；输出到被 Git 忽略的 `build/week-01/`。

## 目录导航

| 位置 | 用途 |
|---|---|
| [完整规划与每周任务](docs/plan/README.md) | 原文备份和 16 周任务入口 |
| [进度表](docs/progress.md) | 周目标、投入、验收和里程碑 |
| [练习区](exercises/README.md) | 独立 Java、SQL 小练习 |
| [Mini MES](mini-mes/README.md) | 随学习逐步实现的贯穿项目 |
| [SQL](sql/README.md) | 第 5 周开始加入表结构、数据和查询 |
| [术语](docs/glossary.md) / [制造笔记](docs/manufacturing.md) | 制造与 MES 业务理解 |
| [业务规则](docs/business-rules.md) / [验证](docs/verification.md) | 教学约定和验证证据 |
| [记录模板](docs/templates/README.md) | 每日、每周、规则和故障记录 |
| [Git 小抄](docs/git-workflow.md) | 查看、提交和阶段版本 |

## 迭代目标

| 周次 | 目标版本 | 目标能力 | 当前状态 |
|---|---|---|---|
| 第 4 周 | V0.1 | 命令行批次管理，文件或 JSON 持久化 | 未开始 |
| 第 8 周 | V0.2 | 数据库、HTTP 接口、校验、日志、Hold/Release | 未开始 |
| 第 12 周 | V0.3 | 流转、事务、拆批、履历、基础统计 | 未开始 |
| 第 16 周 | V1.0 | 并发、幂等、运行、故障记录和演示 | 未开始 |

Maven 在第 4 周尝试、第 7 周系统学习；MySQL 从第 5 周引入，Spring Boot 从第 7 周引入。引入时核对 Java 21 兼容性并记录实际版本。

## 教学模型边界

- 少量产品、固定路线、预建设备和配方；一台教学设备同时只加工一个批次。
- 普通流转中每批晶圆使用同一路线，拆批保留单片身份与来源。
- “沉积 → 量测 → 刻蚀”仅用于软件流转演示，不代表通用制造工艺顺序。
- 开工占用设备并记履历；完工释放设备并推进步骤。
- Hold 独立于主状态，仅待加工批次允许 Hold/Release；有有效 Hold 时禁止开工。
- 不连接真实设备；不包含完整前端、真实认证、生产排程和消息中间件部署。
- 教学操作人字段用于审计展示；真实系统应从可信身份上下文取得操作人。
- 尚未实现业务功能，不具备生产用途。未实现或未验证的能力不得标记为完成。
