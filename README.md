# Java 与晶圆厂 MES 长期学习笔记

从 Java 21 与晶圆厂 MES 基础开始，持续积累原始理解、规范笔记、练习代码和项目经验。
前 16 周以学习规划为主线，之后继续增加周次和专题。这个大文件夹就是一个 Git 仓库。

**当前状态：**目录与协作规范已建立；学习开始日期待填写。所有章内笔记都是待记录、待整理的框架，不能当作已学会的内容。

## 平时怎么用

1. 进入[周与章节目录](notes/README.md)，打开当前章的 `raw.md`，自由记录自己的理解、问题、代码和资料。
2. 把原始笔记文件路径交给 AI，并要求先读 [AGENTS.md](AGENTS.md)，再按[笔记规范](docs/note-standard.md)整理到同章 `note.md`。
3. 检查 AI 的纠错与补充，自己运行练习、完成自测，再按实际结果更新[进度](docs/progress.md)与本周复盘。
4. 运行 `python scripts/check-repo.py` 检查结构与链接，按[Git 记录与同步方法](docs/git-workflow.md)保存。

不想公开的原文放 `.local/inbox/`；`notes/` 下的 `raw.md` 与 `note.md` 都属于准备公开的内容。

## 目录结构

```text
java-mes-study/
├── AGENTS.md                 # 所有 AI 的统一协作规则
├── CLAUDE.md / GEMINI.md      # 不同 AI 的规则入口
├── .github/ / .cursor/       # Copilot、Cursor 的规则入口
├── notes/
│   ├── README.md             # 全部周次导航
│   └── week-01/
│       ├── README.md         # 本周章节导航
│       ├── plan.md           # 本周任务
│       ├── review.md         # 本周复盘
│       └── 01-java-environment/
│           ├── raw.md        # 自己写的原始笔记
│           └── note.md       # 按统一规范整理后的笔记
├── templates/                # 新笔记与记录模板
├── docs/                     # 规范、进度、业务规则和来源参考
├── exercises/                # 各周独立代码练习
├── mini-mes/                 # 贯穿项目，随学习逐步实现
├── sql/                      # 后续数据库练习与脚本
├── scripts/                  # 创建章节、检查笔记、运行示例
└── .local/                   # 私有原文、本机配置和备份；不上传
```

## 常用入口

| 入口 | 用途 |
|---|---|
| [第 1 周](notes/week-01/README.md) | 环境、语法和第一个批次程序 |
| [周与章节总目录](notes/README.md) | 按周、按章查找笔记 |
| [笔记规范](docs/note-standard.md) | 命名、格式、状态、来源与修订 |
| [与 AI 协作](docs/ai-workflow.md) | 整理原文、继续学习和换 AI 接手 |
| [学习进度](docs/progress.md) | 实际投入与验收证据 |
| [学习规划原文](docs/plan/README.md) | 规划来源参考 |
| [环境](docs/environment.md) / [工具](scripts/README.md) | Java 21、检查和新增章节 |
| [术语](docs/glossary.md) / [制造](docs/manufacturing.md) | 跨章索引与简短总结，详细内容放章节 |
| [业务规则](docs/business-rules.md) / [验证](docs/verification.md) | Mini MES 教学约定与场景 |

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
