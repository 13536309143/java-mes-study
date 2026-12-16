# 第一周练习核对记录

核对日期：2026-12-11。执行者：AI。环境：JDK 21，`javac --release 21 -encoding UTF-8`，运行输出按 UTF-8 读取。
这些是本轮实际检查记录，不代替本人独立练习或掌握确认。

## 原始材料与保留范围

- [12.7.docx](../1、自己笔记/12.7.docx) 保留原样；七张原图逐张查看，整理按正文出现顺序进行。
- 原 `HelloWorld/src/` 有 23 个 Java 文件，原 `oop/src/` 有 4 个 Java 文件，27 个源文件均能编译。
- 其中带有 main 的入口共 25 个，逐个运行了下表样例，均正常结束；正常结束不等于题目所有边界均已满足。
- [Dog.java](../3、练习代码/oop/src/Dog.java) 与 [teacher.java](../3、练习代码/oop/src/test1/teacher.java) 没有 main，随对应项目编译，由 Test/test 调用。
- 原 Word 和这 27 个源文件处理前后 SHA-256 一致。本轮不覆盖原代码，不移动原 IDEA 项目，不把其 out/.idea 当作学习成果。
- 编译结果与隔离复现材料已归档到仓库外；没有改用原项目的输出目录。

## 原练习与章节对应

| 原入口源码 | 对应知识点 | 样例输入 | 实际输出摘要 |
|---|---|---|---|
| [wjj.test.Demo](../3、练习代码/HelloWorld/src/wjj/test/Demo.java) | [程序结构与注释](01-first-program/note.md) | 无 | Hello World / 111 / 222 / 333 / 444 |
| [wjj.test.Demo1](../3、练习代码/HelloWorld/src/wjj/test/Demo1.java) | [字面量](02-literals/note.md) | 无 | 霸王龙 / 8 / 11.5 / 公 |
| [wjj.test.Demo10](../3、练习代码/HelloWorld/src/wjj/test/Demo10.java) | [数位拆分](05-arithmetic-digits/note.md) | 123 | 请输入一个三位数 / 123 / 3 / 2 / 1 |
| [wjj.test.Demo11](../3、练习代码/HelloWorld/src/wjj/test/Demo11.java) | [秒数换算](05-arithmetic-digits/note.md) | 无 | 1 / 1 / 1 |
| [wjj.test.Demo12](../3、练习代码/HelloWorld/src/wjj/test/Demo12.java) | [字符与强转](06-type-conversions/note.md) | 无 | b |
| [wjj.test.Demo13](../3、练习代码/HelloWorld/src/wjj/test/Demo13.java) | [赋值](07-operators-expressions/note.md) | 无 | 30 / 20 |
| [wjj.test.Demo14](../3、练习代码/HelloWorld/src/wjj/test/Demo14.java) | [比较](07-operators-expressions/note.md) | 1.8, 1.7 | 请输入我的身高： / 请输入我好基友的身高： / true |
| [wjj.test.Demo15](../3、练习代码/HelloWorld/src/wjj/test/Demo15.java) | [区间与逻辑](07-operators-expressions/note.md) | 5 | 请输入一个整数： / true |
| [wjj.test.Demo16](../3、练习代码/HelloWorld/src/wjj/test/Demo16.java) | [成绩判断](08-if-branches/note.md) | 无 | 通过 |
| [wjj.test.Demo17](../3、练习代码/HelloWorld/src/wjj/test/Demo17.java) | [传统 switch](09-switch/note.md) | 3 | 请输入星期数： / 慢走 |
| [wjj.test.Demo18](../3、练习代码/HelloWorld/src/wjj/test/Demo18.java) | [箭头 switch](09-switch/note.md) | 无 | 三 |
| [wjj.test.Demo19](../3、练习代码/HelloWorld/src/wjj/test/Demo19.java) | [空格与星号](11-nested-loops-formatting/note.md) | 无 | ***** /  ***** / ***** |
| [wjj.test.Demo2](../3、练习代码/HelloWorld/src/wjj/test/Demo2.java) | [变量与数据类型](03-variables-types/note.md) | 无 | 130.0 / 108.0 |
| [wjj.test.Demo20](../3、练习代码/HelloWorld/src/wjj/test/Demo20.java) | [九九乘法表](11-nested-loops-formatting/note.md) | 无 | 1*1=1  / 1*2=2 2*2=4  / 1*3=3 2*3=6 3*3=9  / 1*4=4 2*4=8 3*4=12 4*4=16  / 1*5=5 2*5=10 3*5=15 4*5=20 5*5=25  / 1*6=6 2*6=12 3*6=18 4*6=…（仅展示开头） |
| [wjj.test.Demo21](../3、练习代码/HelloWorld/src/wjj/test/Demo21.java) | [数组录入与遍历](12-arrays-basics/note.md) | 1, 2, 3, 4, 5 | 请输入一个整数: / 请输入一个整数: / 请输入一个整数: / 请输入一个整数: / 请输入一个整数: / 1 / 2 / 3 / 4 / 5 |
| [wjj.test.Demo3](../3、练习代码/HelloWorld/src/wjj/test/Demo3.java) | [变量与数据类型](03-variables-types/note.md) | 无 | 1083.3 / 899.3 |
| [wjj.test.Demo4](../3、练习代码/HelloWorld/src/wjj/test/Demo4.java) | [变量与数据类型](03-variables-types/note.md) | 无 | 10 / 10 / 10 / 10 |
| [wjj.test.Demo5](../3、练习代码/HelloWorld/src/wjj/test/Demo5.java) | [变量与数据类型](03-variables-types/note.md) | 无 | 127 / 32767 / 2147483647 / 9223372036854775807 / 3.14 / 2.71828 / A / true |
| [wjj.test.Demo6](../3、练习代码/HelloWorld/src/wjj/test/Demo6.java) | [变量与数据类型](03-variables-types/note.md) | 无 | 28.058325968943315 |
| [wjj.test.Demo7](../3、练习代码/HelloWorld/src/wjj/test/Demo7.java) | [Scanner 求和](04-scanner-input/note.md) | 10, 20 | 请键盘录入第一个整数： / 10 / 请键盘录入第二个整数： / 20 / 30 |
| [wjj.test.Demo8](../3、练习代码/HelloWorld/src/wjj/test/Demo8.java) | [录入小数与公式](04-scanner-input/note.md) | 68.3, 1.78 | 请输入您的体重： / 请输入您的身高： / 21.556621638681982 |
| [wjj.test.Demo9](../3、练习代码/HelloWorld/src/wjj/test/Demo9.java) | [整数/小数运算](05-arithmetic-digits/note.md) | 无 | 13 / 7 / 30 / 3 / 1 / -------------------- / 13.0 / 7.0 / 30.0 / 3.3333333333333335 / 1.0 |
| [wjj.test.HelloWorld](../3、练习代码/HelloWorld/src/wjj/test/HelloWorld.java) | [第一个程序](01-first-program/note.md) | 无 | Hello World |
| [Test](../3、练习代码/oop/src/Test.java) | [Dog 对象](16-classes-objects/note.md) | 无 | 小狗的名字是：小黑, 年龄是：1, 体重是：2.5, 毛发颜色是：黑色 / 小狗的名字是：小白, 年龄是：2, 体重是：3.5, 毛发颜色是：白色 |
| [test1.test](../3、练习代码/oop/src/test1/test.java) | [老师对象行为](18-overloading-behavior/note.md) | 无 | 阿玮 / 18 / 老师在授课 / 老师在吃饭 / 老师在睡觉 |

## 原代码的差异、问题与改进方向

| 位置 | 实际观察 | 建议处理；原文件保留 |
|---|---|---|
| Demo2 | 代码初始余额为 100，注释或 Word 较早版本为 0；输出 130.0、108.0 | 先确认以哪一版需求为准，再同步描述与预期，不混用旧截图 |
| Demo6 | 注释重量与变量值不同 | 按源码值解释此次结果；自行修改时同步注释 |
| Demo7 输入 abc | `InputMismatchException`，进程非零退出 | 统一行读取或 hasNext 校验，并消费非法输入 |
| Demo8 输入 68.3、0 | 输出 Infinity，进程仍正常结束 | 检查除数、有限性及正数前提；这是计算练习，不作健康解释 |
| Demo10 | 输入 123 可拆位；未限制三位正整数 | 先校验 100～999，再使用当前拆分公式 |
| Demo14 | 描述有两个任务，活跃源码只实现比较身高 | 不把另一个任务当成已实现 |
| Demo15 输入 1 或 10 | 两次都输出 false | 原实现是开区间；若题意含端点，改用 >=1 && <=10 |
| Demo16 | main 活跃代码为固定 80 分的通过判断；血量代码被注释 | 分清当前运行代码与参考片段 |
| Demo17 输入 8 | 输出“没有这个星期” | 数字分支兜底存在；非数字恢复仍需另做 |
| Demo19 | 三行前导空格为 2、1、0 | 与递增缩进注释不符；按需求重写空格循环或修正说明 |
| Demo20 | 实际打印九九乘法表，顶部仍是星号图案注释 | 清理复制残留的描述；不影响本次编译，但会误导阅读 |
| Demo21 | 只接收 5 次合法 nextInt | 增加非法输入、EOF 与有效录入计数的处理后再认为可靠 |
| teacher/test 类名 | 当前小写名称合法，25 个入口运行记录包含该调用 | 常规命名改用 Teacher/Test，但本轮不改原类名或 IDE 入口 |

## Word 解释中的重点纠正

- boolean 不按 Java 语言统一规定的“1 字节”记忆；char 是 UTF-16 码元，不是任意一个视觉字符。
- long 字面量不是每一种赋值都必须加 L；拓宽为浮点数也可能损失整数精度。
- case 可使用适用的编译期常量表达式或常量变量；Java 21 的 switch 能力也不只限旧教程类型列表。
- Word 中 `String result = switch...` 的分支实际产生 int；需要统一结果类型。
- Tab 不保证固定空格数，也不是“8 位字节对齐”。
- Java 始终按值传递；引用值的复制不等于 C++ 引用参数。
- 数组随机全区间交换一般不保证均匀排列；原地有序去重需处理空数组并区分有效前缀与物理长度。
- JavaBean 不等于所有描述对象的类；`@NotNull` 不是 Java 21 自带的运行时空值保证。

每项的解释与官方核对链接放在对应章。原文提到的 Collatz、质数等案例还需要范围/溢出/停止条件，未把全部文档片段都声称为可运行项目。

## AI 新增示例的实际结果

六个源文件位于[补充练习区](../3、练习代码/supplements/README.md)，均已编译运行，不覆盖原项目。

### ArrayAlgorithmsDemo

```text
first = 0, count = 2
max = 55
negative max = -2
unique = [1, 2, 3]
empty unique size = 0
shuffled = [1, 3, 2, 5, 4]
```

### InputValidationDemo

输入顺序：空行、abc、超出 int 范围的整数、0、−1、25、q。

```text
请输入晶圆数量（正整数；q 退出）：
请输入 int 范围内的整数
请输入晶圆数量（正整数；q 退出）：
请输入 int 范围内的整数
请输入晶圆数量（正整数；q 退出）：
请输入 int 范围内的整数
请输入晶圆数量（正整数；q 退出）：
晶圆数量必须大于 0
请输入晶圆数量（正整数；q 退出）：
晶圆数量必须大于 0
请输入晶圆数量（正整数；q 退出）：
有效数量：25
请输入晶圆数量（正整数；q 退出）：
已退出
```

### NumericRulesDemo

```text
integer division = 3
cast before division = 3.3333333333333335
cast after division = 3.0
negative remainder = -1
narrow 300 to byte = 44
widening may lose precision = 16777216
ASCII B to lower case = b
concat = 18岁12
short circuit = false, counter = 0
inclusive boundaries = true, true
floating zero = Infinity
```

### ReferenceAndMethodDemo

```text
number = 10
[99, 2, 3]
[99, 2, 3]
[99, 2]
[99, 2, 3]
[]
sum = 30
```

### SwitchExpressionDemo

```text
30
3
冬季
常量变量可以用于 case
```

### TeacherBeanDemo

```text
示例老师: 18
示例老师在授课
```

## 边界与编译错误的隔离验证

- 数组/方法/实体示例：17 项检查通过，包括空数组去重、单元素与全重复去重、负数极值、非法参数拒绝、打乱前后元素保留、除零/操作符/null 拒绝、数组打印参数与年龄/姓名校验。
- 输入示例：直接 EOF、合法输入后 EOF 均正常退出；非法输入系列后仍接受 25，并可用 q 退出。
- Word 类型错误最小复现：`String result` 接 int switch 分支、short 接收 short+short，均得到预期的编译失败。这是验证错误确实存在，不是运行结果通过。
- shuffle 只验证元素保留及固定种子的复现结果；未做统计均匀性实验，等概率解释依据算法设计与随机选择前提。

## 仍需本人完成的部分

- [ ] 按顺序复核 18 章，尤其是原文与 AI 校正有差异的位置。
- [ ] 不照抄完成一个输入校验或数组小需求，并解释失败情况。
- [ ] 在 IDE 中设断点观察循环、数组引用与方法调用。
- [ ] 晶圆制造术语、批次录入菜单与 MES 业务部分按原计划继续，不根据这些 Java 例子自动记为已完成。
- [ ] 本人填写学习投入、真实理解、仍不确定内容，再确认自测与周验收。

以上为 2026-12-11 核对记录。原项目现位于[本周代码](../3、练习代码/README.md)，原文和截图中的旧路径仅用于追溯。

## 2026-12-14 复习勘误

本页补充[周总结](周总结.md)中容易误解的几处内容。下列勘误已在 2026-12-16 并入周总结。

- 第 7 章的表格已修复逻辑或的显示。判断闭区间外的值用 `number < 1 || number > 10`。前置自减先减再取值，后置自减先取旧值再减。
- 第 9 章用字符串做 switch 选择值时，单独的 default 不处理 null。Java 21 可以先判空或显式写 `case null`。在 switch 表达式分支内使用 yield 给出结果，不能直接用 return 跳出该表达式。
- 第 13 章的非降序指每一项都不小于前一项。它能保证相同值连续出现。反过来，`[2,2,1,1]` 里相同值都在一起，却不满足非降序。
- 第 15 章讲的是 JVM 运行时数据区和参数传递。并发中的 Java 内存模型讨论线程之间的可见性与顺序。
- 第 16 章的 Teacher 只定义了 teach 这一项教学行为。第 18 章沿用该类时，先用 `t.setName("小林");` 设置姓名再调用 `t.teach();`，否则会输出“null在授课”。eat 和 sleep 见[原练习的 teacher 类](../3、练习代码/oop/src/test1/teacher.java)。
- 第 20 节的批次统计还要检查累计溢出。两笔数量分别为 2147483647 和 1 时，int 累加会得到 −2147483648。使用 long 从第一笔开始累加，这组数据应得到 2147483648。

## 2026-12-16 · 分集核对与复现

[分集和例程](分集对照.md) · [完整源码](../4、完整代码/README.md)

- 按上表输入重跑 25 个原始入口，另跑 HelloMes 和 6 个补充示例。Demo15 分别输入 1、10 都为 false，Demo8 输入 68.3 和 0 得到 Infinity。重新编译两段错误示例，short 接收两个 short 的加法、String 接收整数 switch 结果均按预期被拒绝。
- 第一周原稿涉及第 7、9～10、12～78、85～87 集的相关知识，不能据此推定每道习题已完成。第 79～84 集补充了 6 个独立算法实例。全部 37 个单文件实例分别编译、运行并保存输出。
- AI 新增 LotSummary 采用 100 条定长数组。空输入或 q 输出零条。空行、零、负数、abc、2147483648 与优先级 4 共 6 次被拒，之后 C 25 1 成功。两笔 2147483647 和 1 合计 2147483648。相同数量保留首笔，101 条时拒绝末笔。
- 实测 JDK 21，编译参数为 `javac --release 21 -encoding UTF-8`，运行产物已归档到仓库外。复核与本人独立完成分开记录。
