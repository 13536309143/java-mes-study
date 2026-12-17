# 第 01 周　Java 基础、数组与方法

**2026.12.7-2026.12.13**　　Java 21　　18 章　　37 个独立示例

先读概念，手算程序的输出，再用 JDK 21 验证。标有文件名的完整示例可单独保存并运行。课堂片段用于说明语法，原稿和练习代码可通过各章链接查看。

<a id="toc"></a>

## 目录

- [01　第一个 Java 程序、注释与关键字](#ch01)
- [02　字面量与字符、字符串的区别](#ch02)
- [03　变量、作用域与八种基本数据类型](#ch03)
- [04　Scanner 键盘录入与输入校验](#ch04)
- [05　算术运算、数位拆分与时间换算](#ch05)
- [06　自动类型提升与强制类型转换](#ch06)
- [07　字符串拼接、赋值、比较与逻辑运算](#ch07)
- [08　if 分支、嵌套判断与业务边界](#ch08)
- [09　switch 语句、表达式与 yield](#ch09)
- [10　for、while、do-while 与循环控制](#ch10)
- [11　嵌套循环、九九乘法表与制表符](#ch11)
- [12　数组初始化、索引、遍历与默认值](#ch12)
- [13　数组查找、极值、随机打乱与双指针去重](#ch13)
- [14　方法定义、调用与返回结果](#ch14)
- [15　JVM 运行时内存区域与值传递](#ch15)
- [16　类、对象、字段与 JavaBean 入门](#ch16)
- [17　形参、实参、return 与数组打印方法](#ch17)
- [18　方法重载与对象行为调用](#ch18)
- [综合算法练习](#algorithms)
- [综合复习与自测](#recap)
- [练习核对与勘误](#checks)
- [分集、原稿与代码索引](#episodes)
- [Mini MES 教学规则与验证场景](#mes)

这份总结覆盖第一周现有资料涉及的全部 18 个主题。概念以原笔记为基础归纳，边界、纠错与通用最小示例为 AI 补充。它是一份可独立阅读的复习稿，不表示出现过的知识已经全部掌握。

代码用来解释一个明确规则。标注“片段”的内容应放入合适的方法或类中，不是把整份文档直接当成 Java 文件编译。例子中的正常值不代替输入范围、空值与异常检查。

本周知识可以串成一条主线：先把输入读成合适类型的数据，再用表达式计算和分支、循环控制流程；数组组织多个值，方法组织一个功能，类与对象把相关数据和行为放在一起。内存与值传递解释这些操作为什么会互相影响或彼此独立。

| 学习层次 | 需要回答的问题 |
|---|---|
| 程序与数据 | 程序怎样启动？变量中保存什么类型的值？ |
| 输入与运算 | 文本怎样变成数据？表达式产生什么类型与结果？ |
| 控制流程 | 何时选择一条路径？何时重复？怎样停止？ |
| 数组与算法 | 怎样遍历、查找、统计和原地修改一组数据？ |
| 方法与对象 | 输入输出契约是什么？值、引用、字段与行为如何关联？ |

阅读时先看概念，再预测示例结果，最后用“易错点与自测”核对。实际投入时长、独立完成情况和掌握程度由本人补充。

<a id="ch01"></a>

## 01　第一个 Java 程序、注释与关键字

[查看原始记录](../1-personal-notes/01-first-program/raw.md)　W01-C01　12.7.docx P0001～P0048

看懂最小 Java 程序的结构，分清源文件、编译结果、程序入口和控制台输出。

原文覆盖：原文从 IDEA 运行 HelloWorld 开始，接着介绍注释，以及 package、class、main 和 println。

### 从外到内读程序

```java
package wjj.test;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```

- `package wjj.test;` 声明包名。原文中的包由 IDEA 创建，但它仍是 Java 源码的一部分，也能手写。
- `public class HelloWorld` 声明类。常规项目里，公共顶层类 `HelloWorld` 对应 `HelloWorld.java`。
- `main` 是本例入口；`String[] args` 接收启动参数。本周先掌握完整写法，不需要把每个修饰符展开到继承体系。
- `{}` 确定代码块范围；本例里的 `println` 语句按顺序执行。
- `System.out.println` 输出后换行，`System.out.print` 不自动换行。

### 编译与运行是两步

`HelloWorld.java → javac 编译 → HelloWorld.class → java 启动 JVM 执行`。
JDK 提供编译器等开发工具和运行能力；JVM 执行字节码。IDEA 是编辑、构建和调试工具，不替代 JDK。
编译错误先改源码；运行时异常则结合异常类型、类名和行号检查。

### 注释和命名

`//` 到本行末尾是单行注释，`/* ... */` 是多行注释，`/** ... */` 常用于文档注释。
多行注释不能直接嵌套。注释用于解释意图，不能替代实际运行验证。
`class`、`public`、`static`、`void` 是关键字；`main`、`String`、`System` 并非关键字。
类名习惯用大驼峰，变量和方法名用小驼峰；命名规范与编译是否合法要分开理解。

### 课堂练习与验证

原练习：[HelloWorld.java](../3-practice-code/HelloWorld/src/wjj/test/HelloWorld.java)、[Demo.java](../3-practice-code/HelloWorld/src/wjj/test/Demo.java)。
两者已由 AI 在 JDK 21 下编译运行，输出分别为 `Hello World` 和多行打印结果。

从仓库根目录执行以下命令，不写入原 IDEA 的 `out/`：

```powershell
New-Item -ItemType Directory -Force week-01_2026.12.7-2026.12.13/3-practice-code/build/week-01-manual | Out-Null
javac --release 21 -encoding UTF-8 -d week-01_2026.12.7-2026.12.13/3-practice-code/build/week-01-manual week-01_2026.12.7-2026.12.13/3-practice-code/HelloWorld/src/wjj/test/HelloWorld.java
java -cp week-01_2026.12.7-2026.12.13/3-practice-code/build/week-01-manual wjj.test.HelloWorld
```

`-d` 指定字节码输出目录；`-cp` 指定类路径；运行时用包含包名的类名，不加 `.java` 或 `.class`。
独立练习：自己更改一行输出，再分别用命令行和 IDE 运行，并在 IDE 观察断点处的变量。

### 易错点与纠正

原文“所有代码都写在类的大括号里”只适合解释本例的类体；`package`、`import` 正在类体外。
`main` 的存在不把一个类变成 Java 语言中的特殊“测试类”；它只是这个练习的启动入口。

### 复习问题

- 不依赖 IDEA，能说明 `.java` 和 `.class` 分别是什么吗？
- 故意把公共类名与文件名改成不一致，观察编译器指出的位置。

核对资料：[JLS 21 §3.7～3.9：注释、标识符与关键字](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.7)

### 对照写法　从外到内读程序

```java
package study.week01;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```

<a id="ex01"></a>

### 例 01　程序结构、注释与输出

**一行输出从哪里开始执行？**

本书每个文件都有一个同名 public 类。main 是这里的程序入口，方法体内的语句按顺序执行。public 表示公开可访问，static 让入口不依赖事先创建的对象，void 表示不返回结果，args 是字符串数组。

print 输出后不换行，println 追加换行。双斜杠到行尾是注释，斜杠星号和星号斜杠之间可以写多行注释。字符串里的双斜杠只当作文字。

**完整代码**　`Program.java`

```java
public class Program {
    public static void main(String[] args) {
        System.out.print("Java"); // 暂不换行
        /* 第二次输出接着第一段文字 */
        System.out.println(" 21");
        System.out.println("A\tB\n\"完成\"");
    }
}
```

在源码目录运行 `java Program.java`。

**实际输出**

```text
Java 21
A	B
"完成"
```

**动手改一改**　把第一处 print 换成 println，观察 21 移到哪一行。

**参考答案**　第二行。原有的前导空格仍会保留。main 是方法名，String 和 System 是类名，class 才是关键字。

[对应课程第 7,9–10 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=7)

[返回目录](#toc)

<a id="ch02"></a>

## 02　字面量与字符、字符串的区别

[查看原始记录](../1-personal-notes/02-literals/raw.md)　W01-C06　12.7.docx P0049～P0080

根据代码写法判断数据是什么，分清字面量、变量名、字符与字符串。

原文覆盖：原文列出整数、小数、字符串、字符、布尔和 null，并用恐龙信息做打印练习。

### 直接写在源码里的值

| 示例 | 含义 | 本周先记住 |
|---|---|---|
| `18`、`-88` | 常见整数写法 | `18` 这种不带后缀的十进制整数字面量通常是 `int`；负号本身是运算符 |
| `1.93` | 浮点字面量 | 没有 `F` 后缀时默认 `double` |
| `"霸王龙"` | 字符串字面量 | 双引号，类型为 `String` |
| `'公'`、`'A'` | 字符字面量 | 单引号，类型为 `char` |
| `true`、`false` | 布尔字面量 | 小写，不加引号 |
| `null` | 空引用字面量 | 可用于合适的引用类型，不能赋给 `int` 等基本类型 |

### 引号会改变含义

`8` 是数值，`'8'` 是字符，`"8"` 是字符串；输出看着相似，参与运算时并不等价。
变量名如 `age` 不加引号，`"age"` 则打印这三个字母。

`char` 表示一个 UTF-16 码元，并不保证能容纳任意完整 Unicode 字符。一些表情需要两个 `char`。
这一步先正确使用 `'A'`、`'好'`；更完整的 Unicode 处理以后再展开。

### 转义与可读性

`'\n'` 是换行字符，`'\t'` 是制表符，`'\\'` 是反斜杠。源码中的反斜杠是转义语法的一部分。
`""` 是空字符串；`' '` 是一个空格字符；`null` 则表示没有指向对象。三者不能混为一谈。

### 课堂练习与验证

原练习：[Demo1.java](../3-practice-code/HelloWorld/src/wjj/test/Demo1.java)，AI 已运行，依次输出 `霸王龙`、`8`、`11.5`、`公`。

AI 补充练习（下列独立片段尚未单独运行）：

```java
System.out.println(8 + 1);      // 预期 9
System.out.println("8" + 1);    // 预期 81
System.out.println('8' + 1);    // 预期 57：字符参与数值运算
```

可以先预测输出再运行。最后一个例子会在[类型转换](#ch06)解释。

### 易错点与纠正

“字符内容只能有一个”应进一步限定为一个 `char` 可表示的码元或合法转义，不能推广成任意一个视觉字符。
原文把 `null` 称为“空类型”是入门速记；不要写成 `null name;`，也不要把它看成第九种基本类型。

### 复习问题

- `null`、`"null"`、`""` 和 `' '` 各自表示什么？
- 给一个批次号选数据表示方式，并解释为什么不把它当整数做加法。

核对资料：[JLS 21 §3.10：字面量](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.10)；[JLS 21 §4.2.1：char 的含义](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2.1)

### 最小示例：同样是 8，类型可以不同

```java
System.out.println(8 + 1);    // 9：数值相加
System.out.println("8" + 1);  // 81：字符串拼接
System.out.println('8' + 1);  // 57：字符提升为 int 后计算
```

<a id="ex02"></a>

### 例 02　字面量、字符与字符串

**为什么 8、'8' 和 "8" 都能显示 8，和 1 相加却不同？**

字面量是直接写在代码里的值。整数 8 用于数值计算，单引号包围的 '8' 是一个 char，双引号包围的 "8" 是字符串。char 参与普通整数加法时提升为 int，字符 '8' 对应 56。

true 和 false 是布尔字面量，null 表示空引用。声明 String 变量后可以保存 null，但不能在空引用上直接调用方法。空串有长度，长度为零。

**完整代码**　`Literal.java`

```java
public class Literal {
    public static void main(String[] args) {
        System.out.println(8 + 1);
        System.out.println('8' + 1);
        System.out.println("8" + 1);
        String name = null;
        System.out.println(name == null);
        System.out.println("".length());
    }
}
```

在源码目录运行 `java Literal.java`。

**实际输出**

```text
9
57
81
true
0
```

**动手改一改**　怎样把字符 '8' 还原为数字 8？

**参考答案**　验证它在 '0'～'9' 之间后，计算 '8' - '0'。两个字符的编码相差 8。

[对应课程第 12 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=12)

[返回目录](#toc)

<a id="ch03"></a>

## 03　变量、作用域与八种基本数据类型

[查看原始记录](../1-personal-notes/03-variables-types/raw.md)　W01-C02　12.7.docx P0081～P0362

用名字保存会变化的数据，理解声明、初始化、赋值、作用域与类型范围。

原文覆盖：原文包含变量定义、余额与游戏伤害练习、变量注意事项、八种类型和 BMI 公式计算。

### 变量的三个动作

```java
int waferCount;       // 声明局部变量
waferCount = 25;      // 第一次赋值
waferCount = 24;      // 覆盖之前的值
```

`int waferCount = 25;` 则把声明和初始化写在一起。`waferCount = waferCount - 1;` 先计算右侧，再给左侧赋值。
一个变量在某时刻记录一个值，不会自动保存历史变化。要做 MES 履历，需要另设记录机制。

### 原文整理与 AI 校正：类型表

| 类型 | 数值表示位数 | 主要范围或用途 |
|---|---|---|
| `byte` | 8 | −128～127 |
| `short` | 16 | −32768～32767 |
| `int` | 32 | −2³¹～2³¹−1 |
| `long` | 64 | −2⁶³～2⁶³−1；较大整数字面量用 `L` |
| `float` | 32 | 二进制浮点，约 6～7 位十进制有效数字；字面量常用 `F` |
| `double` | 64 | 二进制浮点，约 15～16 位十进制有效数字 |
| `char` | 16 | 0～65535，UTF-16 码元 |
| `boolean` | 不按固定语言级字节数填写 | 只有 `true` / `false` |

这些是数值表示位数，不是计算整个对象、数组或局部变量实际内存占用的公式。
浮点数还有正负零、无穷大、NaN 与非正规数；“最小值到最大值的连续实数区间”不是准确模型。

### 局部变量与字段不同

方法内的局部变量在读取前必须被明确赋值；数组元素和对象字段则有默认初始化规则。
局部变量名不能在重叠的局部作用域中重复声明；不同方法里的局部变量可以同名。
`{}` 用于帮助判断名字在哪段代码可用，不等于“所有不同花括号里都一定允许重名”。

`long count = 100;` 合法，右侧 `int` 可拓宽；超出 `int` 的十进制字面量通常要写 `L`。
金额、精确测量等实际业务不要直接套用示例中的 `double` 余额模型；本章余额例子只练赋值与加减。

### 课堂练习与验证

原练习：[Demo2](../3-practice-code/HelloWorld/src/wjj/test/Demo2.java)、[Demo3](../3-practice-code/HelloWorld/src/wjj/test/Demo3.java)、[Demo4](../3-practice-code/HelloWorld/src/wjj/test/Demo4.java)、[Demo5](../3-practice-code/HelloWorld/src/wjj/test/Demo5.java)、[Demo6](../3-practice-code/HelloWorld/src/wjj/test/Demo6.java)，均已由 AI 编译运行。

- `Demo2` 当前源码初始值为 100、10、20，实际输出 `130.0`、`108.0`；Word 较早版本初始值为 0，截图输出 `30.0`。这是版本差异，不能混用预期。
- `Demo3` 演示先算伤害再更新剩余量，实际两行输出 `1083.3`、`899.3`。
- `Demo4` 连续赋值后四个值都是 10；实际开发优先可读的逐行初始化。
- `Demo6` 注释中的重量与变量值不同，运行按变量 `88.9` 计算。这里仅检查公式与代码，不作健康判断。

AI 补充练习：分别写一个未初始化局部变量、一个未手动赋值的对象字段，观察前者编译报错、后者具有默认值。

### 易错点与纠正

原文“boolean 1 个字节”不能作为 Java 语言的统一保证，应改为只掌握两个逻辑值。
“double 范围最大”不等于能够精确保存任意 long；范围和精度是两回事。
变量名 `a/b/c` 适合短小演示，项目中改用 `waferCount`、`priority` 等能表达含义的名字。

### 复习问题

- 能解释 `a = a + 10` 为什么不是数学等式吗？
- 为批次号、晶圆数量和设备是否空闲分别选类型，并说明理由。

核对资料：[JLS 21 §4.2 与 §4.12：基本类型、变量与初值](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.12.5)；[JLS 21 §5.1.2：拓宽转换也可能损失精度](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.2)

<a id="ex03"></a>

### 例 03　声明、赋值、标识符和作用域

**账户余额先增加再扣减，哪一步的值会被保留？**

变量有类型、名称和当前值。等号右边先求值，再将结果存回左边。int balance = 10 建立初始值，balance = balance + 5 使用的是更新前的 10。

局部变量在读取前必须明确赋值。代码块内声明的 fee 只在块内有效。标识符应表达用途，不能用数字开头、不能用保留关键字，类名常用大驼峰，变量名用小驼峰。

**完整代码**　`Variable.java`

```java
public class Variable {
    public static void main(String[] args) {
        int balance = 10;
        balance = balance + 5;
        {
            int fee = 2;
            balance -= fee;
        }
        System.out.println(balance);
    }
}
```

在源码目录运行 `java Variable.java`。

**实际输出**

```text
13
```

**动手改一改**　把最后一行改为打印 fee，为什么编译失败？

**参考答案**　离开右花括号后，局部变量 fee 已不在作用域中。若后续还要用它，应在外层声明。

[对应课程第 13–15,19 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=13)

<a id="ex04"></a>

### 例 04　八种基本类型、范围与溢出

**怎样为数量、金额示例、字符和状态挑类型？**

整数 byte、short、int、long 分别是 8、16、32、64 位有符号数。n 位有符号整数的范围是 −2^(n−1) 到 2^(n−1)−1。例如 byte 的范围为 −128～127。

float 和 double 分别是 32、64 位浮点数，注意精度；char 表示 16 位 UTF-16 码元；boolean 只表示真或假。不要假定 boolean 的内存占用。较大的 long 字面量加 L，float 字面量加 F。编号若含前导零，应保留为 String。

**完整代码**　`Types.java`

```java
public class Types {
    public static void main(String[] args) {
        byte level = 127;
        short count = 300;
        int max = Integer.MAX_VALUE;
        long total = 3_000_000_000L;
        float rate = 1.5F;
        double price = 2.75;
        char grade = 'A';
        boolean ok = true;
        System.out.println(level + " " + count + " " + total);
        System.out.println(rate + " " + price + " " + grade + " " + ok);
        System.out.println(max + 1);
        System.out.println((long) max + 1);
    }
}
```

在源码目录运行 `java Types.java`。

**实际输出**

```text
127 300 3000000000
1.5 2.75 A true
-2147483648
2147483648
```

**动手改一改**　为什么 long x = max + 1 仍得到负数？

**参考答案**　右边先按 int 加法溢出，之后才转换成 long。要在加法前扩大至少一个操作数，例如 max + 1L。

[对应课程第 16–17 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=16)

[返回目录](#toc)

<a id="ch04"></a>

## 04　Scanner 键盘录入与输入校验

[查看原始记录](../1-personal-notes/04-scanner-input/raw.md)　W01-C07　12.7.docx P0363～P0496

把控制台文本变成程序数据，并在错误输入后继续接收下一次输入。

原文覆盖：原文以“找到 Scanner 并让它干活”说明录入整数、小数、字符串，随后练习求和与公式输入。

### 导入、创建、读取

```java
import java.util.Scanner;
// 以下语句写在方法体中
Scanner scanner = new Scanner(System.in);
int count = scanner.nextInt();
```

`import` 让源码可以使用简写类名，不是“安装 Scanner”。`System.in` 是标准输入；一个控制台练习通常复用一个 Scanner。

| 方法 | 读取含义 | 常见问题 |
|---|---|---|
| `nextInt()` | 下一个整数 token | `abc` 或超出 int 范围会失败 |
| `nextDouble()` | 下一个可解析为 double 的 token | 仍需检查业务范围和有限性 |
| `next()` | 下一个非空白 token | 不能读取带空格的完整一句话 |
| `nextLine()` | 当前行剩余文本 | 前一次 token 读取可能留下换行 |

### 解析合法不等于业务合法

晶圆数量 `-3` 能解析为整数，但不符合“必须大于 0”的教学规则。
`hasNextInt()` 可先判断下个 token；判断失败后必须消费非法 token，否则循环会反复读同一份错误输入。
另外要区分“输入不合法”和“输入流已经结束”，EOF 后不应无限重试。

整行读取再 `trim()`、`Integer.parseInt()`，能统一处理空行、非数字和整数溢出。
补充示例用一小段 `try/catch` 处理解析错误；异常体系将在后续章节系统学习。

### 关闭谁创建的输入源

关闭包装 `System.in` 的 Scanner 也会关闭底层输入。独立程序结束时可以关闭；共享工具方法不要随手关闭传入的 Scanner。
不要在一个程序里创建多个 Scanner 争用同一个 `System.in`。

### 课堂练习与验证

原练习：[Demo7.java](../3-practice-code/HelloWorld/src/wjj/test/Demo7.java)、[Demo8.java](../3-practice-code/HelloWorld/src/wjj/test/Demo8.java)。
AI 运行 `Demo7`，输入 10、20，最后得到 30；输入 `abc` 时出现 `InputMismatchException`。
`Demo8` 输入正常数据可以计算，身高输入 0 时产生 `Infinity`，说明仍缺业务检查。

AI 补充：[InputValidationDemo.java](../3-practice-code/supplements/src/study/week01/InputValidationDemo.java)。
该示例逐行读取，拒绝空行、非数字、超出 int 范围、0 与负数，接受后仍可继续输入，并支持 `q` 与 EOF 退出。
具体运行结果见[练习核对记录](#checks)。

### 易错点与纠正

不能只把 `nextInt()` 包进无限循环，却不消费非法输入。
`nextInt()` 后立即 `nextLine()` 读到空文本，通常是剩余换行，不是 Scanner 随机失效。
`double` 可出现 `NaN` 与无穷大；若用于必须是有限正数的教学输入，可检查 `Double.isFinite(value) && value > 0`。

### 复习问题

- 为什么输入 -3 与 abc 应归为两种不同的错误？
- 连续输入空行、abc、0、-1、25、q，说明每一步程序为什么能继续或退出。

核对资料：[Java 21 Scanner API：token、读取方法与 close](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Scanner.html)

### 最小示例：错误输入后继续读取

下面是方法体片段，需要导入 `java.util.Scanner`。整行读取、解析、业务校验分开处理。

```java
Scanner scanner = new Scanner(System.in);
while (scanner.hasNextLine()) {       // EOF 时结束
    String text = scanner.nextLine().trim();
    if (text.equalsIgnoreCase("q")) break;
    try {
        int count = Integer.parseInt(text);
        if (count <= 0) {
            System.out.println("数量必须大于 0");
            continue;
        }
        System.out.println("有效数量：" + count);
    } catch (NumberFormatException exception) {
        System.out.println("请输入 int 范围内的整数");
    }
}
// 只有独立程序全部结束、不再读取时才关闭共享输入。
```

`abc`、空行、超出 int 范围的数字属于解析失败；0 和负数属于业务校验失败。两类错误都不能被当作有效输入。

<a id="ex05"></a>

### 例 05　键盘录入、分隔符与换行

**连续读取两个整数和一行文字时，为什么读到了空串？**

Scanner.nextInt() 读取下一个整数，通常停在其后的分隔符前。nextLine() 从当前处读取本行剩余内容并越过行分隔符。两个整数后立刻换行时，本行剩余长度为 0。

本题规定第一行放两个合法整数，第二行放姓名。先单独消费行尾，再读取姓名。若姓名和数字在同一行，应保留第一次 nextLine 的结果。一个程序共享一个标准输入读取器。

**完整代码**　`ScannerInput.java`

```java
import java.util.*;

public class ScannerInput {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        String rest = in.nextLine();
        String name = in.nextLine();
        System.out.println(rest.length());
        System.out.println(name + " " + ((long) a + b));
    }
}
```

在源码目录运行 `java ScannerInput.java`。

示例输入

```text
10 20
小林
```

**实际输出**

```text
0
小林 30
```

**动手改一改**　第二个数字后多打两个空格会怎样？

**参考答案**　rest 含两个空格，长度变为 2。若要处理非数字输入，见下一节的整行解析。

[对应课程第 20–21 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=20)

<a id="ex06"></a>

### 例 06　整行解析、非法输入与结束条件

**输错一次后，怎样让程序继续接收下一行？**

每轮先用 hasNextLine 判断输入是否结束，再读取整行。这样错误文本也已被消费。strip 去掉首尾空白，parseInt 尝试把文本转成 int。格式不合法或超出范围都会触发 NumberFormatException。

能转换为整数只说明格式正确。数量必须大于零是另一条业务规则。遇到 q 主动结束，文件结束时循环自然退出。这里先使用循环和异常处理，后面再分解控制流程。

**完整代码**　`Retry.java`

```java
import java.util.*;

public class Retry {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String text = in.nextLine().strip();
            if (text.equalsIgnoreCase("q")) break;
            try {
                int n = Integer.parseInt(text);
                System.out.println(n > 0 ? "收到 " + n : "需要正数");
            } catch (NumberFormatException e) {
                System.out.println("请重输整数");
            }
        }
    }
}
```

在源码目录运行 `java Retry.java`。

示例输入

```text
abc
0
25
q
```

**实际输出**

```text
请重输整数
需要正数
收到 25
```

**动手改一改**　先输 2147483648 再输 1，能继续吗？

**参考答案**　第一行超过 int 范围，打印重输提示。第二行仍能得到“收到 1”。

[对应课程第 20–22 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=20)

[返回目录](#toc)

<a id="ch05"></a>

## 05　算术运算、数位拆分与时间换算

[查看原始记录](../1-personal-notes/05-arithmetic-digits/raw.md)　W01-C08　12.7.docx P0497～P0610

根据操作数类型推断计算结果，用整除和余数拆出分组与剩余部分。

原文覆盖：原文按整数/小数运算、拆三位数、秒数转时分秒的顺序练习 +、-、*、/、%。

### 原文整理与 AI 补充：先看两侧是什么类型

`10 / 3` 的结果是 3；`10.0 / 3` 的结果是近似小数。整数除法向 0 截断，所以 `-10 / 3` 是 −3。
对本章的整数取余，`-10 % 3` 是 −1；不要直接把负数余数当成一定非负的数学模。

`double result = 10 / 3;` 得到 3.0，因为先做整数除法。
想保留小数，应在运算前写 `(double) 10 / 3`；`(double) (10 / 3)` 已经来不及恢复被截去的部分。

整数除以 0 会失败；浮点除以 0 可能产生无穷大或 NaN。浮点数也可能有二进制表示误差。
业务程序应检查输入，不应把“程序没有抛异常”当成计算合理。

### 三位数拆分

对 100～999 的正整数 `number`：

```java
int units = number % 10;
int tens = number / 10 % 10;
int hundreds = number / 100;
```

`/ 10` 去掉末位，`% 10` 取当前末位。先写清正三位数前提；如果放任负数或四位数输入，含义会改变。

### 秒数换算

```java
int hours = seconds / 3600;
int minutes = seconds % 3600 / 60;
int remainingSeconds = seconds % 60;
```

适用于非负总秒数，小时允许超过 23。`3661` 得到 `1 1 1`，`7220` 得到 `2 0 20`。
Word 图片的输入上限为 10⁸，`int` 足够；如果需求改成更大累计时长，再核对范围。

### 课堂练习与验证

原练习：[Demo9](../3-practice-code/HelloWorld/src/wjj/test/Demo9.java)、[Demo10](../3-practice-code/HelloWorld/src/wjj/test/Demo10.java)、[Demo11](../3-practice-code/HelloWorld/src/wjj/test/Demo11.java)，均已由 AI 运行。
`Demo10` 输入 123，除回显外依次打印个位 3、十位 2、百位 1；当前版本没有验证“三位数”前提。
`Demo11` 固定 3661 秒，输出三行 1。

AI 补充：[NumericRulesDemo](../3-practice-code/supplements/src/study/week01/NumericRulesDemo.java)比较除法前后强转、负数余数和浮点除零。
建议自测秒数 0、59、60、3599、3600，不只检查一般输入。

### 易错点与纠正

“其他运算与数学完全一样”过于宽泛：整数有范围限制，浮点有舍入，整除有截断，负余数也要按语言规则理解。
`a * b` 先按操作数类型计算；最后赋给 long 不会自动修复已经发生的 int 溢出，必要时在乘法前提升。
本章涉及的 `/` 和 `%` 同优先级、从左到右结合；含义不清时加括号。

### 复习问题

- `10 / 3`、`10.0 / 3`、`(double)(10 / 3)` 为什么不同？
- 解释“总秒数 % 3600 / 60”为什么不用再减一次小时数。

核对资料：[JLS 21 §15.17：乘除与余数](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.17)

<a id="ex07"></a>

### 例 07　浮点公式与输入前提

**公式中有平方和除法，为什么先检查分母？**

原稿用体重除以身高的平方练习读取浮点数。本例输入单位为千克、米，只演示计算。用括号把分母作为整体，先乘后除。若写成 w / h * h，则按从左到右的顺序先除再乘。

浮点数除以零可能得到无穷大或 NaN。检查输入能否解析、是否有限且大于零，再检查结果。固定 Locale.ROOT 可让十进制小数点和输出格式一致。

**完整代码**　`Formula.java`

```java
import java.util.*;

public class Formula {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in).useLocale(Locale.ROOT);
        if (!in.hasNextDouble()) return;
        double w = in.nextDouble();
        if (!in.hasNextDouble()) return;
        double h = in.nextDouble();
        if (!Double.isFinite(w) || !Double.isFinite(h) || w <= 0 || h <= 0) {
            System.out.println("无效输入");
            return;
        }
        double value = w / (h * h);
        if (Double.isFinite(value) && value > 0) System.out.printf(Locale.ROOT, "%.2f%n", value);
        else System.out.println("超出范围");
    }
}
```

在源码目录运行 `java Formula.java`。

示例输入

```text
80 2
```

**实际输出**

```text
20.00
```

**动手改一改**　把第二个数改成 0，结果是什么？

**参考答案**　在除法之前就输出“无效输入”。两个输入无法解析时本例直接结束。

[对应课程第 18,22 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=18)

<a id="ex08"></a>

### 例 08　整数除法、取余与数位拆分

**如何从 738 取出百位、十位、个位？**

整数相除向零截断，取余保留除不尽的部分。738 / 10 得 73，继续对 10 取余就留下十位 3。最低位直接取余，最高位可用除法去掉后两位。

例子限定在三位正整数。10 / 3 先给出 3，再赋给 double 也只有 3.0。要得到小数，除法发生前至少一边要是浮点数。整数除以零会抛异常。

**完整代码**　`Digits.java`

```java
public class Digits {
    public static void main(String[] args) {
        int n = 738;
        if (n < 100 || n > 999) return;
        System.out.println(n / 100);
        System.out.println(n / 10 % 10);
        System.out.println(n % 10);
        System.out.println(-10 / 3 + " " + -10 % 3);
    }
}
```

在源码目录运行 `java Digits.java`。

**实际输出**

```text
7
3
8
-3 -1
```

**动手改一改**　输入 105 时十位会丢吗？

**参考答案**　不会，105 / 10 得 10，10 % 10 得 0。负数取余的符号要注意被除数。

[对应课程第 23–24 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=23)

<a id="ex09"></a>

### 例 09　整除和余数的组合应用

**把总秒数转换成时、分、秒，为什么分钟还要取余？**

总分钟数含有整小时。先用总秒数除以 3600 得小时，再把剩余秒数除以 60 得分钟。最后对 60 取余得到秒。小时允许超过 23，因为这里计算持续时间。

也可写 seconds / 60 % 60。检查结果时，用小时乘 3600 加上分钟乘 60 和秒，应当回到原数。0 和 3599 能检验起点及进位前的边界。

**易错点**　Demo11 的计算和输出正确。注释中的 3661 % 3600 应直接写成 61，商 1 来自 3661 / 3600。

**完整代码**　`TimeParts.java`

```java
public class TimeParts {
    public static void main(String[] args) {
        int seconds = 3661;
        int h = seconds / 3600;
        int m = seconds % 3600 / 60;
        int s = seconds % 60;
        System.out.println(h + " " + m + " " + s);
        System.out.println(h * 3600 + m * 60 + s);
    }
}
```

在源码目录运行 `java TimeParts.java`。

**实际输出**

```text
1 1 1
3661
```

**动手改一改**　把输入改为 90061，为什么不能给小时再对 24 取余？

**参考答案**　持续时间是 25 小时 1 分 1 秒。对 24 取余会丢掉完整的一天。

[对应课程第 25 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=25)

[返回目录](#toc)

<a id="ch06"></a>

## 06　自动类型提升与强制类型转换

[查看原始记录](../1-personal-notes/06-type-conversions/raw.md)　W01-C09　12.7.docx P0611～P0701

解释为什么看起来放得下的结果仍报类型错误，以及强转会失去什么。

原文覆盖：原文介绍 byte/short 运算提升、强制转换括号、300 转 byte，以及字符大小写转换。

### 原文整理与 AI 补充：表达式也有类型

常见二元数值运算中，`byte`、`short`、`char` 会提升到 `int`；随后通常按 `double`、`float`、`long`、`int` 中适用的类型运算。
这条规则不能直接套给所有运算符或所有赋值场景。

```java
short a = 100;
short b = 200;
int sum = a + b;             // 合法，表达式类型为 int
short small = (short)(a+b);  // 此例 300 在 short 范围内
byte wrapped = (byte)(a+b); // 此例结果为 44
```

`short sum = a + b;` 会编译失败。赋值时，能表示目标类型的某些整型常量表达式是特殊情况，例如 `byte n = 10;` 合法。

### 拓宽不是“绝不失真”

`long → float` 在语法上可以自动转换，但某些整数会被舍入。
补充示例把 16777217L 转 float 后再转回 long，得到 16777216。
表示范围更大不代表相同的整数精确度；不要只背一条“大类型接小类型”的线。

### 强转整体结果

`(byte)(a + b)` 与 `(byte)a + b` 不同。后者先转 `a`，再参与加法，结果仍通常为 int。
`(int) 3.9` 得到 3，不是四舍五入；`(int) -3.9` 得到 −3。
强转是明确要求语言执行转换，不是自动验证值是否满足业务限制。

### 原文整理与限制：字符加 32

`(char)('B' + 32)` 得到 `'b'`，因为基本拉丁大写字母与小写字母的码值相差 32。
这个技巧仅适用于已确认处于 `'A'..'Z'` 的输入，不能处理所有语言的大小写。
通用字符转换应优先了解 `Character.toLowerCase`；字符串大小写还有地区相关规则，本周先标记扩展。

### 课堂练习与验证

原练习：[Demo12.java](../3-practice-code/HelloWorld/src/wjj/test/Demo12.java)已由 AI 运行，输出 `b`。
原文的 short 加法类型错误与 `String result = switch...` 错误会在[练习核对记录](#checks)保留独立复现结论。

AI 补充：[NumericRulesDemo.java](../3-practice-code/supplements/src/study/week01/NumericRulesDemo.java)，其中强转 300 到 byte 输出 44。
建议先写下 byte 的取值范围，再说明为什么 44 不是“正常保留了 300”。

### 易错点与纠正

类型提升链中的 char 不是“先转 short 再转 int”；char 与 short 的符号和范围不同。
不能把强转当作防溢出办法；应先检查范围、选择适合的类型，再决定是否转换。
原文的数值类型范围排列是速记，不是完整的转换关系，也不适用于 boolean。

### 复习问题

- 为什么 `byte a=10,b=20; byte c=a+b;` 不行，而某些常量赋值可以？
- 解释“拓宽后精度损失”与“窄化后只留低位”的区别。

核对资料：[JLS 21 §5.1.2～5.1.3、§5.6：转换与数值提升](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.6)

<a id="ex10"></a>

### 例 10　自动提升、强制转换与字符运算

**两个 short 相加，结果还能直接给 short 吗？**

普通算术中，byte、short 和 char 通常先提升到 int。即使计算结果 300 能放进 short，变量相加的表达式类型仍为 int。强转要包住整个表达式，并先确认范围。

转成更宽的浮点类型也可能丢精度。16777217 转成 float 后再转回 int 就少 1。字符 'A' 加 1 得数值 66，转回 char 显示 B。字符加固定偏移量只适用于已知编码范围。

**完整代码**　`Conversion.java`

```java
public class Conversion {
    public static void main(String[] args) {
        short a = 100, b = 200;
        int sum = a + b;
        if (sum >= Short.MIN_VALUE && sum <= Short.MAX_VALUE) {
            short safe = (short) sum;
            System.out.println(safe);
        }
        System.out.println((byte) 130);
        System.out.println((int) (float) 16777217);
        System.out.println((char) ('A' + 1));
    }
}
```

在源码目录运行 `java Conversion.java`。

**实际输出**

```text
300
-126
16777216
B
```

**动手改一改**　(byte) a + b 与 (byte) (a + b) 一样吗？

**参考答案**　前者只转 a，做加法时又提升为 int。后者把和转成 byte，300 会变成 44。

[对应课程第 26,27 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=26)

[返回目录](#toc)

<a id="ch07"></a>

## 07　字符串拼接、赋值、比较与逻辑运算

[查看原始记录](../1-personal-notes/07-operators-expressions/raw.md)　W01-C10　12.7.docx P0702～P0959

读出一个表达式的值与副作用，正确表达范围、组合条件与二选一结果。

原文覆盖：原文依次记录字符串加号、自增自减、赋值、比较、逻辑、短路、三元表达式和优先级。

### 字符串加号从左往右看

`10 + 8 + "岁"` 得到 `"18岁"`；继续 `+ 1 + 2` 得到 `"18岁12"`。
需要加数时写括号：`10 + 8 + "岁" + (1 + 2)`。
这里讨论的是 `+` 的拼接含义；字符串还有许多方法，并非“字符串只能进行一种操作”。

### 赋值、自增

`a++` 与 `++a` 都会让 a 加一；单独作为语句时结果相同，放进表达式时，前者使用旧值、后者使用新值。
自减同理。a 为 3 时，a-- 取 3，--a 取 2（分别从 3 开始）。
`a += b` 带有隐式转换语义，不能在所有类型上简单等同于源码替换 `a = a + b`。
例如 `byte x=1; x+=1;` 合法，而直接 `x=x+1;` 涉及 int 到 byte 的转换问题。

### 原文整理与 AI 校正：关系、区间、短路

关系运算结果是 boolean；`=` 是赋值，`==` 才是相等判断。
数字比较与字符串内容比较要区分；字符串内容通常使用 `equals`，并注意空引用。

| 要表达的意思 | 推荐写法 |
|---|---|
| 闭区间 [1,10] | `number >= 1 && number <= 10` |
| 开区间 (1,10) | `number > 1 && number < 10` |
| 不在闭区间 [1,10] | `number < 1 \|\| number > 10` |
| 非空且有文本 | `text != null && !text.isBlank()` |

对 boolean，`&`、`|` 会计算两边，`&&`、`||` 具有短路行为；对整数，`&`、`|` 还可用于位运算。
`&&` 左边为 false 时跳过右边，`||` 左边为 true 时跳过右边。`!` 取反；异或 `^` 本周了解即可。

### 三元与优先级

`int max = a > b ? a : b;` 从两个值中选择一个，不是任意 if-else 代码块的等价替代物。
本周掌握简化顺序：括号 → 算术 → 比较 → 逻辑 → 三元 → 赋值。
该顺序是入门摘要，不覆盖所有细节；遇到混合表达式先用括号写清意图。

### 课堂练习与验证

原练习：[Demo13](../3-practice-code/HelloWorld/src/wjj/test/Demo13.java)、[Demo14](../3-practice-code/HelloWorld/src/wjj/test/Demo14.java)、[Demo15](../3-practice-code/HelloWorld/src/wjj/test/Demo15.java)。
AI 运行 `Demo13`，结果 a 为 30，b 为 20。`Demo15` 输入 1 或 10 都输出 false，原因是源码实现了开区间，而描述“1～10”没有说明是否包含端点。
若题意为包含 1、10，建议使用上表闭区间写法，原代码保留供对照。

Word 还有四位回文数、包含 7 或 7 的倍数案例，可用本章的 `&&`、`||` 自己重新实现；尚未把这些文字片段当成原项目已完成的类。
AI 补充：[NumericRulesDemo](../3-practice-code/supplements/src/study/week01/NumericRulesDemo.java)核对短路计数和闭区间端点。

### 易错点与纠正

原文一处“不在 1～10”使用 `<=1 || >=10`，另一处使用 `<1 || >10`；它们针对不同区间，需先明确需求。
不能把 `1 <= n <= 10` 当 Java 的连写区间判断。
不要依赖一串 `i++` 的技巧题提高业务代码复杂度；先让条件可读。

### 复习问题

- `text != null && ...` 换成单个 & 为什么可能出错？
- 测试 0、1、2、9、10、11，分别列出开区间与闭区间结果。

核对资料：[JLS 21 §15.18、§15.23～15.26：拼接、逻辑与赋值](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.23)

<a id="ex11"></a>

### 例 11　加法与字符串拼接

**同样有两个数字和一段文字，为什么会输出 12 或 3？**

加号按左结合解析。1 + 2 先完成加法，遇到后面的字符串才转换成文本。若一开始左侧就是字符串，后续两个加号都用于拼接。

括号能明确表达先求和的意图。两个 char 用加号时会按数值运算，要输出连续字符可以先给出空串。

**完整代码**　`Concat.java`

```java
public class Concat {
    public static void main(String[] args) {
        System.out.println(1 + 2 + "个");
        System.out.println("数量" + 1 + 2);
        System.out.println("数量" + (1 + 2));
        System.out.println('A' + 'B');
        System.out.println("" + 'A' + 'B');
    }
}
```

在源码目录运行 `java Concat.java`。

**实际输出**

```text
3个
数量12
数量3
131
AB
```

**动手改一改**　"结果" + 2 * 3 会给出什么？

**参考答案**　乘法优先于加法，所以先算 6，再拼成“结果6”。

[对应课程第 28 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=28)

<a id="ex12"></a>

### 例 12　自增、自减与复合赋值

**赋值时读到的是更新前还是更新后的值？**

后置 x++ 先交出旧值再加一，前置 ++x 先加一再交出新值。自减同理。独立写成一条语句时，两种写法对 x 的最终影响相同。

复合赋值包含向左侧类型的转换。byte 的 127 加 1 后转回 byte 得 −128。这也解释了为什么 b += 1 能编译而 b = b + 1 通常不能。

**完整代码**　`Update.java`

```java
public class Update {
    public static void main(String[] args) {
        int x = 3;
        int before = x++;
        int after = ++x;
        System.out.println(before + " " + after + " " + x);
        System.out.println(x--);
        System.out.println(--x);
        byte b = 127;
        b += 1;
        System.out.println(b);
    }
}
```

在源码目录运行 `java Update.java`。

**实际输出**

```text
3 5 5
5
3
-128
```

**动手改一改**　把 x++ 独立出来再赋值，如何保留旧含义？

**参考答案**　先写 int before = x，再写 x++。复杂表达式拆开后更容易检查每一步。

[对应课程第 29–30 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=29)

<a id="ex13"></a>

### 例 13　关系、逻辑、短路与三元表达式

**如何同时判断区间和除法是否安全？**

比较产生 boolean。闭区间 1～10 要同时满足下界和上界，区间外只要违反任一条件。不能连写 1 <= n <= 10，因为第一次比较已得到布尔值。

&& 左边为假就跳过右边，



 左边为真就跳过右边。布尔 & 和竖线单写时两边都求值，! 取反，^ 表示恰好一边为真。三元表达式只执行被选中的结果分支。

**完整代码**　`Logic.java`

```java
public class Logic {
    public static void main(String[] args) {
        int n = 1, d = 0;
        boolean inside = n >= 1 && n <= 10;
        boolean outside = n < 1 || n > 10;
        System.out.println(inside + " " + outside);
        System.out.println(d != 0 && n / d > 1);
        System.out.println(inside ? "区间内" : "区间外");
        System.out.println(!inside ^ outside);
    }
}
```

在源码目录运行 `java Logic.java`。

**实际输出**

```text
true false
false
区间内
false
```

**动手改一改**　把除法前的 && 改成 & 会怎样？

**参考答案**　仍会计算右边的整数除法，抛 ArithmeticException。原练习 Demo15 采用开区间，所以 1 和 10 都得到 false。

[对应课程第 31–35 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=31)

[返回目录](#toc)

<a id="ch08"></a>

## 08　if 分支、嵌套判断与业务边界

[查看原始记录](../1-personal-notes/08-if-branches/raw.md)　W01-C11　12.7.docx P0960～P1242

根据条件选择执行路径，并把输入合法性与正常业务分支分开。

原文覆盖：原文从单 if 到血量上下限、成绩、多分支价格、优惠对比，再穿插 Collatz 变换案例。

### 三种常见形式

- 单 if：条件满足才做一件事。
- if-else：两条路径只执行一条。
- if-else if-else：自上而下判断，命中后不再继续检查后续分支。

成绩例子先检查 `score >= 0 && score <= 100`，再检查是否至少 60。后续若需要浮点的完整校验，可先排除 NaN 与无穷大。
多条独立 if 可能同时命中；它们不等同于 else-if 链。

### 业务顺序也影响结果

血量例子先扣伤害、将结果下限限制为 1，再恢复并将上限限制为 200。
如果规则明确先受伤再恢复，就不能随意合并成一个“最后再限制”的公式。
负伤害、负恢复量与整数溢出属于题目尚需补充的输入规则。

优惠对比先分别计算价格，再比较。两家同价时也要有分支；原文只写 `<` 与 `else`，会把同价归入第二家。
满减阈值要测试刚好等于 10、50、100、200 等位置，避免分支出现空档或重叠。

### 把大任务拆成明确问题

每条规则说明输入、前置条件、成功动作、拒绝原因。例如教学“创建批次”先验证批次号非空、数量大于 0，再考虑创建。
这些只是教学校验示意，本周还没有完成 Mini MES 的实际功能。

### Collatz 的单次与重复变换不同

单次按奇偶执行 `n / 2` 或 `3 * n + 1`；重复版本还需要循环条件。
输入 1 时，单次变换可得到 4，而“已经到 1 就停止”的重复版本不会再变换。这是需求差异。
实现重复变换时应限制正整数输入、检查乘法溢出并设置步数上限，不把有限样例当作所有输入的终止证明。

### 课堂练习与验证

原练习：[Demo16.java](../3-practice-code/HelloWorld/src/wjj/test/Demo16.java)。当前活跃的 main 是成绩判断，固定分数 80，AI 运行输出 `通过`。
血量案例在这个源文件里被注释，不会因为看到代码就当作本次执行过。

AI 建议练习：为 0、59.9、60、100、101 分分别写预期；为优惠方案加上“同价”分支。
Word 中的 Collatz 与完整优惠片段尚未作为独立源码运行；本轮不将它们计为已完成程序。

### 易错点与纠正

原文标题把 while 混在 if 的判断语句里；while 是循环，不应放进 if 语法分类。
`if (condition);` 的分号会形成空语句，使后面的代码块不再按预期受条件控制。
本章健康/价格/游戏案例只用于演示条件，不提供医疗或真实计费规则。

### 复习问题

- 用两个独立 if 与用 if-else 检查成绩，会有什么差别？
- 列出一个输入恰好等于阈值的例子，说明它该归哪个分支。

核对资料：[JLS 21 §14.9：if 语句](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.9)

### 最小示例：先验证范围，再分级

```java
double score = 80;
if (!Double.isFinite(score) || score < 0 || score > 100) {
    System.out.println("成绩不合法");
} else if (score >= 90) {
    System.out.println("优秀");
} else if (score >= 60) {
    System.out.println("通过");
} else {
    System.out.println("未通过");
}
```

用 0、59.9、60、89.9、90、100、101 和 NaN 检查分支边界。这里只是程序分级示例，不替代实际业务标准。

<a id="ex14"></a>

### 例 14　单分支、二选一和多档判断

**为什么 90 分必须先比较 90 再比较 60？**

if 只在条件成立时执行，else 处理另一种情况。else if 链只执行第一个成立的分支。若先判断大于等于 60，高分也会提前归入通过。

先排除范围外的值，再从高到低检查阈值。多个独立的 if 可以同时生效，这里用单独的 if 记录满分次数。大括号能让控制范围一目了然。

**完整代码**　`Branch.java`

```java
public class Branch {
    public static void main(String[] args) {
        int perfect = 0;
        for (int score : new int[]{-1, 59, 60, 90, 100, 101}) {
            if (score == 100) perfect++;
            if (score < 0 || score > 100) System.out.println("无效");
            else if (score >= 90) System.out.println("优秀");
            else if (score >= 60) System.out.println("通过");
            else System.out.println("未通过");
        }
        System.out.println("满分 " + perfect);
    }
}
```

在源码目录运行 `java Branch.java`。

**实际输出**

```text
无效
未通过
通过
优秀
优秀
无效
满分 1
```

**动手改一改**　把第二个 else if 的 >= 改成 > 会漏掉谁？

**参考答案**　恰好 60 分会被归到未通过。测试阈值时至少检查前一位、阈值本身和后一位。

[对应课程第 36–40 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=36)

<a id="ex15"></a>

### 例 15　按顺序更新数值与比较优惠

**先受伤再恢复，能把两步合成一次加减吗？**

第一周例子约定生命最低为 1，恢复后最高为 200。原生命 5，受到 12 点伤害后要先保底到 1，再恢复 10，最终为 11。如果直接算 5 − 12 + 10 会得到 3。

比较两个优惠也要先分别算最终金额。这里用整数分计算，满 100 元减 10 元和九折在 100 元时刚好相同。比较要留出相等的分支。本例的金额保证可整除且乘法不溢出。

**完整代码**　`Bounds.java`

```java
public class Bounds {
    public static void main(String[] args) {
        int hp = 5;
        hp = Math.max(1, hp - 12);
        hp = Math.min(200, hp + 10);
        System.out.println(hp);
        int price = 10000;
        int a = price >= 10000 ? price - 1000 : price;
        int b = price * 9 / 10;
        if (a == b) System.out.println("同价");
        else System.out.println(a < b ? "满减" : "九折");
    }
}
```

在源码目录运行 `java Bounds.java`。

**实际输出**

```text
11
同价
```

**动手改一改**　第二周完整项目也要保底到 1 吗？

**参考答案**　项目允许生命降到 0 以判定结束。项目的最低伤害和最低生命是两个不同约束。

[对应课程第 14,37–40 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=14)

[返回目录](#toc)

<a id="ch09"></a>

## 09　switch 语句、表达式与 yield

[查看原始记录](../1-personal-notes/09-switch/raw.md)　W01-C12　12.7.docx P1243～P1455

按离散取值选择分支，区分执行动作的 switch 与产生值的 switch。

原文覆盖：原文按传统 switch、case 穿透、季节分组、箭头、多值、表达式返回结果介绍。

### 冒号写法与穿透

匹配 `case` 后从相应位置开始执行；冒号形式如果没有 break、return 等终止动作，可能继续执行后面的语句，直到退出。
`default` 是未匹配时的兜底，习惯放最后；传统非增强 switch 语句可以不写，但表达式必须穷尽可能情况。
输入月份时把多个空 case 汇集到同一段输出，是有意共享分支，不是所有穿透都算错误。

### AI 校正：case 可以是常量表达式

原文“不能是变量或表达式”说得过绝对。`case 1+2` 或 `final int READY=1; case READY` 可以成立，因为是适用的编译期常量。
普通可变变量不行；同一 switch 的常量 case 不能重复。
入门常用 int、String、enum 等离散值；Java 21 还支持引用类型模式匹配，不应把旧教程列表当成 Java 21 的全部能力。
本章不需要展开模式匹配，也不使用预览特性。

### 箭头和表达式

```java
int a = 10, b = 20;
String operator = "+";
int result = switch (operator) {
    case "+" -> a + b;
    case "-" -> a - b;
    default -> throw new IllegalArgumentException("不支持的操作符");
};
```

箭头分支不会像冒号分支那样向下一条规则穿透；`case 1,2,3 -> ...` 可共享规则。
箭头右侧是代码块且需要产生结果时，用 `yield value;`；`yield` 给出表达式结果，不能用 `return` 直接跳出 switch 表达式。
表达式赋值末尾有分号，因为整个赋值语句还要结束。

原 Word 用 `String result` 接收 int 分支结果，会编译失败；应改为 `int result`，或明确把所有分支转换成字符串。
字符串选择值为 null 时，单独的 default 不能兜底。Java 21 可先判空或写 case null。

### 课堂练习与验证

原练习：[Demo17](../3-practice-code/HelloWorld/src/wjj/test/Demo17.java)、[Demo18](../3-practice-code/HelloWorld/src/wjj/test/Demo18.java)。
AI 运行 `Demo17`，输入 3 得到 `慢走`；输入 8 得到兜底提示。`Demo18` 的箭头写法固定输出 `三`。

AI 补充：[SwitchExpressionDemo.java](../3-practice-code/supplements/src/study/week01/SwitchExpressionDemo.java)，包含多值季节、int 结果、yield、除零和不支持操作符检查。
原 Word 返回值类型错误在隔离目录中做了编译复现，不改原 Word。

### 易错点与纠正

箭头是语法形式，不表示它一定是表达式；`Demo18` 使用的仍可以是只执行动作的语句。
不能用 `break 结果` 代替 Java 21 的 yield。
if 更适合区间和复杂条件，switch 更适合固定选项；不必为了语法新而改写所有 if。

### 复习问题

- 为什么 String result 不能直接接收 int 类型的加减乘除结果？
- 说明 break、yield、return 各结束哪一层控制结构。

核对资料：[JLS 21 §14.11 与 §14.21：switch 标签与 yield](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11)；[JLS 21 §15.28：switch 表达式](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.28)

### 最小示例：在表达式代码块里使用 yield

```java
int a = 10, b = 3;
String operator = "/";
int result = switch (operator) {
    case "+" -> a + b;
    case "/" -> {
        if (b == 0) {
            throw new IllegalArgumentException("除数不能为 0");
        }
        yield a / b;
    }
    default -> throw new IllegalArgumentException("未知操作符");
};
System.out.println(result); // 3，仍然是整数除法
```

<a id="ex16"></a>

### 例 16　传统 switch、箭头分支与 yield

**何时需要 break，何时用 yield？**

传统冒号分支匹配后继续向下执行。把多个 case 放在同一段语句前可以共用逻辑，执行完用 break 退出。箭头分支不穿透。离散选项适合 switch，连续区间通常用 if。

switch 表达式必须覆盖所有可能情况。箭头右侧可直接给值，在语句块中用 yield 给出结果。普通变量不能当常量标签，适用的编译期常量表达式可以。Java 21 的字符串选择值为 null 时要单独处理。

**完整代码**　`SwitchForm.java`

```java
public class SwitchForm {
    public static void main(String[] args) {
        int day = 6;
        switch (day) {
            case 6: case 7: System.out.println("周末"); break;
            default: System.out.println("其他");
        }
        String op = "+";
        int value = switch (op) {
            case null -> 0;
            case "+" -> 2 + 3;
            case "/" -> {
                int divisor = 3;
                yield 6 / divisor;
            }
            default -> -1;
        };
        System.out.println(value);
    }
}
```

在源码目录运行 `java SwitchForm.java`。

**实际输出**

```text
周末
5
```

**动手改一改**　把 op 改成 null；再试 "/"。输出多少？

**参考答案**　分别得到 0 和 2。只留下 default 无法处理 null。分支给出整数，要用兼容的类型接收。

[对应课程第 41–42 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=41)

[返回目录](#toc)

<a id="ch10"></a>

## 10　for、while、do-while 与循环控制

[查看原始记录](../1-personal-notes/10-loops-control/raw.md)　W01-C04　12.7.docx P1456～P1644

确定重复工作的起点、条件、更新和退出方式，避免死循环与边界遗漏。

原文覆盖：原文从循环次数与求和，讲到 while、do-while、无限循环、break、输入重试和 continue。

### 循环四要素

```java
int sum = 0;
for (int i = 2; i <= 100; i += 2) {
    sum += i;
}
System.out.println(sum); // 预期 2550
```

for 的顺序为：初始化一次 → 判断 → 循环体 → 更新 → 再判断。
累加器放在循环外；若每一轮都 `int sum=0`，就无法保留前面轮次的结果。
计数器记录数量，累加器记录总值，不要只因都用 int 就混用。

### 三种结构

| 结构 | 判断时机 | 最少执行次数 | 适合本周的场景 |
|---|---|---|---|
| `for` | 每轮执行前 | 0 | 已知范围的遍历、数组索引 |
| `while` | 每轮执行前 | 0 | 条件驱动的重复输入 |
| `do...while` | 每轮执行后 | 1 | 至少显示一次菜单 |

for 与 while 都能表达很多相同任务，选择主要出于可读性；不是语法强制“知道次数只能用 for”。
变量在循环后能否访问由声明位置与作用域决定，不是 for 会销毁变量、while 天生保留变量。
`do { ... } while (condition);` 末尾分号是语法要求。

### 原文整理与 AI 校正：跳出与跳过

不带标签的 `break` 退出最近的循环或 switch；不带标签的 `continue` 跳过当前轮剩余部分。
在 for 中 continue 后会进入更新表达式；在 while 中要确保不会跳过唯一的更新语句。
嵌套循环中，一个普通 break 只结束内层。原文“break 只能用于循环或 switch”是在讨论无标签写法，标签 break 是后续扩展。

无限循环本身不是必然错误，关键是是否有预期退出路径，例如输入 q、读取到 EOF 或命中条件。
读取失败却不消费输入、条件变量永远不变化，才会导致不可用的重试或空转。

### 质数判断的乘法边界

Word 的 `i * i <= number` 思路能减少尝试次数，但 int 乘法可能溢出。
针对 `number >= 2`，可以写 `i <= number / i`，或在乘法前提升为 long：`(long)i * i <= number`。
输入 2、3、4 与较大数都应核对，不把“跑过小数值样例”当作已覆盖范围。

### 课堂练习与验证

Word 中的求和、do-while、质数片段主要是文档材料，并不都对应现有独立类。
AI 补充：[InputValidationDemo](../3-practice-code/supplements/src/study/week01/InputValidationDemo.java)实际演示 while、continue、break、EOF 和非法输入后的恢复。

本人练习：分别用 for 与 while 求 1～100 偶数和，手算循环的开始值、末值和执行次数；再写一个会跳过数字 3 的循环。
质数算法的溢出修正是本次静态分析建议，本轮没有把完整质数程序作为新增运行示例。

### 易错点与纠正

`for(int i=1; i<=100; i++)` 遇到 i=15 后 break，不能说“只遍历过 1～14”：实际上已经进入 i=15 这一轮，只是 break 后的语句不执行。
continue 不是退出循环；在 while 中盲目 continue 可能跳过自增而反复处理同一值。
循环只检查范围和流程，不自动保证业务数据有效。

### 复习问题

- 在 for 中执行 continue 后，i++ 还执行吗？在 while 中呢？
- 用纸面表格记录 i、条件、sum 的变化，先手推再运行。

核对资料：[JLS 21 §14.12～14.16：循环、break 与 continue](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.14)

### 最小示例：跳过与结束不同

```java
for (int i = 1; i <= 5; i++) {
    if (i == 3) continue;
    System.out.println(i);
}
// 输出 1、2、4、5；改成 break 后只输出 1、2。
```

while 中若把自增写在 continue 后面，就可能永远不更新循环变量。先手推执行路径，再运行验证。

<a id="ex17"></a>

### 例 17　for、求和、计数与数列递推

**从 1 到 10 的偶数有几个，总和是多少？**

for 的初始化只执行一次。每轮先判断条件，执行循环体后更新变量。计数器只加一，累加器加本轮的值。将它们放在循环外，才能保留上轮结果。

递推时需要记住上两项。先计算 next，再把旧的第二项移到第一项，最后把 next 放到第二项。本例从 0、1 开始，打印前六项。

**递推的三个临时值**

| 轮次|输出 a|更新前 b|next|更新后 a,b |
|---|---|---|---|---|
| 1|0|1|1|1,1 |
| 2|1|1|2|1,2 |
| 3|1|2|3|2,3 |
| 4|2|3|5|3,5 |
| 5|3|5|8|5,8 |
| 6|5|8|13|8,13 |

**完整代码**　`ForLoop.java`

```java
public class ForLoop {
    public static void main(String[] args) {
        int count = 0, sum = 0;
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                count++;
                sum += i;
            }
        }
        System.out.println(count + " " + sum);
        int a = 0, b = 1;
        for (int i = 0; i < 6; i++) {
            System.out.println(a);
            int next = a + b;
            a = b;
            b = next;
        }
    }
}
```

在源码目录运行 `java ForLoop.java`。

**实际输出**

```text
5 30
0
1
1
2
3
5
```

**动手改一改**　若把 <= 10 换成 < 10？

**参考答案**　最后一个偶数 10 不再参与，得到 4 和 20。数列继续延长时还要考虑整数溢出。

[对应课程第 43–45 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=43)

<a id="ex18"></a>

### 例 18　while 与有上限的奇偶递推

**已知停止条件但不知道次数，如何保证运行有出口？**

while 进入循环前先检查条件，可能一次都不执行。奇偶递推对偶数除以 2，对奇数做 3n+1。初始值为 1 时，重复到 1 就停止的版本不会先变成 4。

这里限定正整数、最多 100 步，并在乘法前检查 long 上界。样例到达 1 只能说明这个输入的行为。打印每一步有助于检查更新顺序。

**完整代码**　`WhileLoop.java`

```java
public class WhileLoop {
    public static void main(String[] args) {
        long n = 6;
        if (n <= 0) return;
        int steps = 0;
        while (n != 1 && steps < 100) {
            if (n % 2 != 0 && n > (Long.MAX_VALUE - 1) / 3) break;
            n = n % 2 == 0 ? n / 2 : 3 * n + 1;
            steps++;
            System.out.println(n);
        }
        System.out.println("步数 " + steps);
    }
}
```

在源码目录运行 `java WhileLoop.java`。

**实际输出**

```text
3
10
5
16
8
4
2
1
步数 8
```

**动手改一改**　把 n 改为 1 会执行几轮？

**参考答案**　零轮。若因步数上限退出，要再检查 n 是否为 1 才能报告到达目标。

[对应课程第 46–47 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=46)

<a id="ex19"></a>

### 例 19　do-while、break 和 continue

**菜单至少展示一次，什么时候跳过本轮，什么时候彻底退出？**

do-while 先执行循环体再判断，最后有分号。while(true) 则持续执行直到遇到 break、return 等出口。普通 break 退出最近一层循环或 switch。

continue 跳过本轮剩余语句。在 while 中，应先更新控制变量或读取新输入。否则下一轮可能再次走进同一条 continue 分支。

**完整代码**　`Control.java`

```java
public class Control {
    public static void main(String[] args) {
        int visits = 0;
        do {
            visits++;
        } while (visits < 0);
        System.out.println(visits);
        int i = 0;
        while (true) {
            i++;
            if (i == 3) continue;
            if (i == 5) break;
            System.out.println(i);
        }
    }
}
```

在源码目录运行 `java Control.java`。

**实际输出**

```text
1
1
2
4
```

**动手改一改**　把 continue 改为 break 后还会打印 4 吗？

**参考答案**　不会。首次遇到 3 时整个 while 就结束。do-while 的第一次执行不受末尾条件影响。

[对应课程第 48–51 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=48)

<a id="ex20"></a>

### 例 20　猜数、反馈与次数限制

**怎样把输入、比较和退出组合成一轮可复现的游戏？**

练习固定目标 7，便于每次核对相同结果。先判断有没有可读的整数，再消耗一次机会。偏小或偏大要给提示，正确时用 return 结束本次程序。

本例只接受整数，遇到无效输入就停止，三次都没猜中也会结束。想改为随机目标时，把 7 换成 new Random().nextInt(10) + 1，并重新记录每次目标。

**完整代码**　`Guess.java`

```java
import java.util.*;

public class Guess {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int target = 7;
        for (int i = 1; i <= 3 && in.hasNextInt(); i++) {
            int x = in.nextInt();
            if (x == target) {
                System.out.println("猜中 " + i);
                return;
            }
            System.out.println(x < target ? "小了" : "大了");
        }
        System.out.println("结束");
    }
}
```

在源码目录运行 `java Guess.java`。

示例输入

```text
3 9 7
```

**实际输出**

```text
小了
大了
猜中 3
```

**动手改一改**　第一轮就输入 7，后面的值还会读取吗？

**参考答案**　不会。return 结束 main，程序不会继续打印“结束”。

[对应课程第 52 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=52)

[返回目录](#toc)

<a id="ch11"></a>

## 11　嵌套循环、九九乘法表与制表符

[查看原始记录](../1-personal-notes/11-nested-loops-formatting/raw.md)　W01-C13　12.7.docx P1645～P1723

把二维输出拆成行与列，准确计算内层循环次数和格式化效果。

原文覆盖：原文按嵌套循环、空格和星号图形、九九乘法表、制表符的顺序展开。

### 外层一次，内层一轮

外层通常控制行数，内层控制当前行的输出。三角形打印中，第 i 行循环 i 次，总次数是 `1+2+...+n`。
但不是“只要嵌套就是 O(n²)”：外层 n 次、内层固定 5 次时总量是 5n；若内层随 i 增长才有不同分析。

### 原文整理与 AI 纠正：先数空格，再看注释

`Demo19` 中空格循环是 `for(int j=i; j<=2; j++)`，i=1、2、3 时分别执行 2、1、0 次。
因此当前源码输出向左移动，而不是注释里“逐行增加缩进”。
若需求真是每行 1、2、3 个空格，可用 `for(int j=0; j<i; j++)`，但本轮保留原代码作为对照。

### 乘法表

外层 `i=1..9` 表示第几行，内层 `j=1..i` 打印当前行的算式。
`System.out.print(j + "*" + i + "=" + i*j + "\t");` 中 `i*j` 先算乘法，其他部分是字符串拼接。
内层结束后只调用一次 println 换行；把换行放进内层会变成一行一个算式。

### AI 校正：Tab 不是字节对齐规则

`\t` 输出制表符，显示效果取决于控制台或编辑器的制表位，不能保证固定 4/8 个空格，更不是 Java 规定的“8 位字节对齐”。
如果需要明确列宽，可了解 `System.out.printf("%-8s", text)`；中文显示宽度还取决于终端，不能只按字节数计算。
本周先区分转义字符、显示列和换行，不必做复杂报表排版。

### 课堂练习与验证

原练习：[Demo19](../3-practice-code/HelloWorld/src/wjj/test/Demo19.java)、[Demo20](../3-practice-code/HelloWorld/src/wjj/test/Demo20.java)，均由 AI 编译运行。
`Demo19` 的实际输出为：

```text
  *****
 *****
*****
```

`Demo20` 实际是九九乘法表，其顶部还留着星号图案注释，是复制注释未同步的现象。
练习时可以保留原版，再另建一个自己修订的类，对照输出，避免不理解就覆盖。

### 易错点与纠正

数内层循环次数要代入初值、终值和步长，不能只看变量名 i、j。
不同循环块分别声明 j 通常合法，但不能据此推导任何嵌套层级都可以重复声明同名局部变量。
截图的控制台排版不保证在另一种终端完全相同。

### 复习问题

- i=1 时，`for(int j=i;j<=2;j++)` 究竟执行几次？
- 为乘法表的前 3 行写出 i、j 与每行项数。

核对资料：[JLS 21 §14.14：for 执行过程](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.14)；[JLS 21 §3.10.7：转义序列](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.10.7)

### 最小示例：用行号限制当前行的列数

```java
for (int row = 1; row <= 9; row++) {
    for (int column = 1; column <= row; column++) {
        System.out.print(column + "*" + row + "="
                + column * row + "\t");
    }
    System.out.println();
}
```

外层控制 9 行，第 row 行打印 row 个算式。当前例子产生 45 个算式，换行在内层结束后执行。

<a id="ex21"></a>

### 例 21　嵌套循环、图形与乘法表

**每行列数不同时，内层循环的上界由谁决定？**

外层 row 控制行，内层 col 从 1 走到 row。前三行的乘法式个数是 1+2+3。若打印 n 行，总次数是 n(n+1)/2。只有知道每层执行次数，才能判断时间复杂度。

行内用 print，整行完成再 println。制表符跳到下一个制表位，具体宽度取决于终端。下面用显式分隔符避免行末多余空格，并演示三行递减缩进。

**完整代码**　`NestedLoop.java`

```java
public class NestedLoop {
    public static void main(String[] args) {
        for (int row = 1; row <= 3; row++) {
            System.out.println(" ".repeat(3 - row) + "*".repeat(row));
        }
        for (int row = 1; row <= 9; row++) {
            for (int col = 1; col <= row; col++) {
                if (col > 1) System.out.print("  ");
                System.out.print(col + "*" + row + "=" + col * row);
            }
            System.out.println();
        }
    }
}
```

在源码目录运行 `java NestedLoop.java`。

**实际输出**

```text
  *
 **
***
1*1=1
1*2=2  2*2=4
1*3=3  2*3=6  3*3=9
1*4=4  2*4=8  3*4=12  4*4=16
1*5=5  2*5=10  3*5=15  4*5=20  5*5=25
1*6=6  2*6=12  3*6=18  4*6=24  5*6=30  6*6=36
1*7=7  2*7=14  3*7=21  4*7=28  5*7=35  6*7=42  7*7=49
1*8=8  2*8=16  3*8=24  4*8=32  5*8=40  6*8=48  7*8=56  8*8=64
1*9=9  2*9=18  3*9=27  4*9=36  5*9=45  6*9=54  7*9=63  8*9=72  9*9=81
```

**动手改一改**　九九乘法表一共打印几个乘法式？

**参考答案**　45 个。将内层上界改成固定 9 后会打印 81 个，形成矩形。

[对应课程第 53–55 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=53)

[返回目录](#toc)

<a id="ch12"></a>

## 12　数组初始化、索引、遍历与默认值

[查看原始记录](../1-personal-notes/12-arrays-basics/raw.md)　W01-C14　12.7.docx P1724～P1875

用一个数组组织同类型数据，区分数组变量、数组对象、长度与有效索引。

原文覆盖：原文介绍静态初始化、数组特点、索引读写、length、动态初始化、录入 5 个值和越界。

### 两种创建方式

```java
int[] known = {10, 20, 30};      // 声明时使用简写初始化器
int[] waiting = new int[5];     // 指定长度，元素先为默认值
known = new int[]{1, 2};        // 后续重新赋值使用完整表达式
```

已知数据可以用初始化器；只知道长度可以先创建再填充。
“静态初始化”不表示元素永远不能改；“动态初始化”也不是之后可以随意改变长度。
不能把长度与元素清单同时写成 `new int[3]{1,2,3}`。

### 索引与 length

长度为 n 的数组，合法索引是 0～n−1。读取 `arr[i]`，写入 `arr[i]=value`。
数组的 `length` 是字段，不写小括号；不要与 `String.length()`、集合的 `size()` 混淆。
常用遍历条件是 `i < arr.length`，而不是 `<=`。

### 默认值和空数组

整数元素默认 0，浮点默认 0.0，boolean 默认 false，引用默认 null，char 默认 `\u0000`。
数组引用本身可以是 null；`new int[0]` 则是存在但没有元素的数组。
空数组可正常读取 length=0，但访问 `[0]` 仍越界；null 引用连 length 都不能读取。

### AI 校正：固定的是对象长度

数组对象创建后长度不变，但变量可以重新指向另一个长度不同的数组；这并非原对象被扩容。
本章用“按索引排列的元素”理解数组，不把 Java 规范解释成对底层物理连续布局的统一保证。
增强 for 适合逐个读取值；若要按索引改数组元素，普通索引循环通常更直接。

### 课堂练习与验证

原练习：[Demo21.java](../3-practice-code/HelloWorld/src/wjj/test/Demo21.java)。AI 输入 1、2、3、4、5 后，程序依次输出这五个值。
当前源码使用 nextInt，没有在每次输入时做非法数据恢复；可结合[Scanner 章节](#ch04)练习改进。

AI 建议：分别创建长度 0、1、5 的数组；读写最后一个合法索引，再故意访问 length 对应的位置并读异常。
Word 中后续数组算法放在[下一章](#ch13)，不把基础索引与复杂算法堆在同一个主题里。

### 易错点与纠正

`int[] arr;` 只声明引用变量，没有创建数组，也不能在未赋值时读取这个局部变量。
“数组有默认值”指元素等指定位置，不代表任意局部变量都有默认值。
增强 for 中 `value=99` 只是改变当前基本类型循环变量，不会自动写回原数组。

### 复习问题

- null 数组引用与长度为 0 的数组，哪种情况下可以读取 length？
- 解释把 arr 改指向新数组后，旧数组为什么不会跟着变长。

核对资料：[JLS 21 第 10 章：数组](https://docs.oracle.com/javase/specs/jls/se21/html/jls-10.html)；[JLS 21 §4.12.5：初始值](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.12.5)

### 最小示例：索引遍历与增强 for

```java
int[] counts = {10, 20, 30};
for (int i = 0; i < counts.length; i++) {
    counts[i] += 1;           // 通过索引写回原数组
}
for (int count : counts) {
    System.out.println(count);
}
```

增强 for 中给 count 重新赋值，只会改变这个基本类型循环变量，不会自动写回 counts 的元素。

<a id="ex22"></a>

### 例 22　创建数组、访问下标与遍历

**怎样创建五个位置，又怎样知道实际填了几个？**

已知内容时用静态初始化，已知长度时用 new int[长度]。数组创建后长度固定，合法下标从 0 到 length − 1。数值元素默认 0，boolean 为 false，引用为 null。

按下标循环能改写槽位，增强 for 更适合只读取值。给增强 for 中的 int 临时变量赋值不会改数组。长度为 0 的数组可以遍历，null 不能读取 length。

**完整代码**　`ArraysIntro.java`

```java
import java.util.*;

public class ArraysIntro {
    public static void main(String[] args) {
        int[] known = {4, 6};
        int[] target = new int[5];
        int size = 0;
        for (int n : known) target[size++] = n;
        for (int i = 0; i < size; i++) target[i] *= 2;
        System.out.println(Arrays.toString(target));
        System.out.println(size + " / " + target.length);
        String[] names = new String[1];
        System.out.println(names[0] == null);
    }
}
```

在源码目录运行 `java ArraysIntro.java`。

**实际输出**

```text
[8, 12, 0, 0, 0]
2 / 5
true
```

**动手改一改**　如何只处理已经录入的数据？

**参考答案**　循环用 i < size。未使用的位置虽然也有 0，却不能当作已经录入。在读取 target[0] 前也要检查 size。

[对应课程第 56–62 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=56)

[返回目录](#toc)

<a id="ch13"></a>

## 13　数组查找、极值、随机打乱与双指针去重

[查看原始记录](../1-personal-notes/13-array-algorithms/raw.md)　W01-C15　12.7.docx P1876～P2028

把遍历、条件与状态变量组合成算法，明确输入前提、结果范围和空数组行为。

原文覆盖：原文依次讨论查找与计数、擂台求最大值、随机交换、已排序数组的双指针去重。

### 原文整理与 AI 补充：查找位置和统计次数

`firstIndex=-1` 表示尚未找到，`count=0` 累计匹配数。
扫描到匹配值时，只有第一次设置 firstIndex，每次都增加 count。
只求首次位置可以找到就 break；如果还要总次数，就不能同时提前终止。Word 原片段主要统计次数，没有完整保存首次位置。

### 擂台法求最大值

非空数组先让 `max=arr[0]`，后面每个元素与当前 max 比较，较大就替换。
不能随意把 max 初始化为 0，否则全负数数组可能得到不存在的最大值。
空数组与 null 应明确拒绝或使用另一个定义好的返回契约，不能先读 arr[0] 再处理。

### AI 纠正：随机交换不等于均匀随机排列

Word 每个 i 都与全数组中随机位置交换，虽然能改变顺序，但一般不保证每种排列等概率。
用 3 个不同元素就能看出问题：原方案连续做 3 次各有 3 种选择，共 27 条等概率选择路径，而排列只有 6 种。27 不能被 6 整除，因此这些路径不可能平均分给 6 种排列。
Fisher–Yates 的本章实现从最后一个位置倒序处理，在 `0..i` 中选 j，交换 arr[i] 与 arr[j]，然后缩小待处理区间。
等概率结论还依赖随机选择本身的条件；固定种子只方便复现，不表示新的运行每次都随机不同。
验证可先检查长度与元素多重集合不变，不能凭几次输出好像很乱就宣称已经证明均匀性。

### 有序数组原地去重

非降序要求后一项不小于前一项，因此相同值相邻。[2,2,1,1] 相同值相邻却有下降。`slow` 指向最后一个保留元素，`fast` 扫描后面的值。
不同才将 slow 前进一步并覆盖保存，相同则只前移 fast。
非空时有效长度是 slow+1；空数组应直接返回 0。返回长度内的前缀有效，后面的旧值不保证被清除。
时间 O(n)，额外工作空间 O(1)；数组对象本身的长度不会因此改变。

AI 补充手推 `[1,1,2,2,3]`，表中的 slow 始终是最后一个保留位置：

| fast | 本轮读到的值 | 操作后 slow | 有效前缀 |
|---|---|---|---|
| 1 | 1 | 0 | `[1]` |
| 2 | 2 | 1 | `[1,2]` |
| 3 | 2 | 1 | `[1,2]` |
| 4 | 3 | 2 | `[1,2,3]` |

### 课堂练习与验证

AI 补充：[ArrayAlgorithmsDemo.java](../3-practice-code/supplements/src/study/week01/ArrayAlgorithmsDemo.java)。
它补齐首次位置与次数、非空极值、Fisher–Yates 和有序数组去重，具体运行与边界记录见[核对报告](#checks)。

建议用 `[33,5,22,44,55,33]` 查 33，应得到首次索引 0、次数 2；最大值为 55。
再测试全负数、空数组、单元素、全部重复，以及去重后的有效前缀。不要把未排序输入当作此去重算法的有效前提。

### 易错点与纠正

原文一处说 slow 指向“下一个存入位置”，但给出的 slow=0、先 slow++ 再写入代码实际使用“最后一个保留位置”。必须让定义与代码一致。
原文空数组情况下仍可能输出 arr[0]，需要显式处理。
复制一个去重结果数组用于展示会额外分配空间；这与原地去重核心本身的 O(1) 工作空间要区分。

### 复习问题

- 为什么要统计所有出现次数时不能第一次找到就 break？
- 手推 `[1,1,2,2,3]`，每轮列出 slow、fast、有效前缀。

核对资料：[Java 21 Collections.shuffle：随机排列与从后向前交换的说明](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Collections.html#shuffle(java.util.List))；[JLS 21 §10.2：数组变量与固定对象长度](https://docs.oracle.com/javase/specs/jls/se21/html/jls-10.html#jls-10.2)

### 算法一：查找首次位置并统计次数

```java
int[] values = {33, 5, 22, 44, 55, 33};
int target = 33, firstIndex = -1, count = 0;
for (int i = 0; i < values.length; i++) {
    if (values[i] == target) {
        if (firstIndex == -1) firstIndex = i;
        count++;
    }
}
// firstIndex = 0，count = 2。
```

### 算法二：非空数组求最大值

```java
if (values == null || values.length == 0) {
    throw new IllegalArgumentException("必须提供非空数组");
}
int max = values[0];
for (int i = 1; i < values.length; i++) {
    if (values[i] > max) max = values[i];
}
```

### 算法三：Fisher–Yates 打乱

```java
// 需要 import java.util.Random;
Random random = new Random();
for (int i = values.length - 1; i > 0; i--) {
    int j = random.nextInt(i + 1); // 0～i，含两端
    int temporary = values[i];
    values[i] = values[j];
    values[j] = temporary;
}
```

### 算法四：有序数组原地去重

```java
// 前提：values 非 null，按非降序排列。
static int removeDuplicates(int[] values) {
    if (values.length == 0) return 0;
    int slow = 0;
    for (int fast = 1; fast < values.length; fast++) {
        if (values[fast] != values[slow]) {
            values[++slow] = values[fast];
        }
    }
    return slow + 1;
}
```

调用者只读取返回长度以内的前缀；例如 `[1,1,2,2,3]` 得到长度 3，有效前缀为 `[1,2,3]`。
此方法没有自动判断“输入已排序”，必须由调用方保证前提或另行增加验证。

<a id="ex23"></a>

### 例 23　顺序查找与统计次数

**同时需要首次位置和总次数，找到一次能退出吗？**

用 −1 表示还没找到，因为 0 是合法下标。每次命中都计数，但仅在首次命中时写入 first。若提前 break，后面的相同值会漏掉。

逐项访问一次，时间随数组长度线性增长，额外只用几个变量。对空数组，循环不运行，保持 −1 和 0 即可。

**完整代码**　`Search.java`

```java
public class Search {
    public static void main(String[] args) {
        int[] a = {7, 2, 7, 7};
        int first = -1, count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 7) continue;
            if (first == -1) first = i;
            count++;
        }
        System.out.println(first + " " + count);
    }
}
```

在源码目录运行 `java Search.java`。

**实际输出**

```text
0 3
```

**动手改一改**　查找 9 会得到什么？

**参考答案**　首次下标 −1，次数 0。若只问是否存在，第一次命中时就能结束。

[对应课程第 63 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=63)

<a id="ex24"></a>

### 例 24　最大值、最小值与位置

**全是负数时，为什么最大值不应从 0 开始？**

擂台法用一个真实元素作初值。之后读到更大的数就更新最佳下标。每一轮结束时，best 指着已扫描部分的最大值。

若两个值同为最大，严格大于保留第一次出现的位置，大于等于会改成最后一次。空数组没有最大值，要先决定退出还是抛异常。

**完整代码**　`Maximum.java`

```java
public class Maximum {
    public static void main(String[] args) {
        int[] a = {-7, -2, -9, -2};
        if (a.length == 0) return;
        int best = 0, min = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[best]) best = i;
            if (a[i] < min) min = a[i];
        }
        System.out.println(a[best] + " " + best + " " + min);
    }
}
```

在源码目录运行 `java Maximum.java`。

**实际输出**

```text
-2 1 -9
```

**动手改一改**　将 > 改为 >=，哪个结果发生改变？

**参考答案**　最大值保持 −2，下标从 1 变为 3。最小值仍为 −9。

[对应课程第 64 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=64)

<a id="ex25"></a>

### 例 25　随机交换与 Fisher–Yates 洗牌

**每次都和全数组的任意位置交换，为什么可能有偏？**

三个元素各随机挑三种下标，共有 27 条等概率路径，但有 6 种排列。27 无法均分成 6 份。Fisher–Yates 从末尾向前，每次只在还没确定的区间中等概率选一个。

i 从末尾缩到 1，选 j 时写 nextInt(i+1) 才能包含 i 自身。先存临时值再交换，确保不丢元素。固定种子方便复现，排序后可再查元素是否齐全。

**完整代码**　`Shuffle.java`

```java
import java.util.*;

public class Shuffle {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        Random r = new Random(7);
        for (int i = a.length - 1; i > 0; i--) {
            int j = r.nextInt(i + 1);
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
        System.out.println(Arrays.toString(a));
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
    }
}
```

在源码目录运行 `java Shuffle.java`。

**实际输出**

```text
[5, 4, 1, 3, 2]
[1, 2, 3, 4, 5]
```

**动手改一改**　若 j 只能选到 i − 1，会漏掉什么？

**参考答案**　当前位置不可能保留它原来的元素，整体保持原顺序的排列就不能产生。一次排序检查只能验证元素没丢，无法证明均匀性。

[对应课程第 65 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=65)

<a id="ex26"></a>

### 例 26　快慢指针与有序数组去重

**不新建结果数组，如何把唯一值集中到前面？**

先确认输入非降序。相同数会连续出现，用 read 读取下一个元素，用 size 表示已经保留的个数。size 为 0 时直接写入，否则只和最后保留的值比较。

读到第二个 1 时跳过。读到 2 就写入下标 1，再把 size 增至 2。写入位置不会超过当前读取位置。结束后只有前 size 项有意义，后面的旧值不必清空。

**每次只看有效前缀**

| read|读到|动作|size|有效前缀 |
|---|---|---|---|---|
| 0|1|首项写入|1|[1] |
| 1|1|跳过重复项|1|[1] |
| 2|2|写到下标 1|2|[1,2] |
| 3|2|跳过重复项|2|[1,2] |
| 4|3|写到下标 2|3|[1,2,3] |

**完整代码**　`Dedup.java`

```java
import java.util.*;

public class Dedup {
    public static void main(String[] args) {
        int[] a = {1, 1, 2, 2, 3};
        int size = 0;
        for (int read = 0; read < a.length; read++) {
            if (size == 0 || a[read] != a[size - 1]) {
                a[size++] = a[read];
            }
        }
        System.out.println(size + " / " + a.length);
        System.out.println(Arrays.toString(Arrays.copyOf(a, size)));
    }
}
```

在源码目录运行 `java Dedup.java`。

**实际输出**

```text
3 / 5
[1, 2, 3]
```

**动手改一改**　改成 [1,2,1] 还会去掉第二个 1 吗？

**参考答案**　不会。相同值被隔开了。若允许改变顺序，可先排序。Arrays.copyOf 仅用于展示，原地处理本身只需常量额外空间。

[对应课程第 66–68 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=66)

[返回目录](#toc)

<a id="ch14"></a>

## 14　方法定义、调用与返回结果

[查看原始记录](../1-personal-notes/14-methods-intro/raw.md)　W01-C16　12.7.docx P2029～P2076

把一个独立计算封装起来，能看懂调用处、参数、返回类型与实际结果的关系。

原文覆盖：原文介绍 public static 返回值类型 方法名(参数列表)，并用 getSum 区分定义与调用。

### 先读方法契约

```java
public static int getSum(int a, int b) {
    return a + b;
}
```

`public` 表示访问控制，`static` 表示这里定义的是类方法；`int` 是结果类型。
`getSum` 是方法名，`int a,int b` 是形参列表。调用 `getSum(10,20)` 时把两个实参值交给方法。
普通方法声明写在类体中，不再套进另一个普通方法体里。

### 定义不等于已经执行

声明了方法只表示存在这段功能；调用时才执行方法体。
`int total=getSum(10,20);` 接收返回结果；`System.out.println(getSum(10,20));` 则把结果立即交给打印方法。
打印不是返回：方法里输出 30，并不自动让调用者得到一个可以继续计算的 int。

### 从单一职责开始

本周可以分别提取“计算总数”“判断数量是否有效”“打印摘要”，而不是把读取、修改、打印全塞进一个名字含糊的方法。
方法先写输入、输出、拒绝条件，再写实现。例如 `sum(int a,int b)` 仍需知道 int 可能溢出，不能因为封装成方法就忽略数值范围。

`void` 表示没有返回值，不是返回一个叫 void 的值。非 void 方法正常返回时必须给出兼容的结果；抛异常等不能正常返回的路径另论。

### 课堂练习与验证

Word 中的 getSum 目前是文档片段；没有据此声称原 HelloWorld 项目已经新增了方法练习类。
AI 补充：[ReferenceAndMethodDemo.java](../3-practice-code/supplements/src/study/week01/ReferenceAndMethodDemo.java)包含 sum(10,20)，运行得到 30。

本人练习：不看例子，写 `isPositive(int count)` 返回 boolean，再让 main 根据结果打印提示。
先只做一个职责，之后结合输入校验讨论无效参数怎么处理。

### 易错点与纠正

不能把方法说成 Java 语法上的“最小执行单元”；本周只需把它理解为组织一个功能的可调用结构，方法内部还有语句与表达式。
调用时传类型和值是两回事：写 `getSum(10,20)`，不是 `getSum(int 10,int 20)`。
方法内声明的局部变量不能直接在调用者的方法中按名字访问。

### 复习问题

- 为什么打印结果的方法不一定能赋值给 int total？
- 把数组求最大值提成方法，并写清空数组时的行为。

核对资料：[JLS 21 §8.4：方法声明](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4)

### 最小示例：计算结果不等于控制台输出

```java
static int sum(int a, int b) {
    return a + b;
}
// 调用处，放在 main 中：
int total = sum(10, 20);
System.out.println(total); // 打印的是方法返回的值
```

若方法只调用 println 而声明为 void，就不能把它的“打印内容”赋给 total。返回值是程序间的数据通道，打印是输出行为。

<a id="ex27"></a>

### 例 27　定义方法、形参与返回值

**为什么打印出结果后，调用处仍然得不到可用的值？**

方法签名中的参数说明需要什么输入。调用时的实参按顺序给形参赋值。返回类型说明能交付什么结果，return 把结果交回调用处。void 只表示没有返回值，仍能完成打印等操作。

把判断、计算和展示分开。下面 add 的第一个参数先转 long，避免两个 int 在相加时先溢出。show 负责展示，调用者可以在展示前继续计算。

**完整代码**　`Methods.java`

```java
public class Methods {
    public static void main(String[] args) {
        long total = add(7, 8);
        show(total * 2);
    }

    static long add(int a, int b) {
        return (long) a + b;
    }
    static void show(long value) {
        System.out.println("合计 " + value);
    }
}
```

在源码目录运行 `java Methods.java`。

**实际输出**

```text
合计 30
```

**动手改一改**　能否写 long x = show(10)？

**参考答案**　不能。show 的返回类型为 void。若要后续使用结果，应保存 add 返回的值。

[对应课程第 69–71 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=69)

[返回目录](#toc)

<a id="ch15"></a>

## 15　JVM 运行时内存区域与值传递

[查看原始记录](../1-personal-notes/15-memory-references/raw.md)　W01-C17　12.7.docx P2077～P2115

解释为什么修改共享对象能被另一个变量看到，而重设方法形参不替换调用者变量。

原文覆盖：原文概括运行时内存区域，并用 arr、brr 指向同一数组说明引用赋值。

### 原文整理与 AI 校正：把图当作概念模型

| 常见运行时区域 | 本周理解 | 是否通常按线程区分 |
|---|---|---|
| 程序计数器 | 当前线程执行位置相关状态 | 每线程 |
| JVM 栈与栈帧 | 方法执行、局部变量槽、操作数栈等 | 每线程 |
| 堆 | 对象和数组的分配区域 | 共享 |
| 方法区 | 类结构、方法代码、运行时常量池等逻辑区域 | 共享 |
| 本地方法栈 | 本地方法执行的相关支持 | 按实现与线程理解 |

这些是规范层面的运行时概念，不是拿图上的五个框就能推断每个值的物理位置。
本章讨论的是运行时内存区域；并发课程中的 Java 内存模型（JMM）讨论线程间可见性、顺序等规则，不能只凭本章的分区图解释。
不要绝对化成“基本类型都在栈、引用类型都在堆”：对象里的 int 字段与局部 int 不是同一个存放上下文。
“所有静态变量都物理存放在方法区”也不适合作为跨 JVM 实现的统一描述；具体实现与优化以后再学。

### 原文整理与 AI 校正：引用不是暴露的内存地址

```java
int[] first = {1, 2};
int[] second = first;
second[0] = 99;
```

first 与 second 保存的引用值指向同一数组，所以 first[0] 也会变成 99。
图上的 0x0011 是帮助理解的编号，不是本例真实打印出的地址；Java 不提供 C/C++ 那样的普通引用地址运算。

### Java 的参数始终按值传递

基本类型实参复制其基本值；引用类型实参复制其引用值。复制引用后双方可以访问同一对象，但形参本身仍是新变量。
方法中 `array[0]=99` 修改共享对象；`array=new int[]{7,8}` 只给方法内部形参重新赋值。
后者不会自动把 main 里的数组变量改指向新数组。这是理解“值传递”最重要的小实验。

下面是概念示意，不表示实际地址：

```mermaid
flowchart LR
    subgraph before[调用 rebind 之前]
        A[main 中的 values] --> O[原数组 99,2,3]
        P[方法形参中的引用副本] --> O
    end
    subgraph after[方法内重新赋值之后]
        A2[main 中的 values] --> O2[原数组 99,2,3]
        P2[方法形参中的新引用] --> N[新数组 7,8]
    end
```

### 课堂练习与验证

AI 补充：[ReferenceAndMethodDemo.java](../3-practice-code/supplements/src/study/week01/ReferenceAndMethodDemo.java)。
实际运行中，基本类型 number 调用后仍为 10；修改数组元素后输出 `[99, 2, 3]`；重新指向局部新数组后，调用者仍看到 `[99, 2, 3]`。

本人可在 main 与两个数组方法处设断点，对照“两个变量持有同一引用”与“一个变量后来换了引用”。
本轮验证只涉及语言可观察行为，不推断真实堆地址、GC 时刻或 JIT 优化后的布局。

### 易错点与纠正

“引用类型是传地址，所以 Java 是引用传递”会误导。准确说法是复制引用值，修改对象与替换调用者变量是两件事。
方法返回不表示对象立刻被释放；可达性与垃圾回收另有规则。
JVM 栈帧的入栈出栈模型用于理解调用，不等于所有实际机器指令都必须逐项对应画出的框。

### 复习问题

- 修改 array[0] 与给 array 重新赋值，分别改变了什么？
- 对照 C++ 引用参数与 Java 参数变量，找出会混淆的那一步。

核对资料：[JVMS 21 §2.5、§2.6、§2.7：运行时区域、栈帧和对象表示](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.5)；[JLS 21 §8.4.1：形参由实参值初始化](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.1)

### 最小示例：修改对象与重新绑定形参

```java
static void changeElement(int[] array) {
    array[0] = 99;
}
static void rebind(int[] array) {
    array = new int[]{7, 8};
}
// main 中：
int[] values = {1, 2, 3};
changeElement(values); // values[0] 变成 99
rebind(values);        // values 仍指向原数组
```

前一个方法改了双方能访问的对象；后一个方法只改了自己持有的引用副本。二者都是按值传参。

<a id="ex30"></a>

### 例 30　方法栈帧、引用与值传递

**为什么方法能改数组里的数，却不能替换外面的整个数组？**

每次调用为本次执行建立栈帧，其中有形参和局部变量。可以用堆上的数组对象与指向它的引用来理解共享。引用值不能当作可以直接运算的物理地址。

Java 始终按值传递。基本类型复制数值，数组参数复制引用值。先经复制来的引用改槽位，外面也能看到；再让参数改指向新数组，外面的变量仍指向旧数组。

**沿调用栈追踪数值与引用**

| 执行位置|外层 n|形参 n|a 指向|data 指向 |
|---|---|---|---|---|
| 刚调用 change|5|5|数组甲 [5]|数组甲 [5] |
| 给 n 赋 99|5|99|数组甲 [5]|数组甲 [5] |
| 改 data[0]|5|99|数组甲 [8]|数组甲 [8] |
| 重新赋值 data|5|99|数组甲 [8]|数组乙 [42] |
| 方法返回|5|已退出|数组甲 [8]|已退出 |

**完整代码**　`PassValue.java`

```java
public class PassValue {
    public static void main(String[] args) {
        int n = 5;
        int[] a = {5};
        int[] alias = a;
        change(n, a);
        System.out.println(n + " " + a[0]);
        System.out.println(a == alias);
    }

    static void change(int n, int[] data) {
        n = 99;
        data[0] = 8;
        data = new int[]{42};
        System.out.println(n + " " + data[0]);
    }
}
```

在源码目录运行 `java PassValue.java`。

**实际输出**

```text
99 42
5 8
true
```

**动手改一改**　交换 change 最后两条赋值的顺序会怎样？

**参考答案**　先重新绑定参数再写入，外面的数组保持 5，新数组的首项变为 8。每次方法调用的局部变量彼此独立。

[对应课程第 74–78 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=74)

[返回目录](#toc)

<a id="ch16"></a>

## 16　类、对象、字段与 JavaBean 入门

[查看原始记录](../1-personal-notes/16-classes-objects/raw.md)　W01-C18　12.7.docx P2116～P2181

把一组有关的数据放进对象，理解每个实例的字段、对象引用、构造与封装。

原文覆盖：原文用 Dog 描述一类事物，用 d1、d2 记录不同个体，并延伸到 JavaBean 和带 main 的启动类。

### 类是定义，对象是实例

Dog 声明 name、age、weight、color 等字段；`new Dog()` 创建对象。
`Dog d1` 里的 d1 是引用变量，而不是对象本身；`d1.name` 通过引用访问那个对象的字段。
`new Dog()` 两次通常表示两个独立实例；把 d2=d1 则变成两个变量引用同一个对象，不是复制出第二只狗。

### 字段与局部变量

实例字段属于各个对象，例如每只狗自己的 age；static 字段属于类层面，不适合记录每只狗各自的年龄。
未显式赋值的实例字段会有默认值，局部变量的赋值规则不同。
原 Dog 的字段没有访问修饰符，是包访问，并非 public；同一包的 Test 能访问，不代表任何包都能直接访问。

### 构造与封装

没有声明任何构造方法时，编译器可提供默认无参构造方法；一旦自己声明了构造方法，不能再想当然认为无参版本仍自动存在。
`private` 字段配合适当的公开方法，可以在赋值处集中校验，例如年龄不能为负数。
封装不等于机械地为一切字段生成 setter；允许哪些修改仍取决于业务对象的设计。

### 原文整理与 AI 校正：JavaBean、实体类与启动类

Dog 先是一个普通教学实体类，不能因为“描述一类事物”就认定它已经符合常见 JavaBean 属性访问约定。
入门可了解公开无参构造、getter/setter 等约定；JavaBean 是组件与属性约定，不是 Java 关键字或所有类的同义词。
带 main 的类是本例启动或演示入口，“测试类”是课程中的用途叫法，不代表 JUnit 自动化测试。

### 课堂练习与验证

原练习：[Dog.java](../3-practice-code/oop/src/Dog.java)、[Test.java](../3-practice-code/oop/src/Test.java)已由 AI 一起编译并运行 Test，能够分别打印两只狗的数据。
原始字段直接访问的写法保留，便于看清对象创建过程。

AI 补充：[TeacherBeanDemo.java](../3-practice-code/supplements/src/study/week01/TeacherBeanDemo.java)，用 private 字段、无参构造、getter/setter 与年龄校验演示封装。
例子中的辅助 Teacher 类与原 `test1.teacher` 不同，包名也不同，避免覆盖你的原练习。

### 易错点与纠正

类被定义不等于所有实例字段已经有你想要的业务数据；创建与默认初始化也不等于已完成业务校验。
对象引用赋值不是深复制，这与上一章的数组共享是同一种基本规则。
类名 teacher/test 当前能编译，但习惯应写 Teacher/Test；这是规范改进建议，本轮不改原文件名。

### 复习问题

- d2=d1 后再改 d2.name，d1.name 会不会变？为什么？
- 给批次对象选两个字段，说明哪些字段应允许外部修改。

核对资料：[JLS 21 §8.3 与 §8.8：字段和构造方法](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.9)；[Java 21 Introspector：JavaBeans 属性约定的识别背景](https://docs.oracle.com/en/java/javase/21/docs/api/java.desktop/java/beans/Introspector.html)

### 最小示例：封装一个对象的字段和行为

```java
class Teacher {
    private String name;
    private int age;

    public Teacher() { }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("年龄不能为负数");
        }
        this.age = age;
    }
    public void teach() {
        System.out.println(name + "在授课");
    }
}
```

`this.age` 是当前对象的字段，右边 age 是形参。这个片段演示封装，不表示所有数据都已校验：姓名是否为空仍可按需求增加规则。
实际代码可以把 Teacher 与含 main 的启动类分开写。

<a id="ex31"></a>

### 例 31　类、对象、字段与实例方法

**创建两只狗时，为什么给一只改名不会影响另一只？**

类给出字段和行为的定义。每次 new 创建一个实例，实例字段属于各自的对象。没有显式初始化的引用字段默认为 null，int 字段默认为 0。局部变量在读取前仍要明确赋值。

原稿中的 JavaBean 示例按约定使用无参构造和属性访问方法。这里先用简单字段观察对象身份，再在第二周把字段收进 private。变量 c = a 只复制引用，不创建第三只狗。

**完整代码**　`Objects.java`

```java
public class Objects {
    public static void main(String[] args) {
        Dog a = new Dog();
        Dog b = new Dog();
        Dog c = a;
        a.name = "小黑";
        b.name = "小白";
        c.age++;
        a.show();
        b.show();
        System.out.println(c == a);
    }

    static class Dog {
        String name;
        int age;
        void show() { System.out.println(name + " " + age); }
    }
}
```

在源码目录运行 `java Objects.java`。

**实际输出**

```text
小黑 1
小白 0
true
```

**动手改一改**　把 c = a 改成 c = new Dog() 呢？

**参考答案**　c.age 的变化只影响第三只狗。a.age 仍为 0，c == a 为 false。

[对应课程第 85–87 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=85)

### 综合练习　批次统计

按行输入 A 25 2、B 18 1、q，依次表示两条记录及退出指令。统计结果为两批共 43 片，最大为 A。输入 s 查看当前汇总。数量为正整数，优先级为 1～3，最多 100 条，同号按多次录入统计。

**源文件**　`LotSummary.java`

```java
import java.util.Scanner;

// AI 补充 · 第 1 周。每行一条教学记录，不连接 Mini MES。
public class LotSummary {
    static final int LIMIT = 100;

    static class Lot {
        final String id;
        final int quantity;
        final int priority;

        Lot(String id, int quantity, int priority) {
            this.id = id;
            this.quantity = quantity;
            this.priority = priority;
        }
    }

    static Lot parse(String line) {
        String[] parts = line.strip().split("\\s+");
        if (parts.length != 3) return null;
        try {
            int quantity = Integer.parseInt(parts[1]);
            int priority = Integer.parseInt(parts[2]);
            if (quantity <= 0 || priority < 1 || priority > 3) return null;
            return new Lot(parts[0], quantity, priority);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    static void report(Lot[] lots, int size) {
        if (size == 0) {
            System.out.println("批次 0，总片数 0，暂无最大批次");
            return;
        }
        long total = 0;
        Lot largest = lots[0];
        for (int i = 0; i < size; i++) {
            total += lots[i].quantity;
            if (lots[i].quantity > largest.quantity) largest = lots[i];
        }
        System.out.printf("批次 %d，总片数 %d，最大 %s (%d)%n",
                size, total, largest.id, largest.quantity);
    }

    public static void main(String[] args) {
        Lot[] lots = new Lot[LIMIT];
        int size = 0;
        System.out.println("每行输入 批次号 数量 优先级(1~3)，s 统计，q 退出");
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String line = in.nextLine().strip();
            if (line.equalsIgnoreCase("q")) break;
            if (line.equalsIgnoreCase("s")) {
                report(lots, size);
                continue;
            }
            Lot lot = parse(line);
            if (lot == null) {
                System.out.println("格式或范围有误，请重试，例如 A01 25 2");
                continue;
            }
            if (size == lots.length) {
                System.out.println("容量已满，本条未录入");
                continue;
            }
            lots[size++] = lot;
            System.out.printf("已录入 %s，%d 片，优先级 %d%n", lot.id, lot.quantity, lot.priority);
        }
        report(lots, size);
    }
}
```

运行 `java LotSummary.java`，依次输入以下三行。

```text
A 25 2
B 18 1
q
```

**实测输出**

```text
每行输入 批次号 数量 优先级(1~3)，s 统计，q 退出
已录入 A，25 片，优先级 2
已录入 B，18 片，优先级 1
批次 2，总片数 43，最大 A (25)
```

[返回目录](#toc)

<a id="ch17"></a>

## 17　形参、实参、return 与数组打印方法

[查看原始记录](../1-personal-notes/17-parameters-return/raw.md)　W01-C19　12.7.docx P2182～P2220

正确使用方法的输入和输出，编写能处理空数组的打印方法，并理解外部注解的边界。

原文覆盖：原文再次解释形参与实参、return 与方法用途，并给出带 @NotNull 的数组打印方法。

### 参数是接收值的新变量

形参写在声明里，如 `int a,int b`；实参写在调用里，如 `getSum(10,20)`。
实参也可以是表达式、方法调用结果或合法的引用值，不限于字面量和某个已赋值变量名。
方法按声明顺序接收对应值；类型、个数和可用转换要匹配。
参数传递的可观察行为沿用[值传递章节](#ch15)。

### return 做两件事

`return value;` 结束当前方法并把一个结果交给调用处；`return;` 可提前结束 void 方法。
它不等于 println，也不自动结束整个程序。
普通方法执行到 return 后不会继续执行其后同一路径的语句；这与循环内的 break、switch 表达式里的 yield 要区分。

### 数组打印

原文按索引打印，最后一个元素不加逗号。也可以在“不是第一个元素”时先打印分隔符，再打印当前值。
后一种写法处理空数组更自然：循环不进入，只得到 `[]`。
方法应先说明 null 是拒绝、输出某个提示，还是另作处理。本次补充选择抛出明确参数错误。

### AI 校正：NotNull 不是 JDK 自带的保证

Word 中 `org.jetbrains.annotations.NotNull` 来自外部注解库，不是 Java 21 标准库。
没有该依赖时 import 就可能导致编译失败；即使有注解，也不能推导运行时一定自动阻止 null。
IntelliJ IDEA 构建工具可以按设置为 NotNull 插入运行时断言；标准 javac 不会仅凭这个外部注解自动产生相同检查。因此要把注解、依赖和具体构建行为分开理解。
本周用显式的 `if(array==null)` 说明行为，暂不为了一个注解增加依赖。

### 课堂练习与验证

AI 补充：[ReferenceAndMethodDemo.java](../3-practice-code/supplements/src/study/week01/ReferenceAndMethodDemo.java)采用无外部依赖的数组打印方法，已编译运行。
本人建议自测 null、空数组、单元素和多个元素，分别写预期。

Word 原方法片段没有作为原项目现成类出现，因此本轮不把它标为“原练习已运行通过”。
补充示例的运行结果与参数拒绝行为记录在[练习核对记录](#checks)。

### 易错点与纠正

“void 方法没有返回值”不等于它不能有 return 语句；可以用不带值的 `return;`。
数组元素有默认值，并不意味着传给方法的引用不会是 null。
代码上出现看起来正规的注解，不代表依赖与行为已经配置好了。

### 复习问题

- 为什么 `return;` 不能替代非 void 方法需要返回的结果？
- 不使用最后元素特判，写出不会多一个逗号的数组打印循环。

核对资料：[JLS 21 §8.4.1 与 §8.4.5：参数和结果](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.5)；[JLS 21 §14.17：return](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.17)；[JetBrains：空值注解、依赖与运行时断言](https://www.jetbrains.com/help/idea/annotating-source-code.html#nullability-annotations)

### 最小示例：不多输出逗号的数组打印方法

```java
static void printArr(int[] array) {
    if (array == null) {
        throw new IllegalArgumentException("数组不能为 null");
    }
    System.out.print("[");
    for (int i = 0; i < array.length; i++) {
        if (i > 0) System.out.print(", ");
        System.out.print(array[i]);
    }
    System.out.println("]");
}
```

空数组不进入循环，输出 `[]`。这里显式检查 null，不需要外部 NotNull 注解依赖。

<a id="ex28"></a>

### 例 28　数组参数、提前返回与格式化

**打印前 n 项，怎样避免越界和末尾多一个逗号？**

先规定边界。null 返回提示，n 小于 0 按 0 处理，大于数组长度则取数组长度。把分隔符放在第 2 项及后续项前，就不需要删除最后一个逗号。

数组参数得到引用的副本。此例只读取元素并返回一个字符串，由调用者选择如何展示。return 后本次方法结束，空引用不会继续执行下面的 length 读取。

**完整代码**　`PrintArray.java`

```java
public class PrintArray {
    public static void main(String[] args) {
        int[] a = {4, 8, 9};
        System.out.println(format(a, 2));
        System.out.println(format(a, 9));
        System.out.println(format(null, 1));
    }

    static String format(int[] a, int n) {
        if (a == null) return "无数组";
        int end = Math.min(a.length, Math.max(0, n));
        String text = "[";
        for (int i = 0; i < end; i++) {
            if (i > 0) text += ", ";
            text += a[i];
        }
        return text + "]";
    }
}
```

在源码目录运行 `java PrintArray.java`。

**实际输出**

```text
[4, 8]
[4, 8, 9]
无数组
```

**动手改一改**　传入长度为 0 的数组会返回什么？

**参考答案**　返回 []。对很长的数组，循环里反复拼接可改用后面的 StringBuilder。

[对应课程第 70–73 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=70)

[返回目录](#toc)

<a id="ch18"></a>

## 18　方法重载与对象行为调用

[查看原始记录](../1-personal-notes/18-overloading-behavior/raw.md)　W01-C20　12.7.docx P2221～P2324

识别真正不同的参数列表，并区分类方法调用、实例方法调用和课堂演示的重载条件。

原文覆盖：原文最后介绍重载、不同数组与前 n 项打印，并用老师对象的 teach/eat/sleep 练习实例行为。

### 同名方法用参数列表区分

本周在同一个类里练 `printArr(int[])`、`printArr(String[])`、`printArr(int[],int)`。
参数类型、个数或类型排列不同可以形成不同签名；只改参数名字不行，只改返回类型也不行。
两个参数都是 int 时交换变量名，不会产生新方法。

### 调用处看实参的编译期类型

编译器按适用参数列表等规则选择重载，不能只看想接收的返回值。
本周先写清楚 int[] 与 String[] 的区别；涉及自动装箱、可变参数和 null 歧义时先标记扩展。
“功能相似”是让 API 可读的设计建议，不是编译器用来判断重载的业务条件。
原文“必须同一个类”是本章的入门练习范围；继承来的同名方法也可能参与重载，不能推广为完整语言定义。

### AI 纠正：前 n 项打印的有效边界

先约定 n 非负，实际打印数为 `min(n,array.length)`。
Word 用 `i==n-1` 判断最后一项；当 n 大于数组长度时会误留末尾逗号。
改为按实际 limit 判断，或像补充示例那样在 i>0 时输出分隔符，就能同时处理 n=0、n=长度和 n>长度。

### 对象的方法表现行为

原 teacher 类的 teach、eat、sleep 没有 static，通过 `teacher t=new teacher(); t.teach();` 调用。
补充示例采用 Teacher 的常见类名写法，并通过实例字段展示“哪位老师在授课”。
类方法属于类层面；实例方法通过某个实例工作。此处不把“去掉 static”作为唯一设计原则，应先判断行为需不需要实例状态。

### 课堂练习与验证

原练习：[test1/teacher.java](../3-practice-code/oop/src/test1/teacher.java)、[test1/test.java](../3-practice-code/oop/src/test1/test.java)。
AI 编译并运行 `test1.test`，输出姓名、年龄与授课/吃饭/睡觉三段行为文本。
类名小写是当前源码事实，保留不动；规范化讲解使用 Teacher/Test 命名。

AI 补充：[ReferenceAndMethodDemo](../3-practice-code/supplements/src/study/week01/ReferenceAndMethodDemo.java)演示前 n 项打印的重载；[TeacherBeanDemo](../3-practice-code/supplements/src/study/week01/TeacherBeanDemo.java)演示带字段校验的实例行为。
未实现 Word 所有重载形式的独立类，只验证补充文件中实际存在的方法，避免把文档代码当完整项目。

### 易错点与纠正

重载（overload）与后续学习的重写（override）不是一回事。
同一方法签名不能只凭返回 int / 返回 double 分成两份。
调用实例方法前要有合适的对象引用；引用为 null 时不会自动创建对象。

### 复习问题

- `sum(int a,int b)` 与 `sum(int x,int y)` 能同时声明吗？
- 手推前 n 项打印在 n=0、2、20 时的分隔符输出。

核对资料：[JLS 21 §8.4.2 与 §8.4.9：方法签名与重载](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.9)

### 最小示例：按不同参数类型重载

```java
static void print(int[] values) {
    System.out.println(java.util.Arrays.toString(values));
}
static void print(String[] values) {
    System.out.println(java.util.Arrays.toString(values));
}
```

`print(new int[]{1,2})` 与 `print(new String[]{"Java"})` 选择不同方法。
直接写 `print(null)` 会产生歧义：编译器无法仅凭 null 在 int[] 与 String[] 间选定一个。可通过明确类型表达调用意图。

<a id="ex29"></a>

### 例 29　重载与编译期选择

**同名方法怎么知道调用的是哪一个？**

重载（overload）让同名方法拥有不同的参数列表。可以改变参数个数、类型或不同类型的顺序。参数名字和返回类型不能单独区分重载。

编译器根据调用处能看到的参数类型选适用方法。Object 变量即便引用的是字符串，传给 pick 仍选择 Object 版本。后面的重写则涉及运行时对象。

**完整代码**　`Overload.java`

```java
public class Overload {
    public static void main(String[] args) {
        Object x = "Java";
        System.out.println(pick(x));
        System.out.println(pick("Java"));
        System.out.println(pick("Java", 2));
    }

    static String pick(Object x) { return "对象"; }
    static String pick(String x) { return "文本"; }
    static String pick(String x, int n) { return x.repeat(n); }
}
```

在源码目录运行 `java Overload.java`。

**实际输出**

```text
对象
文本
JavaJava
```

**动手改一改**　把 pick(x) 改成 pick((String) x) 会怎样？

**参考答案**　本例实际对象是字符串，转换成立，选择 String 版本。对其他对象强转可能失败。

[对应课程第 72–73 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=72)

[返回目录](#toc)

<a id="algorithms"></a>

## 综合算法练习

<a id="ex32"></a>

### 例 32　删除指定值与稳定压缩

**怎样删除所有 2，并保持其余元素的先后顺序？**

用 read 检查每一个值，用 size 指向下一处可写位置。保留规则从“与前一个不同”变为“当前值不等于目标”。这道题不要求排序。

写指针从不超过读指针，尚未检查的数不会被覆盖。每个数只检查一次，时间 O(n)。返回有效长度，后面的旧值不要继续参与统计。

**完整代码**　`DeleteValue.java`

```java
import java.util.*;

public class DeleteValue {
    public static void main(String[] args) {
        int[] a = {2, 3, 2, 2, 4};
        int size = 0;
        for (int read = 0; read < a.length; read++) {
            if (a[read] != 2) a[size++] = a[read];
        }
        System.out.println(Arrays.toString(Arrays.copyOf(a, size)));
    }
}
```

在源码目录运行 `java DeleteValue.java`。

**实际输出**

```text
[3, 4]
```

**动手改一改**　全是 2 时会怎样？

**参考答案**　size 始终为 0。打印有效前缀得到 []，原数组长度保持不变。

[对应课程第 79 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=79) · AI 补充题

<a id="ex33"></a>

### 例 33　随机分配与总量守恒

**10 分钱分给 4 人，每人至少 1 分，如何保证最后还有钱？**

先验证总额不小于人数，金额用整数分表示。轮到第 i 人，要给后面每人预留 1 分。因此可分上限等于余额减剩余人数，随机结果至少 1 分。

每次从余额扣掉实际份额，最后一人拿走全部剩余。这个方案用于练习不变量，不能保证所有分法等概率，也不保证各个位置的期望值相同。

**用固定种子复算余额**

| 领取顺序|分配前|要预留|本次上限|本次实得|分配后 |
|---|---|---|---|---|---|
| 1|10|3|7|4|6 |
| 2|6|2|4|3|3 |
| 3|3|1|2|2|1 |
| 4|1|0|1|1|0 |

**完整代码**　`Share.java`

```java
import java.util.*;

public class Share {
    public static void main(String[] args) {
        int left = 10, people = 4;
        if (people < 1 || left < people) return;
        Random r = new Random(7);
        int[] result = new int[people];
        for (int i = 0; i < people - 1; i++) {
            int max = left - (people - i - 1);
            result[i] = 1 + r.nextInt(max);
            left -= result[i];
        }
        result[people - 1] = left;
        System.out.println(Arrays.toString(result));
        System.out.println(Arrays.stream(result).sum());
    }
}
```

在源码目录运行 `java Share.java`。

**实际输出**

```text
[4, 3, 2, 1]
10
```

**动手改一改**　如果只有 4 分呢？

**参考答案**　每个人恰好 1 分。若只有 3 分，前置条件不成立，本例直接返回。

[对应课程第 80 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=80) · AI 补充题

<a id="ex34"></a>

### 例 34　双指针归并与中位数

**两组已排好序的数据，怎样合并后取中间值？**

两个指针分别指向两组未处理的最小值，取较小的一方并前进。某一组耗尽后只取另一组。判断耗尽的条件要放在读数组前，靠短路保护下标。

总长度为奇数时只取中间一个，偶数时取中间两个的平均值。统一用 (n−1)/2 和 n/2 找位置，先转换 long 再求和。本解时间、额外空间均为 O(m+n)。

**先选较小值，再移动对应指针**

| 写入位置|a 候选|b 候选|取自|更新后 i,j|已合并 |
|---|---|---|---|---|---|
| 0|1|2|a|1,0|[1] |
| 1|4|2|b|1,1|[1,2] |
| 2|4|3|b|1,2|[1,2,3] |
| 3|4|耗尽|a|2,2|[1,2,3,4] |

**完整代码**　`Median.java`

```java
import java.util.*;

public class Median {
    public static void main(String[] args) {
        int[] a = {1, 4}, b = {2, 3};
        int n = a.length + b.length;
        if (n == 0) return;
        int[] c = new int[n];
        int i = 0, j = 0;
        for (int k = 0; k < n; k++) {
            if (j == b.length || (i < a.length && a[i] <= b[j])) c[k] = a[i++];
            else c[k] = b[j++];
        }
        System.out.println(Arrays.toString(c));
        System.out.println(((long) c[(n-1)/2] + c[n/2]) / 2.0);
    }
}
```

在源码目录运行 `java Median.java`。

**实际输出**

```text
[1, 2, 3, 4]
2.5
```

**动手改一改**　把 a 换成空数组，b 换成 [1,3,5] 呢？

**参考答案**　边界条件会连续选择 b，两个中间下标都是 1，结果为 3.0。

[对应课程第 81 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=81) · AI 补充题

<a id="ex35"></a>

### 例 35　用下标分类计数

**编号 1 到 3 的三位候选人，如何一次遍历完成计票？**

让编号本身做下标，多留一个不用的 0 号位置。有效票增加对应槽位，无效票单独计数。检查范围时先判下界再判上界，避免数组越界。

一次扫描后，所有合法票数之和加无效票数应当等于原始记录总数。若编号很稀疏，用数组可能浪费空间，后续可换成映射。

**完整代码**　`Votes.java`

```java
public class Votes {
    public static void main(String[] args) {
        int[] votes = {1, 2, 2, 3, 0, 4};
        int[] counts = new int[4];
        int bad = 0;
        for (int v : votes) {
            if (v >= 1 && v < counts.length) counts[v]++;
            else bad++;
        }
        for (int i = 1; i <= 3; i++) System.out.println(i + "号 " + counts[i]);
        System.out.println("无效 " + bad);
    }
}
```

在源码目录运行 `java Votes.java`。

**实际输出**

```text
1号 1
2号 2
3号 1
无效 2
```

**动手改一改**　给 3 号再加一票后，谁是第一名？

**参考答案**　2 号与 3 号并列。若要输出全部第一名，可先求最大票数，再遍历输出等于它的编号。

[对应课程第 82 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=82) · AI 补充题

<a id="ex36"></a>

### 例 36　接雨水与左右最大值

**每个位置能存多少水，为什么取两边较矮的一侧？**

假设柱宽都为 1、高度非负。水位受两侧最高挡板中较矮的一块限制。先从左到右保存截至当前位置的最高柱，再从右向左维护另一侧最高柱。

例子 [3,0,2,0,4] 的两端没有水，中间依次盛 3、1、3。两次线性扫描，时间 O(n)，左侧辅助数组占 O(n) 空间。左右最高值都包含当前柱，所以结果不会为负。

**逐列计算水深，累加方向为从右到左**

| 下标|柱高|左侧最高|右侧最高|水深|累计 |
|---|---|---|---|---|---|
| 4|4|4|4|0|0 |
| 3|0|3|4|3|3 |
| 2|2|3|4|1|4 |
| 1|0|3|4|3|7 |
| 0|3|3|4|0|7 |

**完整代码**　`Water.java`

```java
public class Water {
    public static void main(String[] args) {
        int[] h = {3, 0, 2, 0, 4};
        int[] left = new int[h.length];
        int high = 0;
        for (int i = 0; i < h.length; i++) {
            high = Math.max(high, h[i]);
            left[i] = high;
        }
        int right = 0;
        long total = 0;
        for (int i = h.length - 1; i >= 0; i--) {
            right = Math.max(right, h[i]);
            total += Math.min(left[i], right) - h[i];
        }
        System.out.println(total);
    }
}
```

在源码目录运行 `java Water.java`。

**实际输出**

```text
7
```

**动手改一改**　把数组改成 [1,2,3]，为什么得到 0？

**参考答案**　每个位置至少有一侧最高值等于自身高度，无法围成凹槽。

[对应课程第 83 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=83) · AI 补充题

<a id="ex37"></a>

### 例 37　不放回抽样与结果核对

**怎样从两个号码池中各取一组不重复的数？**

作为第 84 集的数组练习，前区从 1～35 取 5 个，后区从 1～12 取 2 个。先列出候选数组，逐次把随机选中的数交换到前端。下次只在尚未选过的区间内选。

每个区内不能重复，两区之间可以出现相同数字。固定种子仅用于复现。校验时可分别检查长度、范围和去重后的元素数。原题具体奖项规则未纳入本例。

**完整代码**　`UniqueDraw.java`

```java
import java.util.*;

public class UniqueDraw {
    public static void main(String[] args) {
        Random r = new Random(7);
        System.out.println(Arrays.toString(draw(35, 5, r)));
        System.out.println(Arrays.toString(draw(12, 2, r)));
    }

    static int[] draw(int n, int k, Random r) {
        if (k < 0 || k > n) throw new IllegalArgumentException();
        int[] pool = new int[n];
        for (int i = 0; i < n; i++) pool[i] = i + 1;
        for (int i = 0; i < k; i++) {
            int j = i + r.nextInt(n - i);
            int t = pool[i];
            pool[i] = pool[j];
            pool[j] = t;
        }
        int[] result = Arrays.copyOf(pool, k);
        Arrays.sort(result);
        return result;
    }
}
```

在源码目录运行 `java UniqueDraw.java`。

**实际输出**

```text
[4, 24, 26, 28, 32]
[7, 11]
```

**动手改一改**　为什么每次都用 i + nextInt(n - i)？

**参考答案**　随机下标必须落在 [i,n) 内，这样不会换走已选定的前 i 项。将 k 改成 n 可得到完整号码池。

[对应课程第 84 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=84) · AI 补充题

[返回目录](#toc)

<a id="recap"></a>

## 综合复习与自测

### 易错点集中复习

| 容易混淆的说法 | 应当怎样理解 |
|---|---|
| main、String、System 都是关键字 | main 是约定的方法名，String/System 是类名；class、public 等才是关键字 |
| 字符就是任意一个视觉字符 | char 是 UTF-16 码元；有些完整字符需要两个码元 |
| 所有变量读取前都一样需要手动赋值 | 局部变量要满足明确赋值；对象字段与数组元素有默认初始化规则 |
| boolean 在任何位置都固定占一个字节 | 不把具体实现或数组布局推广为语言的统一内存大小保证 |
| 小类型转大类型不会失真 | int/long 转浮点也可能舍入；范围与精度分开理解 |
| double x=10/3 会保留小数 | 先发生整数除法，再把 3 转成 3.0 |
| 强转可以安全防止溢出 | 强转可能丢失高位或小数部分；需要另外检查范围 |
| “1～10”不用考虑两端 | 先明确闭区间还是开区间，再选 >= / > 等运算符 |
| & 与 && 完全相同 | 对 boolean 的结果规则相似，但 & 会求值两侧，&& 可短路 |
| 箭头 switch 一定产生返回值 | 箭头也可用于语句；只有表达式才以一个值参与外围表达式 |
| case 后面不能出现表达式或变量 | 适用的常量表达式、编译期常量变量可以；普通可变变量不行 |
| continue 表示循环结束 | 它跳过本轮剩余语句；break 才退出相应循环或 switch |
| 嵌套循环必然是 O(n²) | 要按实际循环次数分析，不根据层数单独下结论 |
| Tab 就是固定空格或字节对齐 | 它跳到下一个制表位，显示取决于终端或编辑器 |
| new int[0] 等于 null | 前者是存在的空数组，可读 length；后者是空引用 |
| 去重会把数组物理缩短 | 数组长度不变，只返回有效前缀长度 |
| 随机全区间交换就是均匀打乱 | 一般有偏；使用明确的打乱算法并说明随机性前提 |
| Java 引用类型是引用传参 | 始终按值传递，引用值也只是复制给新形参 |
| 带 main 的类就是自动化测试类 | main 只提供启动入口，不代表已经有断言与测试框架 |
| 重载只改返回值也可以 | 参数签名要满足不同条件；返回类型本身不能区分重载 |

### 知识串联：一个小需求怎样落到代码

以“读取多个批次的晶圆数量并输出统计”为教学任务，先按下面的顺序思考，不急着引入数据库或框架。

1. 明确输入：批次号是文本，数量是正整数；定义结束输入的方式。
2. 明确解析：一行一行读取，区分无法解析、超范围和业务不合法。
3. 明确流程：用循环持续读取，用分支拒绝错误并允许重试。
4. 明确存储：少量练习可以先用数组；记录实际已放入的元素数，不把默认 0 当有效批次。
5. 从第一笔开始用 long 累加。2147483647 加 1 应得 2147483648。最大值从首笔有效数据开始，无记录时单独提示。
6. 明确职责：把读取、校验、统计、打印分成能解释的方法；确有必要时用 Lot 类组织同一批次的数据。
7. 明确验证：先写下正常输入与失败输入的预期，再运行，最后看实际结果是否一致。

AI 补充的 LotSummary 位于“4-complete-code”。每行输入批次号、正整数数量、优先级 1～3。输入 A 25 2、B 18 1、q，得到 2 批、43 片，最大为 A。上限 100 条，按行统计。规则仅用于教学。

### 最少应该覆盖的情况

| 类别 | 建议输入或情形 | 要检查的行为 |
|---|---|---|
| 正常 | 一个和多个合法批次 | 数量、总数、最大值与输入相符 |
| 数值边界 | 0、负数、int 上限与超限 | 拒绝无效数量或明确说明上限 |
| 文本边界 | 空行、空白、abc | 拒绝后仍能接受下一次输入 |
| 结束行为 | q、直接 EOF、输入后 EOF | 正常退出，不死循环、不误报成功 |
| 无数据 | 一开始就退出 | 不读取不存在的数组元素，不编造最大值 |

### 自测参考与后续巩固

先不看下面的参考要点，用自己的话解释，再回到正文核对。参考要点不是本人已经完成的答案。

| 自测题 | 参考要点 |
|---|---|
| JDK、JVM、IDE 分别解决什么问题？ | 开发工具与运行能力、字节码执行、编辑/构建/调试协助，三者不能互相替代 |
| 为什么 short+short 常得到 int？ | 常见二元数值运算先进行数值提升，赋值规则不能只按实际数值是否装得下猜测 |
| 为什么 Scanner 读错后可能反复报错？ | 非法 token 未被消费，或 EOF 未被单独处理 |
| 什么情况下 switch 比 if 更合适？ | 离散固定选项；区间与复杂条件通常优先 if；还要看可读性 |
| 如何避免数组越界？ | 理解 0～length−1、空数组与 null，明确循环与有效数据长度 |
| 为什么最大值不能一律从 0 开始？ | 全负数数组可能被错误地返回不存在的 0 |
| 双指针去重必须记住什么前提？ | 输入已非降序排列，处理空数组，只保证返回长度内的前缀有效 |
| Java 值传递为什么仍能修改对象？ | 双方持有同一个对象的引用副本；修改对象与改写调用者变量不同 |
| return 与 println 有什么不同？ | 一个把值交还调用处，一个向输出流打印；void 不提供可赋值的结果 |
| 封装与机械生成 setter 有什么不同？ | 封装定义允许的访问与修改路径，可以集中校验，并非所有字段都应任意改写 |
| 怎样区分重载与重写？ | 本周重载看同名方法的不同参数签名；继承中的重写在后续单独学习 |

后续以周为单位巩固：先复核类型、输入与边界，再独立写一个数组或方法小需求，最后用断点观察循环与引用。无需把知识安排到每天，也不要只因读过文档就上调掌握状态。

### 本人复核清单

- [ ] 能脱离资料解释关键概念，而不仅记住代码外形。
- [ ] 能独立修改输入、字段或规则，并说清失败情况。
- [ ] 能说明原始理解与本次纠错的差别。
- [ ] 能把实际运行的证据与“我理解了”分开记录。
- [ ] 已补充仍不确定的问题与下一周应巩固的内容。

### 整理依据与验证范围

原 Word 与 18 章笔记记录了从输入、循环到数组去重和对象调用的过程。第 79～84 集综合题未见完整题解，第 85～87 集已有类与对象示例。第 88 集起可接着看第二周的封装练习。

2026-12-11 的已有核对记录覆盖：27 个原 Java 文件编译、25 个 main 样例、6 个补充示例、17 项边界检查，以及两处类型错误的预期编译失败。这不代表本总结的全部片段或本人掌握程度均已验证。

2026-12-16 按 Java 21 重跑原练习、补充示例与批次统计，合并此前勘误。详见本周的练习核对与分集索引。仍需本人复核，未逐集核看视频。

[返回目录](#toc)

<a id="checks"></a>

## 练习核对与勘误

核对日期：2026-12-11。执行者：AI。环境：JDK 21，`javac --release 21 -encoding UTF-8`，运行输出按 UTF-8 读取。
这些是本轮实际检查记录，不代替本人独立练习或掌握确认。

### 原始材料与保留范围

- [12.7.docx](../1-personal-notes/12.7.docx) 保留原样；七张原图逐张查看，整理按正文出现顺序进行。
- 原 `HelloWorld/src/` 有 23 个 Java 文件，原 `oop/src/` 有 4 个 Java 文件，27 个源文件均能编译。
- 其中带有 main 的入口共 25 个，逐个运行了下表样例，均正常结束；正常结束不等于题目所有边界均已满足。
- [Dog.java](../3-practice-code/oop/src/Dog.java) 与 [teacher.java](../3-practice-code/oop/src/test1/teacher.java) 没有 main，随对应项目编译，由 Test/test 调用。
- 原 Word 和这 27 个源文件处理前后 SHA-256 一致。本轮不覆盖原代码，不移动原 IDEA 项目，不把其 out/.idea 当作学习成果。
- 编译结果与隔离复现材料已归档到仓库外；没有改用原项目的输出目录。

### 原练习与章节对应

| 原入口源码 | 对应知识点 | 样例输入 | 实际输出摘要 |
|---|---|---|---|
| [wjj.test.Demo](../3-practice-code/HelloWorld/src/wjj/test/Demo.java) | [程序结构与注释](#ch01) | 无 | Hello World / 111 / 222 / 333 / 444 |
| [wjj.test.Demo1](../3-practice-code/HelloWorld/src/wjj/test/Demo1.java) | [字面量](#ch02) | 无 | 霸王龙 / 8 / 11.5 / 公 |
| [wjj.test.Demo10](../3-practice-code/HelloWorld/src/wjj/test/Demo10.java) | [数位拆分](#ch05) | 123 | 请输入一个三位数 / 123 / 3 / 2 / 1 |
| [wjj.test.Demo11](../3-practice-code/HelloWorld/src/wjj/test/Demo11.java) | [秒数换算](#ch05) | 无 | 1 / 1 / 1 |
| [wjj.test.Demo12](../3-practice-code/HelloWorld/src/wjj/test/Demo12.java) | [字符与强转](#ch06) | 无 | b |
| [wjj.test.Demo13](../3-practice-code/HelloWorld/src/wjj/test/Demo13.java) | [赋值](#ch07) | 无 | 30 / 20 |
| [wjj.test.Demo14](../3-practice-code/HelloWorld/src/wjj/test/Demo14.java) | [比较](#ch07) | 1.8, 1.7 | 请输入我的身高： / 请输入我好基友的身高： / true |
| [wjj.test.Demo15](../3-practice-code/HelloWorld/src/wjj/test/Demo15.java) | [区间与逻辑](#ch07) | 5 | 请输入一个整数： / true |
| [wjj.test.Demo16](../3-practice-code/HelloWorld/src/wjj/test/Demo16.java) | [成绩判断](#ch08) | 无 | 通过 |
| [wjj.test.Demo17](../3-practice-code/HelloWorld/src/wjj/test/Demo17.java) | [传统 switch](#ch09) | 3 | 请输入星期数： / 慢走 |
| [wjj.test.Demo18](../3-practice-code/HelloWorld/src/wjj/test/Demo18.java) | [箭头 switch](#ch09) | 无 | 三 |
| [wjj.test.Demo19](../3-practice-code/HelloWorld/src/wjj/test/Demo19.java) | [空格与星号](#ch11) | 无 | ***** /  ***** / ***** |
| [wjj.test.Demo2](../3-practice-code/HelloWorld/src/wjj/test/Demo2.java) | [变量与数据类型](#ch03) | 无 | 130.0 / 108.0 |
| [wjj.test.Demo20](../3-practice-code/HelloWorld/src/wjj/test/Demo20.java) | [九九乘法表](#ch11) | 无 | 1*1=1  / 1*2=2 2*2=4  / 1*3=3 2*3=6 3*3=9  / 1*4=4 2*4=8 3*4=12 4*4=16  / 1*5=5 2*5=10 3*5=15 4*5=20 5*5=25  / 1*6=6 2*6=12 3*6=18 4*6=…（仅展示开头） |
| [wjj.test.Demo21](../3-practice-code/HelloWorld/src/wjj/test/Demo21.java) | [数组录入与遍历](#ch12) | 1, 2, 3, 4, 5 | 请输入一个整数: / 请输入一个整数: / 请输入一个整数: / 请输入一个整数: / 请输入一个整数: / 1 / 2 / 3 / 4 / 5 |
| [wjj.test.Demo3](../3-practice-code/HelloWorld/src/wjj/test/Demo3.java) | [变量与数据类型](#ch03) | 无 | 1083.3 / 899.3 |
| [wjj.test.Demo4](../3-practice-code/HelloWorld/src/wjj/test/Demo4.java) | [变量与数据类型](#ch03) | 无 | 10 / 10 / 10 / 10 |
| [wjj.test.Demo5](../3-practice-code/HelloWorld/src/wjj/test/Demo5.java) | [变量与数据类型](#ch03) | 无 | 127 / 32767 / 2147483647 / 9223372036854775807 / 3.14 / 2.71828 / A / true |
| [wjj.test.Demo6](../3-practice-code/HelloWorld/src/wjj/test/Demo6.java) | [变量与数据类型](#ch03) | 无 | 28.058325968943315 |
| [wjj.test.Demo7](../3-practice-code/HelloWorld/src/wjj/test/Demo7.java) | [Scanner 求和](#ch04) | 10, 20 | 请键盘录入第一个整数： / 10 / 请键盘录入第二个整数： / 20 / 30 |
| [wjj.test.Demo8](../3-practice-code/HelloWorld/src/wjj/test/Demo8.java) | [录入小数与公式](#ch04) | 68.3, 1.78 | 请输入您的体重： / 请输入您的身高： / 21.556621638681982 |
| [wjj.test.Demo9](../3-practice-code/HelloWorld/src/wjj/test/Demo9.java) | [整数/小数运算](#ch05) | 无 | 13 / 7 / 30 / 3 / 1 / -------------------- / 13.0 / 7.0 / 30.0 / 3.3333333333333335 / 1.0 |
| [wjj.test.HelloWorld](../3-practice-code/HelloWorld/src/wjj/test/HelloWorld.java) | [第一个程序](#ch01) | 无 | Hello World |
| [Test](../3-practice-code/oop/src/Test.java) | [Dog 对象](#ch16) | 无 | 小狗的名字是：小黑, 年龄是：1, 体重是：2.5, 毛发颜色是：黑色 / 小狗的名字是：小白, 年龄是：2, 体重是：3.5, 毛发颜色是：白色 |
| [test1.test](../3-practice-code/oop/src/test1/test.java) | [老师对象行为](#ch18) | 无 | 阿玮 / 18 / 老师在授课 / 老师在吃饭 / 老师在睡觉 |

### 原代码的差异、问题与改进方向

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

### Word 解释中的重点纠正

- boolean 不按 Java 语言统一规定的“1 字节”记忆；char 是 UTF-16 码元，不是任意一个视觉字符。
- long 字面量不是每一种赋值都必须加 L；拓宽为浮点数也可能损失整数精度。
- case 可使用适用的编译期常量表达式或常量变量；Java 21 的 switch 能力也不只限旧教程类型列表。
- Word 中 `String result = switch...` 的分支实际产生 int；需要统一结果类型。
- Tab 不保证固定空格数，也不是“8 位字节对齐”。
- Java 始终按值传递；引用值的复制不等于 C++ 引用参数。
- 数组随机全区间交换一般不保证均匀排列；原地有序去重需处理空数组并区分有效前缀与物理长度。
- JavaBean 不等于所有描述对象的类；`@NotNull` 不是 Java 21 自带的运行时空值保证。

每项的解释与官方核对链接放在对应章。原文提到的 Collatz、质数等案例还需要范围/溢出/停止条件，未把全部文档片段都声称为可运行项目。

### AI 新增示例的实际结果

六个源文件位于[补充练习区](../3-practice-code/supplements/README.md)，均已编译运行，不覆盖原项目。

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

### 边界与编译错误的隔离验证

- 数组/方法/实体示例：17 项检查通过，包括空数组去重、单元素与全重复去重、负数极值、非法参数拒绝、打乱前后元素保留、除零/操作符/null 拒绝、数组打印参数与年龄/姓名校验。
- 输入示例：直接 EOF、合法输入后 EOF 均正常退出；非法输入系列后仍接受 25，并可用 q 退出。
- Word 类型错误最小复现：`String result` 接 int switch 分支、short 接收 short+short，均得到预期的编译失败。这是验证错误确实存在，不是运行结果通过。
- shuffle 只验证元素保留及固定种子的复现结果；未做统计均匀性实验，等概率解释依据算法设计与随机选择前提。

### 仍需本人完成的部分

- [ ] 按顺序复核 18 章，尤其是原文与 AI 校正有差异的位置。
- [ ] 不照抄完成一个输入校验或数组小需求，并解释失败情况。
- [ ] 在 IDE 中设断点观察循环、数组引用与方法调用。
- [ ] 晶圆制造术语、批次录入菜单与 MES 业务部分按原计划继续，不根据这些 Java 例子自动记为已完成。
- [ ] 本人填写学习投入、真实理解、仍不确定内容，再确认自测与周验收。

以上为 2026-12-11 核对记录。原项目现位于[本周代码](../3-practice-code/README.md)，原文和截图中的旧路径仅用于追溯。

### 2026-12-14 复习勘误

本页补充[周总结](#recap)中容易误解的几处内容。下列勘误已在 2026-12-16 并入周总结。

- 第 7 章的表格已修复逻辑或的显示。判断闭区间外的值用 `number < 1 || number > 10`。前置自减先减再取值，后置自减先取旧值再减。
- 第 9 章用字符串做 switch 选择值时，单独的 default 不处理 null。Java 21 可以先判空或显式写 `case null`。在 switch 表达式分支内使用 yield 给出结果，不能直接用 return 跳出该表达式。
- 第 13 章的非降序指每一项都不小于前一项。它能保证相同值连续出现。反过来，`[2,2,1,1]` 里相同值都在一起，却不满足非降序。
- 第 15 章讲的是 JVM 运行时数据区和参数传递。并发中的 Java 内存模型讨论线程之间的可见性与顺序。
- 第 16 章的 Teacher 只定义了 teach 这一项教学行为。第 18 章沿用该类时，先用 `t.setName("小林");` 设置姓名再调用 `t.teach();`，否则会输出“null在授课”。eat 和 sleep 见[原练习的 teacher 类](../3-practice-code/oop/src/test1/teacher.java)。
- 第 20 节的批次统计还要检查累计溢出。两笔数量分别为 2147483647 和 1 时，int 累加会得到 −2147483648。使用 long 从第一笔开始累加，这组数据应得到 2147483648。

### 2026-12-16 · 分集核对与复现

[分集和例程](#episodes) · [完整源码](../4-complete-code/README.md)

- 按上表输入重跑 25 个原始入口，另跑 HelloMes 和 6 个补充示例。Demo15 分别输入 1、10 都为 false，Demo8 输入 68.3 和 0 得到 Infinity。重新编译两段错误示例，short 接收两个 short 的加法、String 接收整数 switch 结果均按预期被拒绝。
- 第一周原稿涉及第 7、9～10、12～78、85～87 集的相关知识，不能据此推定每道习题已完成。第 79～84 集补充了 6 个独立算法实例。全部 37 个单文件实例分别编译、运行并保存输出。
- AI 新增 LotSummary 采用 100 条定长数组。空输入或 q 输出零条。空行、零、负数、abc、2147483648 与优先级 4 共 6 次被拒，之后 C 25 1 成功。两笔 2147483647 和 1 合计 2147483648。相同数量保留首笔，101 条时拒绝末笔。
- 实测 JDK 21，编译参数为 `javac --release 21 -encoding UTF-8`，运行产物已归档到仓库外。复核与本人独立完成分开记录。

[返回目录](#toc)

<a id="episodes"></a>

## 分集、原稿与代码索引

以下对应 课程分集索引 的主题。题目经过改编，原项目分类不代表个人学习进度。第 79～84 集为补充算法，未见完整原题解。

| 集数 | 主题 | 原稿或关联知识 | 完整源码 |
|---|---|---|---|
| [7,9–10](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=7) | 程序结构、注释与输出 | [原稿](../1-personal-notes/01-first-program/raw.md) | [Program](../4-complete-code/examples/01-Program/Program.java) |
| [12](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=12) | 字面量、字符与字符串 | [原稿](../1-personal-notes/02-literals/raw.md) | [Literal](../4-complete-code/examples/02-Literal/Literal.java) |
| [13–15,19](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=13) | 声明、赋值、标识符和作用域 | [原稿](../1-personal-notes/03-variables-types/raw.md) | [Variable](../4-complete-code/examples/03-Variable/Variable.java) |
| [16–17](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=16) | 八种基本类型、范围与溢出 | [原稿](../1-personal-notes/03-variables-types/raw.md) | [Types](../4-complete-code/examples/04-Types/Types.java) |
| [20–21](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=20) | 键盘录入、分隔符与换行 | [原稿](../1-personal-notes/04-scanner-input/raw.md) | [ScannerInput](../4-complete-code/examples/05-ScannerInput/ScannerInput.java) |
| [20–22](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=20) | 整行解析、非法输入与结束条件 | [原稿](../1-personal-notes/04-scanner-input/raw.md) | [Retry](../4-complete-code/examples/06-Retry/Retry.java) |
| [18,22](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=18) | 浮点公式与输入前提 | [原稿](../1-personal-notes/04-scanner-input/raw.md) | [Formula](../4-complete-code/examples/07-Formula/Formula.java) |
| [23–24](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=23) | 整数除法、取余与数位拆分 | [原稿](../1-personal-notes/05-arithmetic-digits/raw.md) | [Digits](../4-complete-code/examples/08-Digits/Digits.java) |
| [25](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=25) | 整除和余数的组合应用 | [原稿](../1-personal-notes/05-arithmetic-digits/raw.md) | [TimeParts](../4-complete-code/examples/09-TimeParts/TimeParts.java) |
| [26,27](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=26) | 自动提升、强制转换与字符运算 | [原稿](../1-personal-notes/06-type-conversions/raw.md) | [Conversion](../4-complete-code/examples/10-Conversion/Conversion.java) |
| [28](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=28) | 加法与字符串拼接 | [原稿](../1-personal-notes/07-operators-expressions/raw.md) | [Concat](../4-complete-code/examples/11-Concat/Concat.java) |
| [29–30](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=29) | 自增、自减与复合赋值 | [原稿](../1-personal-notes/07-operators-expressions/raw.md) | [Update](../4-complete-code/examples/12-Update/Update.java) |
| [31–35](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=31) | 关系、逻辑、短路与三元表达式 | [原稿](../1-personal-notes/07-operators-expressions/raw.md) | [Logic](../4-complete-code/examples/13-Logic/Logic.java) |
| [36–40](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=36) | 单分支、二选一和多档判断 | [原稿](../1-personal-notes/08-if-branches/raw.md) | [Branch](../4-complete-code/examples/14-Branch/Branch.java) |
| [14,37–40](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=14) | 按顺序更新数值与比较优惠 | [原稿](../1-personal-notes/08-if-branches/raw.md) | [Bounds](../4-complete-code/examples/15-Bounds/Bounds.java) |
| [41–42](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=41) | 传统 switch、箭头分支与 yield | [原稿](../1-personal-notes/09-switch/raw.md) | [SwitchForm](../4-complete-code/examples/16-SwitchForm/SwitchForm.java) |
| [43–45](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=43) | for、求和、计数与数列递推 | [原稿](../1-personal-notes/10-loops-control/raw.md) | [ForLoop](../4-complete-code/examples/17-ForLoop/ForLoop.java) |
| [46–47](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=46) | while 与有上限的奇偶递推 | [原稿](../1-personal-notes/10-loops-control/raw.md) | [WhileLoop](../4-complete-code/examples/18-WhileLoop/WhileLoop.java) |
| [48–51](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=48) | do-while、break 和 continue | [原稿](../1-personal-notes/10-loops-control/raw.md) | [Control](../4-complete-code/examples/19-Control/Control.java) |
| [52](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=52) | 猜数、反馈与次数限制 | [原稿](../1-personal-notes/10-loops-control/raw.md) | [Guess](../4-complete-code/examples/20-Guess/Guess.java) |
| [53–55](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=53) | 嵌套循环、图形与乘法表 | [原稿](../1-personal-notes/11-nested-loops-formatting/raw.md) | [NestedLoop](../4-complete-code/examples/21-NestedLoop/NestedLoop.java) |
| [56–62](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=56) | 创建数组、访问下标与遍历 | [原稿](../1-personal-notes/12-arrays-basics/raw.md) | [ArraysIntro](../4-complete-code/examples/22-ArraysIntro/ArraysIntro.java) |
| [63](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=63) | 顺序查找与统计次数 | [原稿](../1-personal-notes/13-array-algorithms/raw.md) | [Search](../4-complete-code/examples/23-Search/Search.java) |
| [64](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=64) | 最大值、最小值与位置 | [原稿](../1-personal-notes/13-array-algorithms/raw.md) | [Maximum](../4-complete-code/examples/24-Maximum/Maximum.java) |
| [65](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=65) | 随机交换与 Fisher–Yates 洗牌 | [原稿](../1-personal-notes/13-array-algorithms/raw.md) | [Shuffle](../4-complete-code/examples/25-Shuffle/Shuffle.java) |
| [66–68](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=66) | 快慢指针与有序数组去重 | [原稿](../1-personal-notes/13-array-algorithms/raw.md) | [Dedup](../4-complete-code/examples/26-Dedup/Dedup.java) |
| [69–71](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=69) | 定义方法、形参与返回值 | [原稿](../1-personal-notes/14-methods-intro/raw.md) | [Methods](../4-complete-code/examples/27-Methods/Methods.java) |
| [70–73](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=70) | 数组参数、提前返回与格式化 | [原稿](../1-personal-notes/17-parameters-return/raw.md) | [PrintArray](../4-complete-code/examples/28-PrintArray/PrintArray.java) |
| [72–73](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=72) | 重载与编译期选择 | [原稿](../1-personal-notes/18-overloading-behavior/raw.md) | [Overload](../4-complete-code/examples/29-Overload/Overload.java) |
| [74–78](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=74) | 方法栈帧、引用与值传递 | [原稿](../1-personal-notes/15-memory-references/raw.md) | [PassValue](../4-complete-code/examples/30-PassValue/PassValue.java) |
| [85–87](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=85) | 类、对象、字段与实例方法 | [原稿](../1-personal-notes/16-classes-objects/raw.md) | [Objects](../4-complete-code/examples/31-Objects/Objects.java) |
| [79](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=79) | 删除指定值与稳定压缩 | [补充题](../1-personal-notes/13-array-algorithms/raw.md) | [DeleteValue](../4-complete-code/examples/32-DeleteValue/DeleteValue.java) |
| [80](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=80) | 随机分配与总量守恒 | [补充题](../1-personal-notes/13-array-algorithms/raw.md) | [Share](../4-complete-code/examples/33-Share/Share.java) |
| [81](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=81) | 双指针归并与中位数 | [补充题](../1-personal-notes/13-array-algorithms/raw.md) | [Median](../4-complete-code/examples/34-Median/Median.java) |
| [82](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=82) | 用下标分类计数 | [补充题](../1-personal-notes/13-array-algorithms/raw.md) | [Votes](../4-complete-code/examples/35-Votes/Votes.java) |
| [83](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=83) | 接雨水与左右最大值 | [补充题](../1-personal-notes/13-array-algorithms/raw.md) | [Water](../4-complete-code/examples/36-Water/Water.java) |
| [84](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=84) | 不放回抽样与结果核对 | [补充题](../1-personal-notes/13-array-algorithms/raw.md) | [UniqueDraw](../4-complete-code/examples/37-UniqueDraw/UniqueDraw.java) |

[返回目录](#toc)

<a id="mes"></a>

## Mini MES 教学规则与验证场景

摘自原始规划第 4.4～4.5 节，为后续实现目标；当前均未实现。实现时记录对应代码与验证证据。

### 4.4 状态与核心规则

批次主状态：

```text
READY（待加工） ──开工──> RUNNING（加工中）
     ↑                         │
     └── 非最后一步完工 ────────┘

RUNNING ──最后一步完工──> COMPLETED（完成）
READY   ──符合条件的报废──> SCRAPPED（报废，仅规则设计或扩展）
```

非最后一步完工后，当前步骤必须前进一次，再回到 READY。Hold 是独立的限制信息；本项目中有有效 Hold 的 READY 批次不能开工。

设备状态可以先使用 IDLE、RUNNING、MAINTENANCE、FAULT。后两种状态拒绝开工。

必须实现的规则：

1. 批次号唯一；新建时晶圆数为正数；同一晶圆不能同时归属两个有效批次。
2. 只有 READY、无有效 Hold 的批次才能开工。
3. 开工时检查当前步骤、设备可用状态、资格和配方版本匹配。
4. 一台教学设备同一时间只能被一个批次占用。
5. 只有 RUNNING 批次能完工，且设备与活动加工记录一致。
6. 开工、完工中的批次、设备、履历更新必须在同一数据库事务内完成。
7. 拆批只允许在教学模型规定的待加工、未占用设备状态下执行；明确 Hold 限制；保留来源关系。
8. 并发与重复请求不得产生重复占用、重复履历或多次步骤推进。
9. 同一幂等键复用不同参数时应拒绝，防止请求被错误识别为同一次操作。
10. 日志和履历能根据批次号、设备号、请求号串起主要操作。

### 4.5 只做规则设计的业务

合批、返工、报废、权限审批、复杂资格和配方变更，至少写出：

- 谁可以操作，为什么需要操作。
- 输入、前置条件、受影响对象。
- 操作后的状态和数量变化。
- 哪些情况必须拒绝。
- 应保存哪些关联、履历和审批证据。

时间允许再选择一个实现。核心流转没有通过验收前，不扩展这些功能。

下列场景摘自原始规划，全部待验证，不代表当前实现能力。

### 6.1 项目必须覆盖的关键场景

| 编号 | 场景 | 期望业务结果 | 主要证据 |
|---|---|---|---|
| T01 | 正常创建批次 | 批次和晶圆身份建立，编号与数量正确 | 响应、批次/晶圆查询 |
| T02 | 重复编号或非法数量 | 明确拒绝，不新增错误数据 | 错误返回、数据库 |
| T03 | Hold 后开工 | 拒绝开工 | 状态、Hold 记录、无新加工记录 |
| T04 | Release 后正常开工 | 占用正确设备，建立活动履历 | 批次、设备、履历 |
| T05 | 错误工序、设备资格或配方 | 拒绝，数据不发生部分变化 | 错误原因及相关表 |
| T06 | 正常完工 | 释放设备，只推进一步 | 当前步骤与结束履历 |
| T07 | 最后一步完工 | 批次完成，不再推进到不存在的步骤 | COMPLETED 状态 |
| T08 | 更新中途异常 | 整组更新回滚 | 操作前后快照 |
| T09 | 同批次并发开工 | 只有一次业务效果 | 独立请求结果、唯一活动履历 |
| T10 | 两批次抢同一设备 | 最多一批占用成功 | 设备归属、两批状态、履历 |
| T11 | 同键顺序或并发重试 | 只有一次效果，可确认原结果 | 幂等记录、履历与设备 |
| T12 | 同键不同参数 | 拒绝，不能返回另一请求的结果 | 参数摘要与错误返回 |
| T13 | 提交成功后响应丢失 | 再请求可确认原成功 | 原结果和无重复变更 |
| T14 | 正常拆批 | 数量守恒，身份和来源可追溯 | 晶圆归属、源目标关联 |
| T15 | 非法拆批或拆批中途失败 | 拒绝或整体回滚 | 无部分转移、无错误关联 |
| T16 | 数据库断开、配置或端口错误 | 可定位原因，失败不误报成功 | 日志、进程/端口、配置检查 |
| T17 | 数据备份恢复 | 独立测试库中数据可用 | 表结构、样本记录、关键查询 |

不要求每个场景都写复杂自动化测试。纯业务规则适合单元测试；SQL、约束、事务、锁和幂等竞争要用真实测试数据库验证；启动与故障定位可以保留手工记录。

并发测试的重点是证明请求确实发生交错，并检查整体数据；单纯重复运行普通串行测试不能证明并发安全。



### 结果记录

[返回目录](#toc)
