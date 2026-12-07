# 本地环境

检查日期：2026-12-07。仓库统一使用 Java 21。

| 工具 | 检查结果 |
|---|---|
| 系统 | Windows / PowerShell |
| JDK 21 | `C:\Program Files\Java\jdk-21` |
| JDK 完整路径验证 | `java 21`，`javac 21` |
| Git | `2.53.0.windows.2` |
| 默认命令解析 | 调整前 java 指向 Java 8、javac 指向 Java 21；调整结果见下方记录 |
| Maven | 当前 PATH 未找到；第 4 周引入时记录 |
| IDE / MySQL / Spring Boot | 尚未为此仓库配置 |

## 环境调整结果

待完成默认 Java 切换并记录验证结果。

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
