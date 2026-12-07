# 学习与运行环境

本仓库统一使用 **JDK 21**。以下是学习环境的最低约定，路径不要求与作者机器相同。

| 工具 | 当前约定 |
|---|---|
| JDK | 21，`java` 与 `javac` 应来自同一 JDK |
| 编码 | UTF-8 |
| 示例运行 | PowerShell；也提供 Java 原生命令 |
| 笔记工具脚本 | Python 3.10+，仅使用标准库 |
| Maven | 第 4 周尝试、第 7 周系统学习；引入时记录实际版本 |
| MySQL / Spring Boot | 按阶段引入，核对 Java 21 兼容性后记录版本 |
| IDE | 自选；项目 SDK 与语言级别设为 21 |

## 检查环境

```powershell
$env:JAVA_HOME
where.exe java
where.exe javac
java -version
javac -version
```

`JAVA_HOME` 指向 JDK 根目录，PATH 优先包含其 `bin` 目录。更新环境后重开终端与 IDE。
Maven 引入后，也要核对 Maven 使用的 JDK。

## 已有运行证据

2026-12-07：作者本机默认 `java` 与 `javac` 均为 21，环境示例 `HelloMes` 已编译运行通过。
这只证明环境示例可运行，不代表本周学习验收已完成。

## 本机配置的保存位置

`.local/` 用于个人机器配置、环境备份与不公开的资料，Git 忽略该目录。
初始化时使用的一次性系统环境切换脚本已移至 `.local/tools/`，公共仓库无需包含或运行它。
