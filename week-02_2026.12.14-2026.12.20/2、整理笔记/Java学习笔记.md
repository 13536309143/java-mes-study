# Java 21 学习笔记

按知识点复习，完整程序均附实测输出。示例按 Java 21 编写，代码与自测为 AI 补充。标注 P 的位置对应第二周原稿正文段落。

- [01　变量、数据类型与输入](#g1)
- [02　表达式与运算符](#g2)
- [03　分支与循环](#g3)
- [04　数组、查找与原地修改](#g4)
- [05　方法、运行时与类](#g5)
- [06　综合算法练习](#g6)
- [07　封装、构造与类成员](#g7)
- [08　继承、多态与接口](#g8)
- [09　字符串与集合](#g9)
- [10　文字格斗综合项目](#g10)
- [11　常用类与精确计算](#g11)

<a id="g1"></a>

## 01　变量、数据类型与输入

### 01　程序结构、注释与输出

**一行输出从哪里开始执行？**

本书每个文件都有一个同名 public 类。main 是这里的程序入口，方法体内的语句按顺序执行。public 表示公开可访问，static 让入口不依赖事先创建的对象，void 表示不返回结果，args 是字符串数组。

print 输出后不换行，println 追加换行。双斜杠到行尾是注释，斜杠星号和星号斜杠之间可以写多行注释。字符串里的双斜杠只当作文字。

完整代码　Program.java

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

实际输出

```text
Java 21
A	B
"完成"
```

**动手改一改**　把第一处 print 换成 println，观察 21 移到哪一行。

**参考答案**　第二行。原有的前导空格仍会保留。main 是方法名，String 和 System 是类名，class 才是关键字。

[对应课程第 7,9–10 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=7)

### 02　字面量、字符与字符串

**为什么 8、'8' 和 "8" 都能显示 8，和 1 相加却不同？**

字面量是直接写在代码里的值。整数 8 用于数值计算，单引号包围的 '8' 是一个 char，双引号包围的 "8" 是字符串。char 参与普通整数加法时提升为 int，字符 '8' 对应 56。

true 和 false 是布尔字面量，null 表示空引用。声明 String 变量后可以保存 null，但不能在空引用上直接调用方法。空串有长度，长度为零。

完整代码　Literal.java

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

实际输出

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

### 03　声明、赋值、标识符和作用域

**账户余额先增加再扣减，哪一步的值会被保留？**

变量有类型、名称和当前值。等号右边先求值，再将结果存回左边。int balance = 10 建立初始值，balance = balance + 5 使用的是更新前的 10。

局部变量在读取前必须明确赋值。代码块内声明的 fee 只在块内有效。标识符应表达用途，不能用数字开头、不能用保留关键字，类名常用大驼峰，变量名用小驼峰。

完整代码　Variable.java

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

实际输出

```text
13
```

**动手改一改**　把最后一行改为打印 fee，为什么编译失败？

**参考答案**　离开右花括号后，局部变量 fee 已不在作用域中。若后续还要用它，应在外层声明。

[对应课程第 13–15,19 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=13)

### 04　八种基本类型、范围与溢出

**怎样为数量、金额示例、字符和状态挑类型？**

整数 byte、short、int、long 分别是 8、16、32、64 位有符号数。n 位有符号整数的范围是 −2^(n−1) 到 2^(n−1)−1。例如 byte 的范围为 −128～127。

float 和 double 分别是 32、64 位浮点数，注意精度；char 表示 16 位 UTF-16 码元；boolean 只表示真或假。不要假定 boolean 的内存占用。较大的 long 字面量加 L，float 字面量加 F。编号若含前导零，应保留为 String。

完整代码　Types.java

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

实际输出

```text
127 300 3000000000
1.5 2.75 A true
-2147483648
2147483648
```

**动手改一改**　为什么 long x = max + 1 仍得到负数？

**参考答案**　右边先按 int 加法溢出，之后才转换成 long。要在加法前扩大至少一个操作数，例如 max + 1L。

[对应课程第 16–17 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=16)

### 05　键盘录入、分隔符与换行

**连续读取两个整数和一行文字时，为什么读到了空串？**

Scanner.nextInt() 读取下一个整数，通常停在其后的分隔符前。nextLine() 从当前处读取本行剩余内容并越过行分隔符。两个整数后立刻换行时，本行剩余长度为 0。

本题规定第一行放两个合法整数，第二行放姓名。先单独消费行尾，再读取姓名。若姓名和数字在同一行，应保留第一次 nextLine 的结果。一个程序共享一个标准输入读取器。

完整代码　ScannerInput.java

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

实际输出

```text
0
小林 30
```

**动手改一改**　第二个数字后多打两个空格会怎样？

**参考答案**　rest 含两个空格，长度变为 2。若要处理非数字输入，见下一节的整行解析。

[对应课程第 20–21 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=20)

### 06　整行解析、非法输入与结束条件

**输错一次后，怎样让程序继续接收下一行？**

每轮先用 hasNextLine 判断输入是否结束，再读取整行。这样错误文本也已被消费。strip 去掉首尾空白，parseInt 尝试把文本转成 int。格式不合法或超出范围都会触发 NumberFormatException。

能转换为整数只说明格式正确。数量必须大于零是另一条业务规则。遇到 q 主动结束，文件结束时循环自然退出。这里先使用循环和异常处理，后面再分解控制流程。

完整代码　Retry.java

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

实际输出

```text
请重输整数
需要正数
收到 25
```

**动手改一改**　先输 2147483648 再输 1，能继续吗？

**参考答案**　第一行超过 int 范围，打印重输提示。第二行仍能得到“收到 1”。

[对应课程第 20–22 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=20)

### 07　浮点公式与输入前提

**公式中有平方和除法，为什么先检查分母？**

原稿用体重除以身高的平方练习读取浮点数。本例输入单位为千克、米，只演示计算。用括号把分母作为整体，先乘后除。若写成 w / h * h，则按从左到右的顺序先除再乘。

浮点数除以零可能得到无穷大或 NaN。检查输入能否解析、是否有限且大于零，再检查结果。固定 Locale.ROOT 可让十进制小数点和输出格式一致。

完整代码　Formula.java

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

实际输出

```text
20.00
```

**动手改一改**　把第二个数改成 0，结果是什么？

**参考答案**　在除法之前就输出“无效输入”。两个输入无法解析时本例直接结束。

[对应课程第 18,22 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=18)

<a id="g2"></a>

## 02　表达式与运算符

### 08　整数除法、取余与数位拆分

**如何从 738 取出百位、十位、个位？**

整数相除向零截断，取余保留除不尽的部分。738 / 10 得 73，继续对 10 取余就留下十位 3。最低位直接取余，最高位可用除法去掉后两位。

例子限定在三位正整数。10 / 3 先给出 3，再赋给 double 也只有 3.0。要得到小数，除法发生前至少一边要是浮点数。整数除以零会抛异常。

完整代码　Digits.java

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

实际输出

```text
7
3
8
-3 -1
```

**动手改一改**　输入 105 时十位会丢吗？

**参考答案**　不会，105 / 10 得 10，10 % 10 得 0。负数取余的符号要注意被除数。

[对应课程第 23–24 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=23)

### 09　整除和余数的组合应用

**把总秒数转换成时、分、秒，为什么分钟还要取余？**

总分钟数含有整小时。先用总秒数除以 3600 得小时，再把剩余秒数除以 60 得分钟。最后对 60 取余得到秒。小时允许超过 23，因为这里计算持续时间。

也可写 seconds / 60 % 60。检查结果时，用小时乘 3600 加上分钟乘 60 和秒，应当回到原数。0 和 3599 能检验起点及进位前的边界。

**易错点**　Demo11 的计算和输出正确。注释中的 3661 % 3600 应直接写成 61，商 1 来自 3661 / 3600。

完整代码　TimeParts.java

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

实际输出

```text
1 1 1
3661
```

**动手改一改**　把输入改为 90061，为什么不能给小时再对 24 取余？

**参考答案**　持续时间是 25 小时 1 分 1 秒。对 24 取余会丢掉完整的一天。

[对应课程第 25 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=25)

### 10　自动提升、强制转换与字符运算

**两个 short 相加，结果还能直接给 short 吗？**

普通算术中，byte、short 和 char 通常先提升到 int。即使计算结果 300 能放进 short，变量相加的表达式类型仍为 int。强转要包住整个表达式，并先确认范围。

转成更宽的浮点类型也可能丢精度。16777217 转成 float 后再转回 int 就少 1。字符 'A' 加 1 得数值 66，转回 char 显示 B。字符加固定偏移量只适用于已知编码范围。

完整代码　Conversion.java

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

实际输出

```text
300
-126
16777216
B
```

**动手改一改**　(byte) a + b 与 (byte) (a + b) 一样吗？

**参考答案**　前者只转 a，做加法时又提升为 int。后者把和转成 byte，300 会变成 44。

[对应课程第 26,27 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=26)

### 11　加法与字符串拼接

**同样有两个数字和一段文字，为什么会输出 12 或 3？**

加号按左结合解析。1 + 2 先完成加法，遇到后面的字符串才转换成文本。若一开始左侧就是字符串，后续两个加号都用于拼接。

括号能明确表达先求和的意图。两个 char 用加号时会按数值运算，要输出连续字符可以先给出空串。

完整代码　Concat.java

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

实际输出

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

### 12　自增、自减与复合赋值

**赋值时读到的是更新前还是更新后的值？**

后置 x++ 先交出旧值再加一，前置 ++x 先加一再交出新值。自减同理。独立写成一条语句时，两种写法对 x 的最终影响相同。

复合赋值包含向左侧类型的转换。byte 的 127 加 1 后转回 byte 得 −128。这也解释了为什么 b += 1 能编译而 b = b + 1 通常不能。

完整代码　Update.java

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

实际输出

```text
3 5 5
5
3
-128
```

**动手改一改**　把 x++ 独立出来再赋值，如何保留旧含义？

**参考答案**　先写 int before = x，再写 x++。复杂表达式拆开后更容易检查每一步。

[对应课程第 29–30 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=29)

### 13　关系、逻辑、短路与三元表达式

**如何同时判断区间和除法是否安全？**

比较产生 boolean。闭区间 1～10 要同时满足下界和上界，区间外只要违反任一条件。不能连写 1 <= n <= 10，因为第一次比较已得到布尔值。

&& 左边为假就跳过右边，



 左边为真就跳过右边。布尔 & 和竖线单写时两边都求值，! 取反，^ 表示恰好一边为真。三元表达式只执行被选中的结果分支。

完整代码　Logic.java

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

实际输出

```text
true false
false
区间内
false
```

**动手改一改**　把除法前的 && 改成 & 会怎样？

**参考答案**　仍会计算右边的整数除法，抛 ArithmeticException。原练习 Demo15 采用开区间，所以 1 和 10 都得到 false。

[对应课程第 31–35 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=31)

<a id="g3"></a>

## 03　分支与循环

### 14　单分支、二选一和多档判断

**为什么 90 分必须先比较 90 再比较 60？**

if 只在条件成立时执行，else 处理另一种情况。else if 链只执行第一个成立的分支。若先判断大于等于 60，高分也会提前归入通过。

先排除范围外的值，再从高到低检查阈值。多个独立的 if 可以同时生效，这里用单独的 if 记录满分次数。大括号能让控制范围一目了然。

完整代码　Branch.java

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

实际输出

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

### 15　按顺序更新数值与比较优惠

**先受伤再恢复，能把两步合成一次加减吗？**

第一周例子约定生命最低为 1，恢复后最高为 200。原生命 5，受到 12 点伤害后要先保底到 1，再恢复 10，最终为 11。如果直接算 5 − 12 + 10 会得到 3。

比较两个优惠也要先分别算最终金额。这里用整数分计算，满 100 元减 10 元和九折在 100 元时刚好相同。比较要留出相等的分支。本例的金额保证可整除且乘法不溢出。

完整代码　Bounds.java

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

实际输出

```text
11
同价
```

**动手改一改**　第二周完整项目也要保底到 1 吗？

**参考答案**　项目允许生命降到 0 以判定结束。项目的最低伤害和最低生命是两个不同约束。

[对应课程第 14,37–40 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=14)

### 16　传统 switch、箭头分支与 yield

**何时需要 break，何时用 yield？**

传统冒号分支匹配后继续向下执行。把多个 case 放在同一段语句前可以共用逻辑，执行完用 break 退出。箭头分支不穿透。离散选项适合 switch，连续区间通常用 if。

switch 表达式必须覆盖所有可能情况。箭头右侧可直接给值，在语句块中用 yield 给出结果。普通变量不能当常量标签，适用的编译期常量表达式可以。Java 21 的字符串选择值为 null 时要单独处理。

完整代码　SwitchForm.java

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

实际输出

```text
周末
5
```

**动手改一改**　把 op 改成 null；再试 "/"。输出多少？

**参考答案**　分别得到 0 和 2。只留下 default 无法处理 null。分支给出整数，要用兼容的类型接收。

[对应课程第 41–42 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=41)

### 17　for、求和、计数与数列递推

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

完整代码　ForLoop.java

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

实际输出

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

### 18　while 与有上限的奇偶递推

**已知停止条件但不知道次数，如何保证运行有出口？**

while 进入循环前先检查条件，可能一次都不执行。奇偶递推对偶数除以 2，对奇数做 3n+1。初始值为 1 时，重复到 1 就停止的版本不会先变成 4。

这里限定正整数、最多 100 步，并在乘法前检查 long 上界。样例到达 1 只能说明这个输入的行为。打印每一步有助于检查更新顺序。

完整代码　WhileLoop.java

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

实际输出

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

### 19　do-while、break 和 continue

**菜单至少展示一次，什么时候跳过本轮，什么时候彻底退出？**

do-while 先执行循环体再判断，最后有分号。while(true) 则持续执行直到遇到 break、return 等出口。普通 break 退出最近一层循环或 switch。

continue 跳过本轮剩余语句。在 while 中，应先更新控制变量或读取新输入。否则下一轮可能再次走进同一条 continue 分支。

完整代码　Control.java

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

实际输出

```text
1
1
2
4
```

**动手改一改**　把 continue 改为 break 后还会打印 4 吗？

**参考答案**　不会。首次遇到 3 时整个 while 就结束。do-while 的第一次执行不受末尾条件影响。

[对应课程第 48–51 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=48)

### 20　猜数、反馈与次数限制

**怎样把输入、比较和退出组合成一轮可复现的游戏？**

练习固定目标 7，便于每次核对相同结果。先判断有没有可读的整数，再消耗一次机会。偏小或偏大要给提示，正确时用 return 结束本次程序。

本例只接受整数，遇到无效输入就停止，三次都没猜中也会结束。想改为随机目标时，把 7 换成 new Random().nextInt(10) + 1，并重新记录每次目标。

完整代码　Guess.java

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

实际输出

```text
小了
大了
猜中 3
```

**动手改一改**　第一轮就输入 7，后面的值还会读取吗？

**参考答案**　不会。return 结束 main，程序不会继续打印“结束”。

[对应课程第 52 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=52)

### 21　嵌套循环、图形与乘法表

**每行列数不同时，内层循环的上界由谁决定？**

外层 row 控制行，内层 col 从 1 走到 row。前三行的乘法式个数是 1+2+3。若打印 n 行，总次数是 n(n+1)/2。只有知道每层执行次数，才能判断时间复杂度。

行内用 print，整行完成再 println。制表符跳到下一个制表位，具体宽度取决于终端。下面用显式分隔符避免行末多余空格，并演示三行递减缩进。

完整代码　NestedLoop.java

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

实际输出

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

<a id="g4"></a>

## 04　数组、查找与原地修改

### 22　创建数组、访问下标与遍历

**怎样创建五个位置，又怎样知道实际填了几个？**

已知内容时用静态初始化，已知长度时用 new int[长度]。数组创建后长度固定，合法下标从 0 到 length − 1。数值元素默认 0，boolean 为 false，引用为 null。

按下标循环能改写槽位，增强 for 更适合只读取值。给增强 for 中的 int 临时变量赋值不会改数组。长度为 0 的数组可以遍历，null 不能读取 length。

完整代码　ArraysIntro.java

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

实际输出

```text
[8, 12, 0, 0, 0]
2 / 5
true
```

**动手改一改**　如何只处理已经录入的数据？

**参考答案**　循环用 i < size。未使用的位置虽然也有 0，却不能当作已经录入。在读取 target[0] 前也要检查 size。

[对应课程第 56–62 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=56)

### 23　顺序查找与统计次数

**同时需要首次位置和总次数，找到一次能退出吗？**

用 −1 表示还没找到，因为 0 是合法下标。每次命中都计数，但仅在首次命中时写入 first。若提前 break，后面的相同值会漏掉。

逐项访问一次，时间随数组长度线性增长，额外只用几个变量。对空数组，循环不运行，保持 −1 和 0 即可。

完整代码　Search.java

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

实际输出

```text
0 3
```

**动手改一改**　查找 9 会得到什么？

**参考答案**　首次下标 −1，次数 0。若只问是否存在，第一次命中时就能结束。

[对应课程第 63 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=63)

### 24　最大值、最小值与位置

**全是负数时，为什么最大值不应从 0 开始？**

擂台法用一个真实元素作初值。之后读到更大的数就更新最佳下标。每一轮结束时，best 指着已扫描部分的最大值。

若两个值同为最大，严格大于保留第一次出现的位置，大于等于会改成最后一次。空数组没有最大值，要先决定退出还是抛异常。

完整代码　Maximum.java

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

实际输出

```text
-2 1 -9
```

**动手改一改**　将 > 改为 >=，哪个结果发生改变？

**参考答案**　最大值保持 −2，下标从 1 变为 3。最小值仍为 −9。

[对应课程第 64 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=64)

### 25　随机交换与 Fisher–Yates 洗牌

**每次都和全数组的任意位置交换，为什么可能有偏？**

三个元素各随机挑三种下标，共有 27 条等概率路径，但有 6 种排列。27 无法均分成 6 份。Fisher–Yates 从末尾向前，每次只在还没确定的区间中等概率选一个。

i 从末尾缩到 1，选 j 时写 nextInt(i+1) 才能包含 i 自身。先存临时值再交换，确保不丢元素。固定种子方便复现，排序后可再查元素是否齐全。

完整代码　Shuffle.java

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

实际输出

```text
[5, 4, 1, 3, 2]
[1, 2, 3, 4, 5]
```

**动手改一改**　若 j 只能选到 i − 1，会漏掉什么？

**参考答案**　当前位置不可能保留它原来的元素，整体保持原顺序的排列就不能产生。一次排序检查只能验证元素没丢，无法证明均匀性。

[对应课程第 65 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=65)

### 26　快慢指针与有序数组去重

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

完整代码　Dedup.java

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

实际输出

```text
3 / 5
[1, 2, 3]
```

**动手改一改**　改成 [1,2,1] 还会去掉第二个 1 吗？

**参考答案**　不会。相同值被隔开了。若允许改变顺序，可先排序。Arrays.copyOf 仅用于展示，原地处理本身只需常量额外空间。

[对应课程第 66–68 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=66)

<a id="g5"></a>

## 05　方法、运行时与类

### 27　定义方法、形参与返回值

**为什么打印出结果后，调用处仍然得不到可用的值？**

方法签名中的参数说明需要什么输入。调用时的实参按顺序给形参赋值。返回类型说明能交付什么结果，return 把结果交回调用处。void 只表示没有返回值，仍能完成打印等操作。

把判断、计算和展示分开。下面 add 的第一个参数先转 long，避免两个 int 在相加时先溢出。show 负责展示，调用者可以在展示前继续计算。

完整代码　Methods.java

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

实际输出

```text
合计 30
```

**动手改一改**　能否写 long x = show(10)？

**参考答案**　不能。show 的返回类型为 void。若要后续使用结果，应保存 add 返回的值。

[对应课程第 69–71 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=69)

### 28　数组参数、提前返回与格式化

**打印前 n 项，怎样避免越界和末尾多一个逗号？**

先规定边界。null 返回提示，n 小于 0 按 0 处理，大于数组长度则取数组长度。把分隔符放在第 2 项及后续项前，就不需要删除最后一个逗号。

数组参数得到引用的副本。此例只读取元素并返回一个字符串，由调用者选择如何展示。return 后本次方法结束，空引用不会继续执行下面的 length 读取。

完整代码　PrintArray.java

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

实际输出

```text
[4, 8]
[4, 8, 9]
无数组
```

**动手改一改**　传入长度为 0 的数组会返回什么？

**参考答案**　返回 []。对很长的数组，循环里反复拼接可改用后面的 StringBuilder。

[对应课程第 70–73 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=70)

### 29　重载与编译期选择

**同名方法怎么知道调用的是哪一个？**

重载（overload）让同名方法拥有不同的参数列表。可以改变参数个数、类型或不同类型的顺序。参数名字和返回类型不能单独区分重载。

编译器根据调用处能看到的参数类型选适用方法。Object 变量即便引用的是字符串，传给 pick 仍选择 Object 版本。后面的重写则涉及运行时对象。

完整代码　Overload.java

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

实际输出

```text
对象
文本
JavaJava
```

**动手改一改**　把 pick(x) 改成 pick((String) x) 会怎样？

**参考答案**　本例实际对象是字符串，转换成立，选择 String 版本。对其他对象强转可能失败。

[对应课程第 72–73 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=72)

### 30　方法栈帧、引用与值传递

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

完整代码　PassValue.java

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

实际输出

```text
99 42
5 8
true
```

**动手改一改**　交换 change 最后两条赋值的顺序会怎样？

**参考答案**　先重新绑定参数再写入，外面的数组保持 5，新数组的首项变为 8。每次方法调用的局部变量彼此独立。

[对应课程第 74–78 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=74)

### 31　类、对象、字段与实例方法

**创建两只狗时，为什么给一只改名不会影响另一只？**

类给出字段和行为的定义。每次 new 创建一个实例，实例字段属于各自的对象。没有显式初始化的引用字段默认为 null，int 字段默认为 0。局部变量在读取前仍要明确赋值。

原稿中的 JavaBean 示例按约定使用无参构造和属性访问方法。这里先用简单字段观察对象身份，再在第二周把字段收进 private。变量 c = a 只复制引用，不创建第三只狗。

完整代码　Objects.java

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

实际输出

```text
小黑 1
小白 0
true
```

**动手改一改**　把 c = a 改成 c = new Dog() 呢？

**参考答案**　c.age 的变化只影响第三只狗。a.age 仍为 0，c == a 为 false。

[对应课程第 85–87 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=85)

#### 第一周综合练习 · 批次统计

按行输入 A 25 2、B 18 1、q，依次表示两条记录及退出指令。统计结果为两批共 43 片，最大为 A。输入 s 查看当前汇总。数量为正整数，优先级为 1～3，最多 100 条，同号按多次录入统计。

LotSummary.java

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

<a id="g6"></a>

## 06　综合算法练习

### 32　删除指定值与稳定压缩

**怎样删除所有 2，并保持其余元素的先后顺序？**

用 read 检查每一个值，用 size 指向下一处可写位置。保留规则从“与前一个不同”变为“当前值不等于目标”。这道题不要求排序。

写指针从不超过读指针，尚未检查的数不会被覆盖。每个数只检查一次，时间 O(n)。返回有效长度，后面的旧值不要继续参与统计。

完整代码　DeleteValue.java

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

实际输出

```text
[3, 4]
```

**动手改一改**　全是 2 时会怎样？

**参考答案**　size 始终为 0。打印有效前缀得到 []，原数组长度保持不变。

[对应课程第 79 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=79) · AI 补充题

### 33　随机分配与总量守恒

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

完整代码　Share.java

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

实际输出

```text
[4, 3, 2, 1]
10
```

**动手改一改**　如果只有 4 分呢？

**参考答案**　每个人恰好 1 分。若只有 3 分，前置条件不成立，本例直接返回。

[对应课程第 80 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=80) · AI 补充题

### 34　双指针归并与中位数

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

完整代码　Median.java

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

实际输出

```text
[1, 2, 3, 4]
2.5
```

**动手改一改**　把 a 换成空数组，b 换成 [1,3,5] 呢？

**参考答案**　边界条件会连续选择 b，两个中间下标都是 1，结果为 3.0。

[对应课程第 81 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=81) · AI 补充题

### 35　用下标分类计数

**编号 1 到 3 的三位候选人，如何一次遍历完成计票？**

让编号本身做下标，多留一个不用的 0 号位置。有效票增加对应槽位，无效票单独计数。检查范围时先判下界再判上界，避免数组越界。

一次扫描后，所有合法票数之和加无效票数应当等于原始记录总数。若编号很稀疏，用数组可能浪费空间，后续可换成映射。

完整代码　Votes.java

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

实际输出

```text
1号 1
2号 2
3号 1
无效 2
```

**动手改一改**　给 3 号再加一票后，谁是第一名？

**参考答案**　2 号与 3 号并列。若要输出全部第一名，可先求最大票数，再遍历输出等于它的编号。

[对应课程第 82 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=82) · AI 补充题

### 36　接雨水与左右最大值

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

完整代码　Water.java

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

实际输出

```text
7
```

**动手改一改**　把数组改成 [1,2,3]，为什么得到 0？

**参考答案**　每个位置至少有一侧最高值等于自身高度，无法围成凹槽。

[对应课程第 83 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=83) · AI 补充题

### 37　不放回抽样与结果核对

**怎样从两个号码池中各取一组不重复的数？**

作为第 84 集的数组练习，前区从 1～35 取 5 个，后区从 1～12 取 2 个。先列出候选数组，逐次把随机选中的数交换到前端。下次只在尚未选过的区间内选。

每个区内不能重复，两区之间可以出现相同数字。固定种子仅用于复现。校验时可分别检查长度、范围和去重后的元素数。原题具体奖项规则未纳入本例。

完整代码　UniqueDraw.java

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

实际输出

```text
[4, 24, 26, 28, 32]
[7, 11]
```

**动手改一改**　为什么每次都用 i + nextInt(n - i)？

**参考答案**　随机下标必须落在 [i,n) 内，这样不会换走已选定的前 i 项。将 k 改成 n 可得到完整号码池。

[对应课程第 84 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=84) · AI 补充题

<a id="g7"></a>

## 07　封装、构造与类成员

### 38　封装与数据校验

**把年龄设成 private，为什么还可能出现负数？**

原稿用 Dog 的年龄说明封装（encapsulation）。示例先设为 2，再传入 −200。校验失败时保留 2，这条推理正确。学生练习则用同一个对象记录几次变化，体重依次是 60、70、67、67 千克。

private 限制谁能直接访问字段。真正决定“允许写入什么”的是构造方法和修改方法。test1.Student 的 setAge 直接赋值，全参构造也直接赋值，两个入口都可能写进负数。可以把规则集中在同一处，并明确失败时保留旧值还是抛出异常。

学生练习里 getWeight 读值、加 10、setWeight 写回是可行做法。若多处都要调整体重，也可以由对象自己提供 changeWeight 方法。只读属性可以只提供查询方法。

**易错点**　P41 的 d.name 与原稿前文的 private name 冲突。外部测试类应写 d.setName("小白")。0～30 是这道练习的约定。学生程序还没有输出题目中的学校。

完整代码　Encapsulation.java

```java
public class Encapsulation {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.setAge(2);
        System.out.println(dog.setAge(-200));
        System.out.println(dog.getAge());
    }

    static class Dog {
        private int age;
        int getAge() { return age; }
        boolean setAge(int n) {
            if (n < 0 || n > 30) return false;
            age = n;
            return true;
        }
    }
}
```

在源码目录运行 `java Encapsulation.java`。

实际输出

```text
false
2
```

**动手改一改**　年龄原来是 2，依次传 30 和 31，最终是多少？

**参考答案**　30。第一次成功，第二次返回 false。再试 0 与 −1，确认下边界。

[对应课程第 88–89 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=88) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

### 39　this、构造方法与对象引用

**同样写 age，什么时候改到了对象，什么时候只改了形参？**

原稿的局部变量 age 为 10，未赋值的 int 实例字段为 0。局部同名变量遮蔽字段。this 是当前对象的引用，this.age 选中字段。age = age 只把形参赋给自身，原字段可能已经有值。

构造方法（constructor）与类同名且没有返回类型。new 选择匹配的构造方法。Java 21 中可以在首条语句写 this(...) 委托本类其他构造，或 super(...) 调父类构造。this.show() 才是普通实例方法调用。

接上周的数组实验。调用方法时复制的是引用的值。两个变量能指向同一个 Student，借一个引用改年龄，另一个也能看见。把形参改指向新对象，调用者的变量仍指向原对象。

**易错点**　P313 的无参和全参是练习约定。普通类没有声明任何构造器时才隐式提供默认构造器。只提供带参构造可以要求创建时就给出必要数据。链式 setter 还要返回 this。

完整代码　Constructor.java

```java
public class Constructor {
    public static void main(String[] args) {
        Student s = new Student(18);
        Student.change(s);
        System.out.println(s.age);
        System.out.println(new Student().age);
    }

    static class Student {
        private int age;
        Student() { this(0); }
        Student(int age) { this.age = age; }
        void birthday() { age++; }
        static void change(Student s) {
            s.birthday();
            s = new Student(99);
        }
    }
}
```

在源码目录运行 `java Constructor.java`。

实际输出

```text
19
0
```

**动手改一改**　对 new Student(18) 调 change，调用方随后读到多少？

**参考答案**　19。先改了共享对象，再只改了局部形参。若删除显式无参构造，main 中的 new Student() 将无法编译。

[对应课程第 90–96 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=90) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

### 40　静态字段、工具类与状态共享

**换一位老师，两名学生为什么都显示了新名字？**

原稿里学生姓名各自独立，teacherName 却属于 Student 类。两个实例读的是同一份类变量（static field）。Student.teacherName 比用某个学生引用来访问更能表达共享含义。

实例方法有接收对象，可以读取该对象的字段。静态方法没有当前实例，仍然能通过参数访问某个对象。工具方法适合只依赖参数的操作，例如数组求最大值。空数组没有最大值，需要先决定如何报告。

只提供静态方法的工具类可以用私有构造器阻止误建实例。项目的 EnemyCharacter.randomOpponent(random, wins) 则是静态工厂方法，它返回新对手，每场都有独立的生命值。

**易错点**　P323～326 的“静态区”和“直到程序结束”是过度简化。按类理解共享即可，类也可能卸载。P505 的“静态只能调用静态”漏了“没有显式实例时”这个前提。

完整代码　Shared.java

```java
public class Shared {
    public static void main(String[] args) {
        Student a = new Student("小林");
        Student b = new Student("小明");
        Student.teacher = "王老师";
        a.show();
        b.show();
        System.out.println(max(new int[]{-5, -3}));
    }

    static class Student {
        static String teacher;
        String name;
        Student(String name) { this.name = name; }
        void show() { System.out.println(name + " " + teacher); }
    }
    static int max(int[] a) {
        if (a == null || a.length == 0) throw new IllegalArgumentException();
        int best = a[0];
        for (int n : a) best = Math.max(best, n);
        return best;
    }
}
```

在源码目录运行 `java Shared.java`。

实际输出

```text
小林 王老师
小明 王老师
-3
```

**动手改一改**　把每个角色的 hp 改成 static 会怎样？

**参考答案**　角色将共用生命值。一个受伤，另一个读到的生命也会变。POINTS 这种统一规则才适合共用。

[对应课程第 97–100 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=97) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

### 41　final 与枚举的使用边界

**哪些值可以修改，哪些选项应该在定义时就列全？**

final 变量在完成赋值后不能重新赋值。局部变量可以稍后赋值，但每条读它的路径上都必须先明确赋值。final 引用限制重新指向，数组元素仍能改变。final 方法禁止重写，final 类禁止派生子类。

枚举（enum）用命名实例表示有限集合。原稿的季节与订单状态、项目的敌人类型都适合这种表示。常量列表先于字段和方法。后面还有成员时用分号隔开。枚举构造器只能是私有的，省略访问修饰符也可以。

values() 按声明顺序给出常量数组。valueOf 按常量名精确匹配，和自定义中文描述无关。枚举能实现接口，不能另写 extends 继承普通类。switch 可按枚举常量分支。

**易错点**　P623～631 的“第一行”指声明次序。枚举常量是枚举实例，能作 case 标签。Java 语言所称的常量变量限于以常量表达式初始化的 final 基本类型或 String，不能把两者混同。

完整代码　Seasons.java

```java
public class Seasons {
    public static void main(String[] args) {
        final int[] points = {1, 2};
        points[0] = 8;
        System.out.println(points[0]);
        Season s = Season.valueOf("SPRING");
        System.out.println(s == Season.SPRING);
        for (Season season : Season.values()) System.out.println(season.label);
    }

    enum Season {
        SPRING("春"), SUMMER("夏"), AUTUMN("秋"), WINTER("冬");
        final String label;
        Season(String label) { this.label = label; }
    }
}
```

在源码目录运行 `java Seasons.java`。

实际输出

```text
8
true
春
夏
秋
冬
```

**动手改一改**　把 SPRING 换成“春天”会怎样？

**参考答案**　这里的 valueOf 会抛 IllegalArgumentException。原练习的 getName() 才会返回中文名称。

[对应课程第 101–103 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=101) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

<a id="g8"></a>

## 08　继承、多态与接口

### 42　继承、重写与构造顺序

**Student 为什么可以直接 eat，却要把 name 交给 Person 初始化？**

原稿把学生和其他人员共有的姓名、年龄与行为提到 Person。继承（inheritance）适合表达“学生是一种人”。一个类只有一个直接父类，可以多层继承。Student 自己再定义 school 和 study。

构造器不会被继承。执行 new Student 时，先沿构造调用链完成父类部分的初始化，再完成本类的实例初始化和构造器剩余语句。父类的私有字段由父类负责维护。子类可通过公开的 getName() 读取。

在普通子类构造器中，没有显式 this(...) 或 super(...) 时会隐含 super()。如果找不到可访问的无参父类构造，就要显式选择可用构造。super.show() 选择父类实现，@Override 让编译器检查重写意图。

**易错点**　P810 的“父类只有有参构造，子类会报错”缺少条件。例中的 Student 可以编译，因为显式传了 n。P855 所说框架是否需要无参构造，取决于实例化方式。

完整代码　Parents.java

```java
public class Parents {
    public static void main(String[] args) {
        Student s = new Student("小林");
        System.out.println(s.label());
    }

    static class Person {
        private final String name;
        Person(String n) {
            name = n;
            System.out.println("父类初始化");
        }
        String getName() { return name; }
        String label() { return getName(); }
    }
    static class Student extends Person {
        Student(String n) {
            super(n);
            System.out.println("子类初始化");
        }
        @Override String label() { return super.label() + "同学"; }
    }
}
```

在源码目录运行 `java Parents.java`。

实际输出

```text
父类初始化
子类初始化
小林同学
```

**动手改一改**　删掉上例的 super(n) 会怎样？

**参考答案**　编译器尝试调用 Person()，该构造不存在。实际 test4.Person 有空参构造，因此两个例子要分开判断。

[对应课程第 104–111 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=104) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

### 43　哪些成员能继承，哪些能访问

**为什么同一个 Dog 对象，换个变量就不能读取 c？**

先问父类成员能否成为子类成员，再问这行代码能否访问它，最后问子类能否改变实现。private 成员不被子类继承，但子类实例中仍有父类声明的实例字段，父类方法可以读写它们。构造器也不被继承。

普通顶层类之间，private 限于本类，省略修饰符限于同包，protected 还允许跨包子类按规则访问，public 在声明类型可访问时对外开放。同一顶层类内的嵌套类型可访问彼此的私有成员。

跨包子类 Dog 访问父类受保护的实例字段时，限定表达式的编译期类型要是 Dog 或其子类。看 com.b.Dog.compareReferences，dog 和 animal 指向同一对象，编译器仍分别检查它们。

**普通类成员访问表，假设声明类本身可见**

| 修饰符|本类|同包其他类|跨包子类|跨包无关类 |
|---|---|---|---|---|
| private|可以|不可以|不可以|不可以 |
| 不写|可以|可以|不可以|不可以 |
| protected|可以|可以|受引用类型限制|不可以 |
| public|可以|可以|可以|可以 |

**易错点**　P898～901 把继承和重写混在了一起。满足继承条件的 final 实例方法能继承、不能重写。父类可访问的静态方法可继承，同签名静态方法发生隐藏。接口静态方法另有规则。虚方法表是说明动态分派的一种实现模型。 本节单文件演示可继承的方法。跨包访问见独立的 AccessDemo 工程。

完整代码　Access.java

```java
public class Access {
    public static void main(String[] args) {
        Child x = new Child();
        System.out.println(x.value());
        System.out.println(Child.shared());
        System.out.println(x.read());
    }

    static class Parent {
        private int value = 7;
        protected int count = 3;
        public final int value() { return value; }
        public static int shared() { return 9; }
    }
    static class Child extends Parent {
        int read() { return count; }
    }
}
```

在源码目录运行 `java Access.java`。

实际输出

```text
7
9
3
```

**动手改一改**　P1116 说跨包只能用 this 或 super，反例在哪里？

**参考答案**　dog.c 合法，dog 甚至可以是另一只 Dog。去掉访问限制会掩盖练习真正要观察的声明类型差别。

[对应课程第 112–113 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=112) · [JLS 第 6 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

#### 跨包访问 · 五个 Java 文件

在压缩包的 access 目录运行 run.cmd，或编译两个包后运行 com.b.AccessDemo。观察同包、跨包子类与跨包普通类的区别。

Animal.java

```java
package com.a;

public class Animal {
    private int a = 10;    // 私有
    int b = 20;            // 默认权限，修饰符留空
    protected int c = 30;  // 受保护
    public int d = 40;     // 公开

    public void showInAnimal() {
        System.out.println("1. 本类 Animal");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("d = " + d);
    }
}
```

Dog.java

```java
package com.a;

public class Dog extends Animal {
    public void show() {
        System.out.println("\n3. 同包子类 com.a.Dog");

        // System.out.println("a = " + a); // 子类也不能直接访问父类的 private 字段
        System.out.println("b = " + b);    // 和 Animal 在同一个包，可以访问 b
        System.out.println("c = " + c);
        System.out.println("d = " + d);
    }
}
```

SamePackageTest.java

```java
package com.a;

public class SamePackageTest {
    public static void show() {
        System.out.println("\n2. 同包普通类 SamePackageTest");
        Animal animal = new Animal();

        // System.out.println("a = " + animal.a); // private 只能在 Animal 内访问
        System.out.println("b = " + animal.b);
        System.out.println("c = " + animal.c); // 同包时，无需继承也能访问 protected
        System.out.println("d = " + animal.d);
    }
}
```

AccessDemo.java

```java
package com.b;

import com.a.Animal;
import com.a.SamePackageTest;

public class AccessDemo {
    // 在 IDEA 中运行这个 main 方法。想看编译错误时，试着取消一行打印语句的注释。
    public static void main(String[] args) {
        System.out.println("Animal 的字段权限 | a 私有 | b 默认 | c 受保护 | d 公开");
        Animal animal = new Animal();
        animal.showInAnimal();
        SamePackageTest.show();

        // 两个包各有一个 Dog，用完整类名区分，方便对照。
        com.a.Dog samePackageDog = new com.a.Dog();
        samePackageDog.show();
        com.b.Dog otherPackageDog = new com.b.Dog();
        otherPackageDog.show();

        System.out.println("\n5. 跨包普通类 AccessDemo");
        // System.out.println("a = " + animal.a); // private 不可访问
        // System.out.println("b = " + animal.b); // 不在同一个包
        // System.out.println("c = " + animal.c); // 不同包，AccessDemo 也不是 Animal 的子类
        System.out.println("d = " + animal.d);

        otherPackageDog.compareReferences();
    }
}
```

Dog.java

```java
package com.b;

import com.a.Animal;

public class Dog extends Animal {
    public void show() {
        System.out.println("\n4. 跨包子类 com.b.Dog");

        // System.out.println("a = " + a); // private 不可访问
        // System.out.println("b = " + b); // 离开 com.a 后，默认权限失效
        System.out.println("c = " + c);    // 子类可以访问继承来的 protected 字段
        System.out.println("d = " + d);
    }

    public void compareReferences() {
        System.out.println("\n6. 跨包访问 protected 时，看看引用的声明类型");
        Dog dog = new Dog();
        Animal animal = dog; // 两个引用指向同一个对象

        System.out.println("dog.c = " + dog.c);
        // System.out.println("animal.c = " + animal.c); // 声明类型是 Animal，编译不通过
        System.out.println("animal.d = " + animal.d);    // public 不受这个限制
    }
}
```

### 44　多态、字段隐藏与安全转型

**为什么先打印“动物”，随后却是“小狗在吃狗粮”？**

原练习声明 Animal a = new Dog()。编译器先按 Animal 检查可访问成员，并决定字段或重载签名。运行时对可重写的实例方法按实际对象选择实现，这就是动态分派（dynamic dispatch）。

字段按表达式的编译期类型选取。Dog 和 Animal 各有一个 name，两个值可同时存在。子类没重写的方法可继续使用父类实现。多态引用本身不要求子类一定重写方法，重写让差异更显眼。

StudentManager.register(Person person) 接收三种用户，调用同一行 person.work()，分别执行学生、教师、管理员的实现。若只想给学生交作业，先用 instanceof 检查类型。

**易错点**　P1139～1144 还可写接口类型引用。向下转型没有把父类对象变成子类对象，只是检查并改变表达式的静态类型。不兼容的强转可能抛 ClassCastException。null 做 instanceof 测试为 false。

完整代码　Dispatch.java

```java
public class Dispatch {
    public static void main(String[] args) {
        Animal a = new Dog();
        System.out.println(a.name);
        a.eat();
        if (a instanceof Dog d) {
            System.out.println(d.name);
            d.bark();
        }
    }

    static class Animal {
        String name = "动物";
        void eat() { System.out.println("进食"); }
    }
    static class Dog extends Animal {
        String name = "小黑";
        @Override void eat() { System.out.println("小狗在吃狗粮"); }
        void bark() { System.out.println("汪汪"); }
    }
}
```

在源码目录运行 `java Dispatch.java`。

实际输出

```text
动物
小狗在吃狗粮
小黑
汪汪
```

**动手改一改**　让 a 指向真正的 Animal，哪几行发生变化？

**参考答案**　字段仍来自 Animal，eat 执行父类实现，if 块被跳过。直接写 a.bark() 始终不能通过编译。

[对应课程第 114–116 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=114) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [JLS 第 5 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html)

### 45　抽象类与接口的分工

**类都要工作，但工作内容不同，父类要把方法写到哪一步？**

抽象类（abstract class）可以保存实例状态、有构造器、提供具体方法，也可以声明没有方法体的抽象方法。它不能直接实例化。具体子类必须拥有所有抽象方法的实现，已有继承实现也可以满足要求。

接口（interface）描述能力。一个类能实现多个接口，接口也能扩展多个接口。接口字段隐含 public static final。接口没有实例构造器。没有方法体的普通接口方法隐含 public abstract，实现时不能降低可见性。

Java 8 引入接口默认方法和静态方法，Java 9 允许私有辅助方法。默认方法可为实现类提供行为，接口静态方法用接口名调用。两个无关接口提供相同签名的冲突默认方法时，类需要明确解决冲突。

**易错点**　P1732 和 P1735 是等价写法，同一接口里只能保留一条。P1750 只适合描述抽象方法。项目 Character 是抽象类，虽然它没声明抽象方法，这依然合法。

完整代码　Contract.java

```java
public class Contract {
    public static void main(String[] args) {
        Frog frog = new Frog();
        Animal animal = frog;
        animal.eat();
        Swim s = frog;
        s.start();
        Swim.rule();
    }

    static abstract class Animal {
        abstract void eat();
    }
    interface Swim {
        void swim();
        default void start() { prepare(); swim(); }
        private void prepare() { System.out.println("准备"); }
        static void rule() { System.out.println("遵守规则"); }
    }
    static class Frog extends Animal implements Swim {
        @Override void eat() { System.out.println("吃虫"); }
        @Override public void swim() { System.out.println("蛙泳"); }
    }
}
```

在源码目录运行 `java Contract.java`。

实际输出

```text
吃虫
准备
蛙泳
遵守规则
```

**动手改一改**　给不同继承树里的类添加游泳能力，哪种形式更合适？

**参考答案**　用 Swim 接口共享能力约定。若要共享姓名和初始化逻辑，可像 Person 那样用抽象父类。

[对应课程第 117–120 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=117) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [JLS 第 9 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html)

### 46　嵌套类、匿名内部类与 Lambda

**把一条排序规则交给集合，为什么能有几种不同写法？**

非静态成员内部类关联外部实例，用 outer.new Inner() 创建。静态嵌套类用 new Outer.Nested()，不需要外部实例。局部类定义在方法等局部作用域内。匿名类在 new 表达式中声明并创建，可继承类或实现接口。

局部类、匿名类与 Lambda 捕获局部变量时，变量必须是 final 或事实上不再赋值。捕获的引用指向可变列表时，仍能修改列表内容。匿名类不能显式声明构造器，编译器会隐式声明一个。需要初始化时能用实例初始化块。

Lambda 的目标类型须为函数式接口。匿名类中的 this 指向该匿名对象，Lambda 沿用外层作用域的 this。匿名比较器与 Lambda 都可按长度排序。Comparator.comparingInt(String::length) 用方法引用提取长度。

本例先按长度排序，pear 和 kiwi 都是 4 个字母，所以保留相对次序。最后切换比较器，apple 虽有 5 个字母，却排在最前。比较打印结果时只改动一条排序规则。

**易错点**　原练习第 11 项用的 String.CASE_INSENSITIVE_ORDER 是比较器常量，按忽略大小写的字典顺序排列。第 10 项预测的 this$0 在本机 javap 检查中未出现，不能依赖编译器字段名。

完整代码　Nested.java

```java
import java.util.*;

public class Nested {
    public static void main(String[] args) {
        Nested outer = new Nested();
        Inner inner = outer.new Inner();
        System.out.println(inner.read());
        System.out.println(new Box().read());
        int base = 4;
        class Local { int result() { return base + 1; } }
        System.out.println(new Local().result());
        var words = new ArrayList<>(List.of("pear","kiwi","apple","banana"));
        Comparator<String> byLength = new Comparator<>() {
            @Override public int compare(String a, String b) {
                return Integer.compare(a.length(), b.length());
            }
        };
        words.sort(byLength);
        System.out.println(words);
        words.sort((a, b) -> Integer.compare(a.length(), b.length()));
        words.sort(Comparator.comparingInt(String::length));
        words.sort(String.CASE_INSENSITIVE_ORDER);
        System.out.println(words);
    }

    private int n = 3;
    class Inner { int read() { return n; } }
    static class Box { int read() { return 8; } }
}
```

在源码目录运行 `java Nested.java`。

实际输出

```text
3
8
5
[pear, kiwi, apple, banana]
[apple, banana, kiwi, pear]
```

**动手改一改**　长度相同的 pear 和 kiwi 为什么没交换？

**参考答案**　List.sort 是稳定排序。用长度比较相等时保留先后。换成字典顺序会把 kiwi 放在 pear 前面。

[对应课程第 121–124 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=121) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [JLS 第 9 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html) · [JLS 第 15 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html)

<a id="g9"></a>

## 09　字符串与集合

### 47　读 API、导包与随机数的范围

**怎样从方法签名推出随机数能取到的最小值和最大边界？**

先查类所在的包、方法是否静态，再看参数、返回值和异常。java.lang 中的公开类型由编译单元隐式导入。同包类型通常可直接使用。其他包可以 import，也可以写全限定名。通配符不会递归导入子包。

Random.nextInt(10) 给出 0～9 的整数，加 1 得到 1～10。nextDouble() 范围是 [0,1)，nextDouble(1.5,2.7) 范围是 [1.5,2.7)。双参数调用要求有限的下界严格小于上界。

长度为 4 的字符串有 4 个字符位置和 5 个插入空隙。取字符时上界传 4，插入数字时传 5。固定种子方便重复观察；验证范围应检查边界条件，不能靠一次输出猜测。

**易错点**　P2039 和 test1.java 第三行注释写了 [0,10)，实际调用给了 1.5 和 2.7。P1998 的隐式导入发生在编译环节，包名相同还需要区分类型是否可见。

完整代码　Range.java

```java
import java.util.*;

public class Range {
    public static void main(String[] args) {
        Random r = new Random(7);
        double x = r.nextDouble(1.5, 2.7);
        System.out.println(x >= 1.5 && x < 2.7);
        StringBuilder b = new StringBuilder("ABCD");
        b.insert(r.nextInt(b.length() + 1), r.nextInt(10));
        System.out.println(b);
    }
}
```

在源码目录运行 `java Range.java`。

实际输出

```text
true
4ABCD
```

**动手改一改**　随机挑最后一个字母，能把 length() 当作字符下标吗？

**参考答案**　不能。末尾下标是 length() − 1。若用 insert 在末尾追加，才允许等于 length()。

[对应课程第 125 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=125) · [RandomGenerator](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/random/RandomGenerator.html)

### 48　String 的创建、比较与遍历

**屏幕都显示 abc，为什么有时比较会得到 false？**

双引号字面量可以复用同一实例。new String("abc") 显式创建新对象。== 对引用比较身份，equals 按字符串内容比较，equalsIgnoreCase 适合题目允许忽略大小写的字段。空串 "" 可以调用方法，null 不可以。

无参构造得到空串。可以从 char[] 构造文本，或从字节数组按字符集解码。new String(bytes) 使用默认字符集，字节 97～101 在 UTF-8 下恰好得到 abcde。与文件交互时可明确使用 StandardCharsets.UTF_8。

length 和 charAt 以 UTF-16 码元为单位。统计 ASCII 字母数字时可逐个扫描。要按 Unicode 码点遍历可用 codePoints()。登录练习中用户名精确比较，验证码忽略大小写，密码不要擅自改写。

**易错点**　P2115 的“有变量就必用 StringBuilder”过于绝对。常量变量可参与常量折叠，运行期拼接的具体实现也不固定。对可能为 null 的输入，可用已知非空字面量调用 equals。

完整代码　Strings.java

```java
import java.nio.charset.StandardCharsets;

public class Strings {
    public static void main(String[] args) {
        String a = "abc";
        String b = new String(a);
        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(new String(new char[]{'a','b','c'}));
        byte[] data = {97, 98, 99};
        System.out.println(new String(data, StandardCharsets.UTF_8));
        String face = "😀";
        System.out.println(face.length() + " " + face.codePointCount(0, face.length()));
        int count = 0;
        for (char c : "Java21".toCharArray()) if (Character.isDigit(c)) count++;
        System.out.println(count);
    }
}
```

在源码目录运行 `java Strings.java`。

实际输出

```text
false
true
abc
abc
2 1
2
```

**动手改一改**　一个表情 😀 的 length 是多少？

**参考答案**　2。它由一对代理码元表示。codePointCount(0, length()) 得到 1。一个视觉字符还可能含多个码点。

[对应课程第 126–127 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=126) · [String](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)

### 49　查找、截取、替换与清理文本

**如何只保留首字或最后四位，同时避免下标越界？**

substring(begin,end) 左闭右开，长度为 end − begin，要求 0 ≤ begin ≤ end ≤ length。单参数版本取到末尾。abcdefg 从 1 取到 5 得到 bcde。遮盖姓名时先排除空串，表情开头可用 offsetByCodePoints 找边界。

contains 判断是否包含一段文本，startsWith 和 endsWith 判断前后缀。indexOf、lastIndexOf 找不到返回 −1，起点命中是 0。replace 按字面替换，replaceAll 和 matches 使用正则。matches 要匹配整串。

trim 仅去掉两端不大于 U+0020 的码元，strip 按 Character.isWhitespace 处理，能去掉全角空格。toUpperCase 和 toLowerCase 的结果可能受语言区域影响。处理固定格式代码可选 Locale.ROOT。

例如编号 AB007521 长度为 8，保留末四位可从 8 − 4 = 4 处截取，得到 7521。短于四位时可以先把起点限制在 0 以上，使用 s.substring(Math.max(0, s.length() - 4))。

**易错点**　P2553 的“全部返回新对象”不准确。String 的内容不变，方法在无变化时可以返回原引用。replace(" ", "") 只去普通空格。所有需要保留的转换结果都应接住。

完整代码　TextTools.java

```java
import java.util.*;

public class TextTools {
    public static void main(String[] args) {
        String s = "　A-007　";
        String clean = s.strip().replace("-", "");
        System.out.println(clean.substring(1));
        System.out.println(clean.indexOf("A"));
        System.out.println(clean.matches("A[0-9]{3}"));
        System.out.println(clean.startsWith("A") && clean.endsWith("07"));
        System.out.println(clean.contains("00"));
        System.out.println(clean.toLowerCase(Locale.ROOT));
        System.out.println(clean.replaceAll("[0-9]", "*"));
    }
}
```

在源码目录运行 `java TextTools.java`。

实际输出

```text
007
0
true
true
true
a007
A***
```

**动手改一改**　文件名 .env 的最后一个点在 0，是否一定有扩展名？

**参考答案**　不一定。可先约定“点不在首尾”，再判断 pos > 0 且 pos < length − 1。规则取决于需求。

[对应课程第 128 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=128) · [String](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)

### 50　StringBuilder 与字符算法

**反转字符串后，怎样保留反转前的内容？**

StringBuilder 是可变字符序列。append 追加，insert 插入，delete 和 replace 操作左闭右开区间，setCharAt 修改一位。reverse 原地反转并返回自身。需要保留旧内容时先调用 toString 得到 String 快照。

length 是已有内容的长度，capacity 是当前容量。反复追加时可复用同一个容器。少量固定拼接用加号也清楚。StringBuffer 提供同步方法，多步操作是否需要整体同步还要另行判断。

判断回文时保留原串再比较反转结果。第 131 集的长整数加法可同样利用反转，先从个位逐位相加，把每位结果追加到容器，最后反转。这个算法是补充练习，原稿未给出完整题解。

**易错点**　P2700 的 append(null) 不能直接编译，因为存在多个可匹配的重载。append((String) null) 会追加文本 null。显式传入空 char[] 引用则可能抛空指针异常。

完整代码　Builder.java

```java
public class Builder {
    public static void main(String[] args) {
        StringBuilder b = new StringBuilder("abc");
        String old = b.toString();
        System.out.println(b == b.reverse());
        System.out.println(old + " / " + b);
        b.reverse().insert(1, "X").delete(1, 2);
        b.setCharAt(0, 'A');
        System.out.println(b.replace(1, 3, "BC"));
        System.out.println(b.length() <= b.capacity());
        System.out.println(b.append((String) null));
    }
}
```

在源码目录运行 `java Builder.java`。

实际输出

```text
true
abc / cba
ABC
true
ABCnull
```

**动手改一改**　要在 abc 中间插入 X，再恢复原串，怎样选边界？

**参考答案**　insert(1, "X") 得 aXbc，再 delete(1, 2) 恢复 abc。末尾插入时下标可等于长度。

[对应课程第 129–132 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=129) · [StringBuilder](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/StringBuilder.html)

### 51　反转、回文和随机打乱

**反转与打乱的区别是什么？**

反转后每个位置都由原长度和下标唯一决定。回文串和反转后的文本相同。随机打乱则要求保留字符数量和各字符出现次数，顺序不固定。

先用 substring 取出两侧标记之间的文本，再做比较。打乱部分只处理简单英文字母。若逐个 char 交换含表情的字符串，可能拆散一对代理码元。

完整代码　Palindrome.java

```java
import java.util.*;

public class Palindrome {
    public static void main(String[] args) {
        String raw = "[level]";
        String s = raw.substring(1, raw.length() - 1);
        System.out.println(s.equals(new StringBuilder(s).reverse().toString()));
        char[] a = s.toCharArray();
        Random random = new Random(7);
        for (int i = a.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
        System.out.println(new String(a));
    }
}
```

在源码目录运行 `java Palindrome.java`。

实际输出

```text
true
lelve
```

**动手改一改**　把 level 换成 java 会怎样？

**参考答案**　反转后为 avaj，与原文不同。第一行变为 false。打乱结果偶尔和原文一样也合法。

[对应课程第 130 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=130) · AI 补充题

### 52　长整数字符串逐位相加

**999 加 1，为何最后还要多写一位？**

从最右边的个位开始相加。当前和取余 10 得到本位，整除 10 得到进位。两串长度不同时，读完的一侧视为 0。循环条件还要检查最后一次进位。

输入约定为不含多余前导零的非负十进制整数字符串。先得到的个位在最前面，因此要反转。两个数最多扫描一遍，额外空间用于输出，各位的和最多为 19。

**999 + 1 从个位开始，没有的数位按零处理**

| 轮次|两位数字|原进位|和|追加的数字|新进位|容器内容 |
|---|---|---|---|---|---|---|
| 1|9 和 1|0|10|0|1|0 |
| 2|9 和 0|1|10|0|1|00 |
| 3|9 和 0|1|10|0|1|000 |
| 4|0 和 0|1|1|1|0|0001 |

完整代码　AddStrings.java

```java
public class AddStrings {
    public static void main(String[] args) {
        System.out.println(add("999", "1"));
        System.out.println(add("99999999999999999999", "25"));
    }

    static String add(String a, String b) {
        if (!a.matches("0|[1-9][0-9]*") || !b.matches("0|[1-9][0-9]*")) {
            throw new IllegalArgumentException("只接受规范十进制文本");
        }
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        StringBuilder digits = new StringBuilder();
        while (i >= 0 || j >= 0 || carry != 0) {
            int total = carry;
            if (i >= 0) total += a.charAt(i--) - '0';
            if (j >= 0) total += b.charAt(j--) - '0';
            digits.append(total % 10);
            carry = total / 10;
        }
        return digits.reverse().toString();
    }
}
```

在源码目录运行 `java AddStrings.java`。

实际输出

```text
1000
100000000000000000024
```

**动手改一改**　删掉循环条件中的 carry 检查会怎样？

**参考答案**　999 + 1 会丢掉最后的 1，只剩 000。测试 0 + 0 和 99 + 11 可检查普通与连续进位。

[对应课程第 131 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=131) · AI 补充题

### 53　扫描单词与转换字符

**行末有多个空格，最后一个单词有多长？**

先让下标从右向左跳过空白，再记下最后一个非空白字符的位置。继续向左，直到遇到空白或越过开头。两次下标之差就是长度。

这里用 Character.isWhitespace 判断分隔符，按 char 统计英文单词。全是空白时第一次循环让下标变为 −1，第二次循环会跳过，返回 0。

完整代码　LastWord.java

```java
import java.util.*;

public class LastWord {
    public static void main(String[] args) {
        System.out.println(length("Hello Java  "));
        System.out.println(length("  "));
        System.out.println("abc".toUpperCase(Locale.ROOT));
    }

    static int length(String s) {
        int i = s.length() - 1;
        while (i >= 0 && Character.isWhitespace(s.charAt(i))) i--;
        int end = i;
        while (i >= 0 && !Character.isWhitespace(s.charAt(i))) i--;
        return end - i;
    }
}
```

在源码目录运行 `java LastWord.java`。

实际输出

```text
4
0
ABC
```

**动手改一改**　把 Hello Java 换成单个词 Code 会得到什么？

**参考答案**　右端下标为 3，扫描完整个词后 i 等于 −1，所以长度为 4。

[对应课程第 132 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=132) · AI 补充题

### 54　ArrayList、泛型和删除重载

**在装着整数的列表中，remove(1) 究竟删除了什么？**

数组创建后长度固定。ArrayList 按需要扩容，size() 返回元素个数。add(e) 追加，add(i,e) 插入时允许 i 等于 size。get(i)、set(i,e) 和按索引删除都要求 0 ≤ i < size。set 返回旧值。

remove(int) 删除索引并返回原元素，remove(Object) 删除第一个相等元素并返回布尔值。查找可用 contains 或 indexOf。连续删除会移动后续元素，倒序遍历或 removeIf 能避免跳过相邻匹配项。

`ArrayList<Person>` 既能放 Student 也能放 Teacher，读取时按 Person 使用。原始类型会丢失泛型检查。subList 是视图，通过它修改会反映到原列表。需要独立列表时显式复制，元素引用仍可能共享。

**同一个列表的七次变化**

| 操作|表达式返回值|列表状态 |
|---|---|---|
| 初始化|新列表|[1,2,1] |
| remove(1)|2|[1,1] |
| remove(Integer.valueOf(1))|true|[1] |
| add(3)|true|[1,3] |
| add(1,2)|void|[1,2,3] |
| set(0,9)|1|[9,2,3] |
| subList(1,3).clear()|void|[9] |

**易错点**　P2861 的 1.5 倍扩容不能作为通用保证。P2880 的链表中间插入还要算查找位置的成本。P2895 中普通类不会自动生成有业务含义的 toString，record 有专门的生成规则。

完整代码　ListOps.java

```java
import java.util.*;

public class ListOps {
    public static void main(String[] args) {
        var xs = new ArrayList<>(List.of(1, 2, 1));
        System.out.println(xs.remove(1));
        System.out.println(xs.remove(Integer.valueOf(1)));
        System.out.println(xs);
        xs.add(3);
        xs.add(1, 2);
        System.out.println(xs.set(0, 9));
        System.out.println(xs.get(0) + " " + xs.size());
        xs.subList(1, 3).clear();
        System.out.println(xs);
    }
}
```

在源码目录运行 `java ListOps.java`。

实际输出

```text
2
true
[1]
1
9 3
[9]
```

**动手改一改**　原列表 [1,2,1] 先按下标删 1，再按值删 1，结果是什么？

**参考答案**　第一次删 2，第二次只删第一个 1，此时剩 [1]。接着插入 2、3 并替换首项，清除子视图后只剩 [9]。

[对应课程第 133–134 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=133) · [ArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html) · [LinkedList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/LinkedList.html)

### 55　对象集合、按编号查找和批量删除

**如何在列表中找到编号 A02，并删除连续两条无效记录？**

集合中放的是对象引用。查找编号时比较字符串内容，命中后可直接返回对象。无匹配项时本例返回 null，调用处要先检查。

同一对象的多个引用共享字段。删除时正向逐个 remove 容易跳过左移到当前位置的元素。可以用 removeIf，或从最后一项倒序处理。

完整代码　StudentList.java

```java
import java.util.*;

public class StudentList {
    public static void main(String[] args) {
        List<Student> group = new ArrayList<>();
        group.add(new Student("A01", 0));
        group.add(new Student("A02", 0));
        group.add(new Student("A03", 80));
        Student found = find(group, "A02");
        if (found != null) System.out.println(found.id);
        group.removeIf(s -> s.score == 0);
        System.out.println(group.size() + " " + group.get(0).id);
    }

    static class Student {
        String id;
        int score;
        Student(String id, int score) { this.id = id; this.score = score; }
    }
    static Student find(List<Student> group, String id) {
        for (Student s : group) if (s.id.equals(id)) return s;
        return null;
    }
}
```

在源码目录运行 `java StudentList.java`。

实际输出

```text
A02
1 A03
```

**动手改一改**　删除后 found 还能读取原学生吗？

**参考答案**　可以。列表不再保存它，局部变量仍引用它。此处零分删除只是题目假设。

[对应课程第 134 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=134) · AI 补充题

<a id="g10"></a>

## 10　文字格斗综合项目

### 56　综合项目：从主菜单到结算

**输入一次行动后，哪些对象变了，程序又回到哪里？**

原稿 P2929 只标了项目位置。以下按本地七个源文件追踪。App 创建一个 Scanner，交给 Login。注册校验用户名、查重、确认两次密码，再加入 `ArrayList<User>`。账号只在本次进程中存在。验证码错误时留在内层循环，验证通过后才检查密码。

登录成功后 FightingGame 创建一次 HeroCharacter。20 点按 10、5、5 分配，生命为 100 + 10×10 = 200，攻击为 10 + 5×2 = 20，防御为 5。每场按已有胜场和枚举类型创建新对手，每回合先让玩家行动。

首场战士有 80 生命、10 防御。选择强力一击先消耗 10 生命，再算 20×180/100 − 10 = 26。若对手仍存活才执行敌方行动。胜利先恢复生命，再每三胜增加上限、攻击和防御。主动结束和失败都会输出总胜场。 下方单文件复现玩家的一次行动，完整项目保留七个源文件。

读完整项目时依次打开 App.main、Login.start、FightingGame.start、fight、playerTurn 和 HeroCharacter.strongHit，再进入父类 Character.strike。看清 wins 在场次循环外声明，round 则在每次调用 fight 时重置为 1。

**对照完整项目的第一回合**

| 步骤|计算|玩家生命|对手生命 |
|---|---|---|---|
| 创建对象|生命 100 + 10×10|200|80 |
| 扣除技能消耗|200 − 10|190|80 |
| 计算伤害|20×180/100 − 10 = 26|190|80 |
| 应用伤害|80 − 26|190|54 |
| 检查是否存活|54 大于 0，对手可继续行动|190|54 |

**易错点**　技能条件是 hp > 10，正好 10 不可用。生命吸取会先扣再恢复，显示恢复量不等于净增量。第 145 集扩展未实现。账号与密码只作本地练习，不要输入真实资料。

完整代码　RoundTrip.java

```java
public class RoundTrip {
    public static void main(String[] args) {
        Hero hero = new Hero(10, 5, 5);
        int enemyHp = 80;
        int damage = hero.strongHit(10);
        enemyHp = Math.max(0, enemyHp - damage);
        System.out.println(damage);
        System.out.println(hero.hp + " / " + enemyHp);
    }

    static class Hero {
        int hp, attack;
        Hero(int life, int power, int defense) {
            if (life < 0 || power < 0 || defense < 0 || (long) life + power + defense != 20) {
                throw new IllegalArgumentException("需要分配 20 点");
            }
            hp = 100 + 10 * life;
            attack = 10 + 2 * power;
        }
        int strongHit(int defense) {
            if (hp <= 10) return 0;
            hp -= 10;
            return Math.max(1, attack * 180 / 100 - defense);
        }
    }
}
```

在源码目录运行 `java RoundTrip.java`。

实际输出

```text
26
190 / 54
```

**动手改一改**　为什么打满三场，生命上限变了却没有回满？

**参考答案**　levelUp 调用 grow 只改变上限和攻防。若升级前恰好 200/200，升级后为 200/230。下一场的对手也按 3 胜增强。

[对应课程第 135–145 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=135) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [ArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html)

#### 完整项目 · 七个 Java 文件

从压缩包的 game 目录运行 run.cmd，或按包名编译 src 下的七个文件后运行 com.itheima.App。选择 2 可注册练习账号，选择 3 退出。输入 1 后可按屏幕提示使用试玩账号，验证码每次随机生成。加点连续回车三次得到 10、5、5。

App.java

```java
package com.itheima;

import com.itheima.ui.Login;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            new Login(input).start();
        } catch (NoSuchElementException endOfInput) {
            // 终端关闭输入（例如 Ctrl+Z）时正常退出。
            System.out.println("输入已结束。");
        }
    }
}
```

Character.java

```java
package com.itheima.bean;

// 玩家和对手共享的属性及伤害计算。
public abstract class Character {
    private final String name;
    private int hp;
    private int maxHp;
    private int attack;
    private int defense;

    protected Character(String name, int maxHp, int attack, int defense) {
        this.name = name;
        this.hp = maxHp;
        this.maxHp = maxHp;
        this.attack = attack;
        this.defense = defense;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int damage) {
        hp = Math.max(0, hp - damage);
    }

    protected int heal(int amount) {
        int before = hp;
        hp = Math.min(maxHp, hp + amount);
        return hp - before;
    }

    protected void grow(int extraHp, int extraAttack, int extraDefense) {
        maxHp += extraHp;
        attack += extraAttack;
        defense += extraDefense;
    }

    // 先乘技能倍率，再减防御。保留至少 1 点伤害，避免高防御导致僵局。
    protected int strike(Character target, int percent) {
        int damage = Math.max(1, attack * percent / 100 - target.defense);
        damage = target.reduceDamage(damage);
        target.takeDamage(damage);
        return damage;
    }

    protected int reduceDamage(int damage) {
        return damage;
    }

    public int normalAttack(Character target) {
        return strike(target, 100);
    }

    public String healthBar() {
        int filled = hp * 20 / maxHp;
        return "[" + "█".repeat(filled) + " ".repeat(20 - filled) + "] "
                + hp + "/" + maxHp + " HP";
    }

    @Override
    public String toString() {
        return name + "  生命 " + hp + "/" + maxHp + "  攻击 " + attack + "  防御 " + defense;
    }
}
```

EnemyCharacter.java

```java
package com.itheima.bean;

import java.util.Random;

public class EnemyCharacter extends Character {
    public enum Type {
        WARRIOR("初级战士", 80, 15, 10, "猛击"),
        ASSASSIN("敏捷刺客", 60, 20, 5, "快速攻击"),
        TANK("重装坦克", 120, 10, 20, "防御姿态"),
        MAGE("神秘法师", 70, 25, 8, "火球术");

        final String name;
        final int hp, attack, defense;
        final String skill;

        Type(String name, int hp, int attack, int defense, String skill) {
            this.name = name;
            this.hp = hp;
            this.attack = attack;
            this.defense = defense;
            this.skill = skill;
        }
    }

    private final Type type;
    private boolean defending;

    public EnemyCharacter(Type type, int wins) {
        super(type.name, type.hp + wins * 10, type.attack + wins * 3, type.defense + wins * 2);
        this.type = type;
    }

    public static EnemyCharacter randomOpponent(Random random, int wins) {
        Type[] types = Type.values();
        return new EnemyCharacter(types[random.nextInt(types.length)], wins);
    }

    public String getSkill() {
        return type.skill;
    }

    @Override
    protected int reduceDamage(int damage) {
        return defending ? Math.max(1, damage / 2) : damage;
    }

    public int act(HeroCharacter hero, boolean useSkill) {
        // 上一回合的防御姿态只覆盖玩家的一次行动。
        defending = false;
        if (!useSkill) return normalAttack(hero);
        return switch (type) {
            case WARRIOR -> strike(hero, 150);
            case MAGE -> strike(hero, 180);
            case ASSASSIN -> {
                int first = strike(hero, 50);
                yield first + (hero.isAlive() ? strike(hero, 50) : 0);
            }
            case TANK -> {
                defending = true;
                yield 0;
            }
        };
    }
}
```

HeroCharacter.java

```java
package com.itheima.bean;

public class HeroCharacter extends Character {
    public static final int POINTS = 20;
    public static final int SKILL_COST = 10;

    public HeroCharacter(String name, int life, int attack, int defense) {
        super(name, 100 + life * 10, 10 + attack * 2, defense);
        if (life < 0 || attack < 0 || defense < 0 || life + attack + defense != POINTS) {
            throw new IllegalArgumentException("请恰好分配 20 点属性。");
        }
    }

    public boolean canUseSkill() {
        return getHp() > SKILL_COST;
    }

    public int strongHit(EnemyCharacter enemy) {
        if (!canUseSkill()) return 0;
        takeDamage(SKILL_COST);
        return strike(enemy, 180);
    }

    public int absorbLife(int recovery) {
        if (!canUseSkill()) return 0;
        takeDamage(SKILL_COST);
        return heal(recovery);
    }

    public int restAfterWin(int recovery) {
        return heal(recovery);
    }

    public void levelUp() {
        grow(30, 5, 3);
    }
}
```

User.java

```java
package com.itheima.bean;

public class User {
    private final String id;
    private final String username;
    private final String password;
    private int attemptsLeft = 3;

    public User(String id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getAttemptsLeft() {
        return attemptsLeft;
    }

    public boolean isLocked() {
        return attemptsLeft == 0;
    }

    public boolean checkPassword(String input) {
        if (isLocked()) {
            return false;
        }
        if (password.equals(input)) {
            attemptsLeft = 3;
            return true;
        }
        attemptsLeft--;
        return false;
    }
}
```

FightingGame.java

```java
package com.itheima.ui;

import com.itheima.bean.EnemyCharacter;
import com.itheima.bean.HeroCharacter;

import java.util.Random;
import java.util.Scanner;

public class FightingGame {
    private final Scanner input;
    private final Random random = new Random();

    public FightingGame(Scanner input) {
        this.input = input;
    }

    public void start(String username) {
        HeroCharacter hero = createHero(username);
        int wins = 0;
        do {
            EnemyCharacter enemy = EnemyCharacter.randomOpponent(random, wins);
            System.out.printf("%n========== 第 %d 场 ==========%n", wins + 1);
            System.out.println("我方  " + hero);
            System.out.println("对手  " + enemy + "  技能 " + enemy.getSkill());
            fight(hero, enemy);
            if (!hero.isAlive()) {
                System.out.println("你被" + enemy.getName() + "击败了。");
                break;
            }

            wins++;
            int recovered = hero.restAfterWin(20 + random.nextInt(21));
            System.out.printf("战胜了%s！恢复 %d 点生命，当前胜场 %d。%n", enemy.getName(), recovered, wins);
            if (wins % 3 == 0) {
                hero.levelUp();
                System.out.println("角色升级！生命上限 +30，攻击 +5，防御 +3。");
            }
            System.out.println(hero);
        } while (continueGame());

        System.out.printf("%n游戏结束，%s 的总胜场为 %d。%n", username, wins);
    }

    private HeroCharacter createHero(String name) {
        System.out.println("\n创建角色 · " + name + "    共 20 点属性");
        System.out.println("初始生命 100，攻击 10，防御 0。");
        System.out.println("每点增加 10 生命、2 攻击或 1 防御。直接按回车可采用推荐加点。");
        int life = readPoints("生命", 0, HeroCharacter.POINTS, 10);
        int remaining = HeroCharacter.POINTS - life;
        int attack = readPoints("攻击", 0, remaining, remaining / 2);
        remaining -= attack;
        int defense = readPoints("防御", remaining, remaining, remaining);
        return new HeroCharacter(name, life, attack, defense);
    }

    private int readPoints(String attribute, int min, int max, int defaultValue) {
        while (true) {
            System.out.printf("%s（剩余 %d，回车分配 %d）> ", attribute, max, defaultValue);
            String answer = input.nextLine().trim();
            if (answer.isEmpty()) return defaultValue;
            try {
                int points = Integer.parseInt(answer);
                if (points >= min && points <= max) return points;
            } catch (NumberFormatException ignored) {
                // 超大整数和非数字输入统一提示后重试。
            }
            if (min == max) {
                System.out.println("请将剩余 " + max + " 点全部分给防御。");
            } else {
                System.out.println("请输入 0 到 " + max + " 的整数。");
            }
        }
    }

    private void fight(HeroCharacter hero, EnemyCharacter enemy) {
        int round = 1;
        while (hero.isAlive() && enemy.isAlive()) {
            System.out.printf("%n── 第 %d 回合 ──%n", round++);
            System.out.println("我方 " + hero.healthBar() + "  " + hero.getName());
            System.out.println("对手 " + enemy.healthBar() + "  " + enemy.getName());
            playerTurn(hero, enemy);
            if (!enemy.isAlive()) break;

            boolean useSkill = random.nextBoolean();
            int damage = enemy.act(hero, useSkill);
            String action = useSkill ? enemy.getSkill() : "普通攻击";
            if (damage == 0) {
                System.out.println(enemy.getName() + "进入防御姿态，下回合受到的伤害减半。");
            } else {
                System.out.printf("%s使用%s，造成 %d 点伤害。%n", enemy.getName(), action, damage);
            }
        }
    }

    private void playerTurn(HeroCharacter hero, EnemyCharacter enemy) {
        System.out.println("[1] 普通攻击    [2] 强力一击    [3] 生命吸取");
        System.out.println("技能消耗 10 HP。强力一击按 180% 攻击计算，生命吸取恢复 0~20 HP。");
        while (true) {
            System.out.print("选择行动 > ");
            String action = input.nextLine().trim();
            if ((action.equals("2") || action.equals("3")) && !hero.canUseSkill()) {
                System.out.println("生命不足，请选择普通攻击。");
                continue;
            }
            switch (action) {
                case "1" -> System.out.printf("普通攻击造成 %d 点伤害。%n", hero.normalAttack(enemy));
                case "2" -> System.out.printf("消耗 10 HP，强力一击造成 %d 点伤害。%n", hero.strongHit(enemy));
                case "3" -> System.out.printf("消耗 10 HP，生命吸取恢复 %d 点生命。%n",
                        hero.absorbLife(random.nextInt(21)));
                default -> {
                    System.out.println("请输入 1、2 或 3。");
                    continue;
                }
            }
            return;
        }
    }

    private boolean continueGame() {
        while (true) {
            System.out.print("继续下一场战斗？(y/n) > ");
            String answer = input.nextLine().trim();
            if (answer.equalsIgnoreCase("y")) return true;
            if (answer.equalsIgnoreCase("n")) return false;
            System.out.println("请输入 y 或 n。");
        }
    }
}
```

Login.java

```java
package com.itheima.ui;

import com.itheima.bean.User;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Login {
    private final ArrayList<User> users = new ArrayList<>();
    private final Random random = new Random();
    private final Scanner input;

    public Login(Scanner input) {
        this.input = input;
        users.add(new User("heima10000", "demo", "demo123"));
    }

    public void start() {
        System.out.println("┌──────────────────────────────┐");
        System.out.println("│         文字格斗游戏         │");
        System.out.println("└──────────────────────────────┘");
        System.out.println("试玩账号 demo    密码 demo123");
        System.out.println("账号只在本次运行中有效，请勿使用真实密码。");
        while (true) {
            System.out.println("\n[1] 登录    [2] 注册    [3] 退出");
            System.out.print("请选择 > ");
            switch (input.nextLine().trim()) {
                case "1" -> {
                    User user = login();
                    if (user != null) {
                        new FightingGame(input).start(user.getUsername());
                    }
                }
                case "2" -> register();
                case "3" -> {
                    System.out.println("再见！");
                    return;
                }
                default -> System.out.println("请输入 1、2 或 3。");
            }
        }
    }

    private User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    private String newId() {
        while (true) {
            String id = "heima" + (10000 + random.nextInt(90000));
            if (users.stream().noneMatch(user -> user.getId().equals(id))) {
                return id;
            }
        }
    }

    private void register() {
        String name;
        while (true) {
            System.out.print("用户名（3~16 位英文字母或数字，回车返回）> ");
            name = input.nextLine().trim();
            if (name.isEmpty()) return;
            if (!name.matches("[a-zA-Z0-9]{3,16}") || name.matches("[0-9]+")) {
                System.out.println("用户名应为 3~16 位字母或数字，不能是纯数字。");
            } else if (findUser(name) != null) {
                System.out.println("用户名已存在，请换一个。");
            } else {
                break;
            }
        }
        while (true) {
            System.out.print("设置密码（3~8 位，字母和数字组合，回车返回）> ");
            String password = input.nextLine();
            if (password.isEmpty()) return;
            if (!password.matches("[a-zA-Z0-9]{3,8}") || password.matches("[0-9]+")
                    || password.matches("[a-zA-Z]+")) {
                System.out.println("密码必须同时含有字母和数字，长度 3~8 位。");
                continue;
            }
            System.out.print("再次输入密码 > ");
            if (!password.equals(input.nextLine())) {
                System.out.println("两次密码不一致，请重新设置。");
                continue;
            }
            User user = new User(newId(), name, password);
            users.add(user);
            System.out.printf("注册成功！%s 的编号为 %s，请登录。%n", name, user.getId());
            return;
        }
    }

    private String newCode() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            code.append(letters.charAt(random.nextInt(letters.length())));
        }
        code.insert(random.nextInt(5), random.nextInt(10));
        return code.toString();
    }

    private User login() {
        System.out.print("用户名（回车返回）> ");
        String name = input.nextLine().trim();
        if (name.isEmpty()) return null;
        User user = findUser(name);
        if (user == null) {
            System.out.println("该用户名尚未注册。");
            return null;
        }

        while (!user.isLocked()) {
            System.out.print("密码（回车返回）> ");
            String password = input.nextLine();
            if (password.isEmpty()) return null;
            // 验证码输错只刷新验证码，不扣密码尝试次数。
            while (true) {
                String code = newCode();
                System.out.printf("验证码 [%s]（忽略大小写，回车返回）> ", code);
                String answer = input.nextLine().trim();
                if (answer.isEmpty()) return null;
                if (code.equalsIgnoreCase(answer)) break;
                System.out.println("验证码错误，请重新输入。");
            }
            if (user.checkPassword(password)) {
                System.out.println("登录成功，欢迎你，" + name + "！");
                return user;
            }
            System.out.printf("密码错误，剩余 %d 次机会。%n", user.getAttemptsLeft());
        }
        System.out.println("连续输错 3 次密码，该账号已锁定。重启游戏后重置。");
        return null;
    }
}
```

<a id="g11"></a>

## 11　常用类与精确计算

### 57　Math、质数与自幂数

**判断 49 是不是质数，为什么必须试到 7？**

大于 1 的合数可写成两个大于 1 的整数的积。若两个因子都大于平方根，乘积会大于原数，所以只需查到平方根并包含端点。对正整数用 i <= n / i 可以避免 i * i 溢出。

自幂数把每个十进制数位的 k 次幂相加，k 是位数。153 有三位，1 + 125 + 27 = 153。用 % 10 取末位，用 / 10 去掉末位。Math.pow 返回 double，整数练习可用 long 连乘保存精确结果。

Math.max 与 min 可以分别限制下界和上界。ceil 向正无穷取整，floor 向负无穷取整，round 取最近整数且正好一半时取较大的整数。sqrt、cbrt 分别计算平方根和立方根，random 返回 [0,1) 内的值。

**易错点**　P2946 的“四舍五入”要补负数反例。Math.round(-1.5) 为 −1。Math.abs(Integer.MIN_VALUE) 仍然是负数，要先转成 long 再求绝对值。

完整代码　Numbers.java

```java
public class Numbers {
    public static void main(String[] args) {
        System.out.println(prime(49) + " " + prime(97));
        System.out.println(powerSum(153) + " " + powerSum(1634));
        System.out.println(Math.round(-1.5));
        System.out.println(Math.ceil(-1.5) + " " + Math.floor(-1.5));
        System.out.println(Math.sqrt(16) + " " + Math.cbrt(27));
        System.out.println(Math.abs(-10) + " " + Math.pow(2, 3));
    }

    static boolean prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) if (n % i == 0) return false;
        return true;
    }
    static boolean powerSum(int n) {
        if (n < 0) return false;
        int k = Integer.toString(n).length(), rest = n;
        long sum = 0;
        do {
            int d = rest % 10;
            long power = 1;
            for (int j = 0; j < k; j++) power *= d;
            sum += power;
            rest /= 10;
        } while (rest > 0);
        return sum == n;
    }
}
```

在源码目录运行 `java Numbers.java`。

实际输出

```text
false true
true true
-1
-1.0 -2.0
4.0 3.0
10 8.0
```

**动手改一改**　1、2、49、97 哪些是质数？

**参考答案**　2 和 97。1 不满足定义，2 无需进入循环，49 会在 i 等于 7 时被排除。

[对应课程第 146 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=146) · [Math](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html)

### 58　数组复制、计时与对象相等

**打印对象时为什么能看到角色属性？复制数组后为什么还会互相影响？**

System.arraycopy(src, from, dst, to, count) 的最后一项是数量。对基本类型复制值，对引用数组复制引用值。修改副本里的共享对象会影响原数组看到的内容，替换副本槽位则不会。

currentTimeMillis 适合记录时间戳。测量同一进程里的耗时更适合用 nanoTime 的差值。打印一万行的时间包括控制台输出。System.exit 会结束虚拟机，退出一个菜单通常用 return 即可。

Object 是类层次的根。默认 equals 按身份，toString 默认形如类名、@ 与哈希值的十六进制表示。项目 Character 重写了 toString，没重写 equals。按业务值重写 equals 时必须保证相等对象的 hashCode 一致。

**易错点**　P3040 的后缀不能当作真实内存地址。两个对象哈希值相同也不保证 equals 为真。对象数组的复制没有自动创建新对象。

完整代码　CopyObject.java

```java
public class CopyObject {
    public static void main(String[] args) {
        long start = System.nanoTime();
        StringBuilder[] a = {new StringBuilder("A")};
        StringBuilder[] b = new StringBuilder[1];
        System.arraycopy(a, 0, b, 0, 1);
        b[0].append("B");
        b[0] = new StringBuilder("C");
        System.out.println(a[0]);
        Item x = new Item(7), y = new Item(7);
        System.out.println(x);
        System.out.println(x == y);
        System.out.println(x.equals(y) && x.hashCode() == y.hashCode());
        System.out.println(System.nanoTime() - start >= 0);
    }

    static final class Item {
        final int id;
        Item(int id) { this.id = id; }
        @Override public String toString() { return "编号 " + id; }
        @Override public boolean equals(Object o) {
            return o instanceof Item that && id == that.id;
        }
        @Override public int hashCode() { return Integer.hashCode(id); }
    }
}
```

在源码目录运行 `java CopyObject.java`。

实际输出

```text
AB
编号 7
false
true
true
```

**动手改一改**　再执行 b[0] = new StringBuilder("C")，a[0] 呢？

**参考答案**　仍是 AB。前一次 append 改了共享对象，这一次只改 b 中保存的引用。

[对应课程第 147 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=147) · [System](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/System.html) · [Object](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html)

### 59　包装类、拆箱与字符串解析

**输入框给出的是字符串，怎样得到一个可以计算的整数？**

八组对应关系为 byte 与 Byte、short 与 Short、int 与 Integer、long 与 Long、float 与 Float、double 与 Double、char 与 Character、boolean 与 Boolean。集合的类型参数需要引用类型，所以用 `ArrayList<Integer>`。

把 int 赋给 Integer 会装箱，反过来会拆箱。Integer.parseInt("123") 返回 int，Integer.valueOf("123") 返回 Integer。Double.parseDouble 和 Long.parseLong 可解析其他数值。项目先 trim，空串走默认值，再转换并检查剩余点数。

对两个 Integer 用 == 比较的是身份。在规定范围内对某些常量装箱有身份保证，超出范围不能依赖结果。比较可空包装对象可用 Objects.equals。和 int 混合比较时留意自动拆箱。

**易错点**　P3135 应写 a.equals(b) 或 Objects.equals(a,b)。强行拆箱 null 会抛 NullPointerException。超出 int 范围的十进制文本会抛 NumberFormatException，不能靠范围判断替代解析失败处理。

完整代码　Boxing.java

```java
import java.util.*;

public class Boxing {
    public static void main(String[] args) {
        Integer a = 128, b = 128;
        System.out.println(Objects.equals(a, b));
        System.out.println(Integer.parseInt("123") + 1);
        List<Integer> list = new ArrayList<>();
        list.add(20);
        int n = list.get(0);
        System.out.println(n);
        try {
            System.out.println(Integer.parseInt("2147483648"));
        } catch (NumberFormatException ex) {
            System.out.println("超出 int 范围");
        }
    }
}
```

在源码目录运行 `java Boxing.java`。

实际输出

```text
true
124
20
超出 int 范围
```

**动手改一改**　字符串 "020" 解析后是多少？能用它保存编号吗？

**参考答案**　parseInt 默认十进制，结果为 20。若前导零有含义，应把编号保留为字符串。

[对应课程第 148 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=148) · [JLS 第 5 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html)

### 60　大整数与十进制精确计算

**为什么 0.1 加 0.2 打印出一长串数字？大整数超过 long 怎么办？**

BigInteger 可表达超出 long 范围的整数。用十进制字符串构造，add、subtract、multiply、divide 分别做加减乘除。divideAndRemainder 一次给出商与余数。pow、max、min 可求整数次幂或比较。它不可变，要接收返回值。

二进制浮点通常不能精确表示 0.1。BigDecimal 适合保留输入的十进制含义，优先直接读字符串。new BigDecimal(0.1) 会把已有 double 的实际值带进来。valueOf(0.1) 使用该 double 的标准字符串表示，无法挽回之前计算已丢失的精度。

除法可能有无限循环小数。10 除以 3 时明确给出小数位数和舍入规则。HALF_UP 在恰好居中时向远离零的方向舍入。比较纯数值用 compareTo，equals 还会检查 scale，也就是小数位尺度。

**易错点**　原稿的 0.3 和 3.33 均正确。无舍入参数的精确除法遇到无法有限表示的结果会抛 ArithmeticException。游戏实际使用 int，这一节是独立数值练习。

完整代码　DecimalMath.java

```java
import java.util.*;
import java.math.*;

public class DecimalMath {
    public static void main(String[] args) {
        BigInteger big = BigInteger.valueOf(Long.MAX_VALUE).add(BigInteger.ONE);
        System.out.println(big);
        System.out.println(Arrays.toString(big.divideAndRemainder(BigInteger.TEN)));
        System.out.println(0.1 + 0.2);
        BigDecimal a = new BigDecimal("0.1");
        BigDecimal b = new BigDecimal("0.2");
        System.out.println(a.add(b));
        System.out.println(BigDecimal.TEN.divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_UP));
        BigDecimal x = new BigDecimal("2.0"), y = new BigDecimal("2.00");
        System.out.println(x.compareTo(y) + " " + x.equals(y));
    }
}
```

在源码目录运行 `java DecimalMath.java`。

实际输出

```text
9223372036854775808
[922337203685477580, 8]
0.30000000000000004
0.3
3.33
0 false
```

**动手改一改**　2.0 和 2.00 怎样比较？

**参考答案**　compareTo 返回 0，equals 返回 false。若业务只要求数值相等，应比较 compareTo 的结果。

[对应课程第 149 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=149) · [BigInteger](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigInteger.html) · [BigDecimal](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html)
