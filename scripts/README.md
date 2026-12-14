# 仓库工具

所有命令从仓库根目录运行。笔记工具需要 Python 3.10+，仅依赖标准库。

## 验证 Java 环境示例

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\run-week01.ps1
```

脚本使用同一 JDK 的编译器与运行时，要求 Java 21，结果写入被忽略的 `build/week-01/`。
其他系统可以按[第 1 周练习说明](../week-01/code/README.md)中的 `javac` / `java` 命令运行。

## 检查笔记仓库

```powershell
python scripts/check-repo.py
```

检查 Markdown 本地链接、章节配对、唯一编号、来源与状态字段，不运行笔记里的代码或命令，不检查外部链接是否可达。

## 增加新章节或第 17 周

```powershell
python scripts/new-chapter.py --week 17 --slug java-review --title "Java 基础复习"
```

自动分配该周下一个章节编号，创建原始笔记与整理笔记，维护本周和全周目录。
新周会同时建立计划、复盘、notes/、code/src/，并更新学习进度表；已有路径不会被覆盖。
