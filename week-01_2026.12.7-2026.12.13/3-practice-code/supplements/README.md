# 第一周 AI 补充示例

用于核对原笔记中的语义与边界，不替代本人独立练习。均为本轮新增文件，原 HelloWorld 与 oop 源码保持不变。
适用 JDK 21，标准库即可；默认不需要 Maven、外部注解或预览开关。

| 类 | 目的 |
|---|---|
| `NumericRulesDemo` | 整数除法、类型转换、精度、拼接、短路和区间端点 |
| `InputValidationDemo` | 整行输入、非法数据恢复、q 与 EOF 退出 |
| `SwitchExpressionDemo` | int 结果、多 case、yield 与拒绝条件 |
| `ArrayAlgorithmsDemo` | 首次位置/次数、极值、Fisher–Yates 与有序去重 |
| `ReferenceAndMethodDemo` | 值传递、共享数组、重绑定与前 n 项打印重载 |
| `TeacherBeanDemo` | 封装、无参构造、getter/setter 与实例行为 |

## 编译与运行

在仓库根目录执行 PowerShell 命令：

```powershell
New-Item -ItemType Directory -Force week-01_2026.12.7-2026.12.13/3-practice-code/build/week-01-supplements | Out-Null
$sources = Get-ChildItem week-01_2026.12.7-2026.12.13/3-practice-code/supplements/src -Recurse -Filter *.java
javac --release 21 -encoding UTF-8 -d week-01_2026.12.7-2026.12.13/3-practice-code/build/week-01-supplements $sources.FullName
java -cp week-01_2026.12.7-2026.12.13/3-practice-code/build/week-01-supplements study.week01.NumericRulesDemo
```

把最后的类名改成表中其他类即可。输入校验示例为交互程序：

```powershell
java -cp week-01_2026.12.7-2026.12.13/3-practice-code/build/week-01-supplements study.week01.InputValidationDemo
```

依次尝试空行、abc、超出 int 范围的数字、0、-1、25、q。预期非法行被拒绝且可继续输入，25 被接受，q 退出。
方法示例选择明确拒绝 null 或非法参数；这属于本例契约，不代表所有项目都必须采用相同处理方式。

实际运行记录见[第一周练习核对](../../2-study-notes/week-01-java-notes.md#checks)。
