# 本地环境

检查日期：2026-12-07。仓库统一使用 Java 21。

| 工具 | 检查结果 |
|---|---|
| 系统 | Windows / PowerShell |
| JDK 21 | `C:\Program Files\Java\jdk-21` |
| JDK 完整路径验证 | `java 21`，`javac 21` |
| Git | `2.53.0.windows.2` |
| 默认命令解析 | `java` 与 `javac` 均优先指向 JDK 21 的 `bin` 目录 |
| JAVA_HOME | 系统与用户值均为 `C:\Program Files\Java\jdk-21` |
| Maven | 当前 PATH 未找到；第 4 周引入时记录 |
| IDE / MySQL / Spring Boot | 尚未为此仓库配置 |

## 环境调整结果

- 仓库脚本已使用 JDK 21 编译、运行 `HelloMes`，输出符合预期。
- 系统默认 Java 已成功切换为 21；切换结果文件中 `Status` 为 `success`。
- 系统 PATH 首项为 `C:\Program Files\Java\jdk-21\bin`，系统与用户 `JAVA_HOME` 已统一。
- 用户在重新打开的终端确认 `java -version` 与 `javac -version` 均为 21；重新读取持久环境配置后再次验证通过。
- 环境备份位于仓库 `.local/java-environment-before-*.json`，已被 Git 忽略。

当前无需再次切换。将来需要重新应用配置时，在**以管理员身份运行的 PowerShell** 中执行：

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File E:\java-mes-study\scripts\switch-java21.ps1
```

执行后检查 `.local/java21-switch-result.json` 中 `Status` 是否为 `success`，重新打开终端并运行下方命令。旧版本 Java 安装目录仍保留。

## 后续检查命令

```powershell
$env:JAVA_HOME
where.exe java
where.exe javac
java -version
javac -version
```

切换系统环境后，已经打开的终端、IDE、Codex 可能仍保留旧环境，需要完全关闭后重新打开。
IntelliJ IDEA 导入仓库后，将 Project SDK 与语言级别设为 21；启用 Maven 后核对其运行 JDK 也为 21。
