# 与 AI 协作

## 先写原始笔记

在对应章 `raw.md` 中随便写，不必先排版。最有用的是自己的理解、哪里卡住、运行过的代码、实际输出与资料链接。
不想公开的原文放根目录 `.local/inbox/`，再指定 AI 读取；公开稿仅保留去除私人内容后的知识结论。

## 整理一章的提示词

```text
请先读根目录 AGENTS.md 和 docs/note-standard.md。
然后读 notes/week-01/01-java-environment/raw.md，
按模板整理到同目录 note.md。
保留原始笔记，不代写我的学习经历；标明 AI 补充、纠正依据和待验证内容。
保留 note.md 已有的有效补充，不因为这次只处理一部分原文而覆盖其他内容。
更新必要的目录链接，并检查结构。不要替我勾选掌握状态。
```

可以把路径替换为其他章，也可以明确要求只处理原文中的某一段。

## 换一个 AI 接手

```text
这是我的长期学习仓库。先阅读 AGENTS.md、docs/ai-workflow.md、
docs/note-standard.md 和 docs/progress.md，再阅读我指定的周与章节。
本次任务：<整理原文 / 解释概念 / 检查代码 / 帮我复习>。
本次路径：<章目录或文件>。
```

仓库提供 `CLAUDE.md`、`GEMINI.md`、`.github/copilot-instructions.md` 和 `.cursor/rules/notes.mdc` 作为入口，正文规则只维护在 `AGENTS.md`。
各 AI 产品是否自动加载这些文件，取决于其运行环境；不会读取仓库的聊天工具需要手动附上规则和相关笔记。
不需要把整个仓库一次性塞进对话，只提供规则、当前章和必要依赖。

## 整理后自己确认

阅读 AI 的补充与纠错，自己解释一遍并运行相关练习。本人确认过的掌握结论和实际验证证据，才写入自测、周复盘或总进度。
AI 应记录本次整理范围、来源、执行过的检查与未解决问题，避免下一次接手者猜测。

## 增加章节和后续周次

```powershell
python scripts/new-chapter.py --week 17 --slug java-review --title "Java 基础复习"
python scripts/check-repo.py
```

同一周追加章节时脚本自动选下一个编号。重命名或移动已有章时，同步修正全周目录、周目录与其他引用；保留稳定的章节 ID。
