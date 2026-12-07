# 本地脚本

## 运行第 1 周示例

从仓库根目录执行：

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\run-week01.ps1
```

脚本使用同一 JDK 的编译器和运行时，要求 Java 21，输出到 `build/week-01/`。

## 将 Windows 默认 Java 切到 JDK 21

`switch-java21.ps1` 用于这台机器，JDK 路径固定为 `C:\Program Files\Java\jdk-21`。
需要管理员 PowerShell。初始化时第二次系统授权被取消，当前尚未完成系统切换；切换成功后无需重复执行。

在管理员 PowerShell 中运行：

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File E:\java-mes-study\scripts\switch-java21.ps1
```

它会备份原系统与用户环境变量，将 JDK 21 的 `bin` 放在系统 PATH 首位，移除旧 Oracle Java 入口与失效的 JDK 21 `jre/bin` 项，并统一系统和用户 `JAVA_HOME`。其他 PATH 项保留。

备份位于 `.local/java-environment-before-*.json`，执行结果位于 `.local/java21-switch-result.json`，两者均被 Git 忽略。
验证失败时脚本尝试恢复原值。旧 JDK/JRE 安装目录保留，尚未卸载。

切换后重新打开终端和 IDE，检查 `java -version`、`javac -version` 和 `$env:JAVA_HOME`。
