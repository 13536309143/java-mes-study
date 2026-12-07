# 第 1 周练习

[本周详细任务](../../notes/week-01/plan.md)

`src/HelloMes.java` 用于验证 JDK。运行：

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\run-week01.ps1
```

上述命令从仓库根目录执行。也可以手工编译、运行：

```powershell
New-Item -ItemType Directory -Force .\build\week-01 | Out-Null
javac --release 21 -encoding UTF-8 -d .\build\week-01 .\exercises\week-01\src\HelloMes.java
java -cp .\build\week-01 HelloMes
```

## 自己完成的练习

- [ ] 修改输出内容，并解释类名、文件名和 main 方法。
- [ ] 新建 `LotSummary.java`：输入批次号、晶圆数和优先级，输出摘要。
- [ ] 用循环录入多个批次，统计批次数、晶圆总数和最大晶圆数。
- [ ] 加入菜单和退出选项，练习条件与循环。
- [ ] 验证 0、负数、空白、非数字、正常输入；失败后仍可继续输入。
- [ ] 在 IDE 设置断点，观察变量和循环。

完成后记录运行证据，再更新复盘和进度。示例运行成功不等于完成本周验收。
