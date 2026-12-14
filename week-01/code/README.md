# 第 1 周练习

[章节目录](../README.md) · [周计划](../plan.md) · [运行记录与勘误](../practice-review.md)

| 内容 | 源码 | 入口 |
|---|---|---|
| 环境验证 | [src](src/HelloMes.java) | HelloMes |
| 第 1～12 章的基础语法练习 | [HelloWorld](HelloWorld/src/wjj/test/) | wjj.test.HelloWorld、Demo 至 Demo21 |
| 类与对象练习 | [oop](oop/src/) | Test、test1.test |
| 6 个 AI 补充示例 | [supplements](supplements/README.md) | 输入校验、数组算法、值传递等 |

在 IDEA 中可单独打开 `week-01/code/HelloWorld` 或 `week-01/code/oop`。使用 JDK 21，各项目以自己的 `src` 为源码根目录。新增的个人练习可以放在本周的 `code/src/`。

## 从仓库根目录运行

`src/HelloMes.java` 用于验证 JDK。运行：

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\run-week01.ps1
```

上述命令从仓库根目录执行。也可以手工编译、运行：

```powershell
New-Item -ItemType Directory -Force .\build\week-01 | Out-Null
javac --release 21 -encoding UTF-8 -d .\build\week-01 .\week-01\code\src\HelloMes.java
java -cp .\build\week-01 HelloMes
```

## 待本人练习与验收

- [ ] 修改输出内容，并解释类名、文件名和 main 方法。
- [ ] 新建 `LotSummary.java`：输入批次号、晶圆数和优先级，输出摘要。
- [ ] 用循环录入多个批次，统计批次数、晶圆总数和最大晶圆数。
- [ ] 加入菜单和退出选项，练习条件与循环。
- [ ] 验证 0、负数、空白、非数字、正常输入；失败后仍可继续输入。
- [ ] 在 IDE 设置断点，观察变量和循环。

完成后记录运行证据，再更新复盘和进度。示例运行成功不等于完成本周验收。
