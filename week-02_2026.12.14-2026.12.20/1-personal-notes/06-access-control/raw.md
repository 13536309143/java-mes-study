---
id: W02-C11-RAW
title: "哪些成员能继承，哪些能访问"
status: 已有记录
---

# 哪些成员能继承，哪些能访问 · 原文

[12.14.docx](../12.14.docx)　P0870～P1130 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch06)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P0870 | 子类真正能继承父类的是什么?
P0871 | 成员方法:虚方法是通过虚方法表的形式被子类继承的final修饰的最终方法不能被继承，可以被调用static修饰的静态方法不能被继承，可以被调用private修饰的私有方法不能被继承，不能被调用方法重写:子类替换虚方法表里面方法的地址值
P0873 | 继承中的其他方法
P0874 | final修饰的最终方法不能被继承，可以被调用编译期:一级一级往上找，遍历整个继承链，确定要调用的方法在A类里面，记录该方法的地址
P0875 | 运行期:直接运行编译时确定的方法，虽然降低了编译的速度，但是运行的速度会得到保证
P0876 | static修饰的最终方法不能被继承，可以被调用
P0877 | 编译期:一级一级往上找，遍历整个继承链，确定要调用的方法在A里面
P0878 | 将对象调用方法直接修改为类名调用方法
P0879 | 运行期:直接运行
P0881 | 虚方法表（vtable）与继承规则
P0882 | 虚方法表的继承规则（4 条）
P0883 | 规则 1：复制继承
P0884 | 子类创建自己的虚方法表时，先把父类的表原样拷贝过来。所以 A 有的 show/load/move/copy，B、C 天生就有——这就是"继承"在 JVM 层的真实样子。
P0885 | 规则 2：重写 = 改地址，不改顺序
P0886 | 如果 B 重写了 move()，那么 B 表里 move 这一栏的地址就从 0x0033 变成B 自己的新地址（比如 0x0100），但它仍然待在第 3 个槽位。
P0887 | → 顺序永不变，变的只是指向。这正是多态能成立的基础。
P0888 | 规则 3：新增方法往后追加
P0889 | C 若自己写了 test()，就在表的末尾（黄绿条上方）新增一行。A、B 的表里没有这一行，所以 A a = new C(); a.test(); 会编译报错。
P0890 | 规则 4：调用时按"实际对象"查表
P0891 | A a = new C();
P0892 | a.show();   // 查的是 C 的表 → 地址 0x0011
P0893 | 编译期只看引用类型 A 有没有 show()，运行期走实际对象 C 的表找地址。这就是动态绑定。
P0896 | 子类真正能继承父类的是什么?
P0897 | 构造方法:不能被子类继承，可以利用super关键字调用
P0898 | 成员变量:可以被子类继承，private私有的也可以，但是无法直接调用
P0899 | 成员方法:虚方法可以被继承
P0900 | final修饰的最终方法不能被继承，可以被调用，编译期确定位置，运行时直接调用
P0901 | static修饰的静态方法不能被继承，可以被调用，编译期修改为类名调用，运行时直接调用
P0902 | private修饰的私有方法不能被继承，不能被调用
P0903 | 方法重写:子类替换虚方法表里面方法的地址值
P0905 | 四大权限修饰符的标准对照表
表1 | 修饰符 | 同一个类 | 本包中其他类 | 不同包下的子类 | 不同包下的无关类
表1 | private | ✓ |  |  |
表1 | 空着不写(default) | ✓ | ✓ |  |
表1 | protected | ✓ | ✓ | ✓ |
表1 | public | ✓ | ✓ | ✓ | ✓
P0907 | package com.a;
P0909 | public class Animal {
P0910 |     private int a = 10;    // 私有
P0911 |     int b = 20;            // 默认权限，修饰符留空
P0912 |     protected int c = 30;  // 受保护
P0913 |     public int d = 40;     // 公开
P0915 |     public void showInAnimal() {
P0916 |         System.out.println("1. 本类 Animal");
P0917 |         System.out.println("a = " + a);
P0918 |         System.out.println("b = " + b);
P0919 |         System.out.println("c = " + c);
P0920 |         System.out.println("d = " + d);
P0921 |     }
P0922 | }
P0926 | package com.a;
P0928 | public class Dog extends Animal {
P0929 |     public void show() {
P0930 |         System.out.println("\n3. 同包子类 com.a.Dog");
P0932 |         // System.out.println("a = " + a); // 子类也不能直接访问父类的 private 字段
P0933 |         System.out.println("b = " + b);    // 和 Animal 在同一个包，可以访问 b
P0934 |         System.out.println("c = " + c);
P0935 |         System.out.println("d = " + d);
P0936 |     }
P0937 | }
P0939 | package com.a;
P0941 | public class SamePackageTest {
P0942 |     public static void show() {
P0943 |         System.out.println("\n2. 同包普通类 SamePackageTest");
P0944 |         Animal animal = new Animal();
P0946 |         // System.out.println("a = " + animal.a); // private 只能在 Animal 内访问
P0947 |         System.out.println("b = " + animal.b);
P0948 |         System.out.println("c = " + animal.c); // 同包时，无需继承也能访问 protected
P0949 |         System.out.println("d = " + animal.d);
P0950 |     }
P0951 | }
P0954 | package com.b;
P0956 | import com.a.Animal;
P0957 | import com.a.SamePackageTest;
P0959 | public class AccessDemo {
P0960 |     // 在 IDEA 中运行这个 main 方法。想看编译错误时，试着取消一行打印语句的注释。
P0961 |     public static void main(String[] args) {
P0962 |         System.out.println("Animal 的字段权限 | a 私有 | b 默认 | c 受保护 | d 公开");
P0963 |         Animal animal = new Animal();
P0964 |         animal.showInAnimal();
P0965 |         SamePackageTest.show();
P0967 |         // 两个包各有一个 Dog，用完整类名区分，方便对照。
P0968 |         com.a.Dog samePackageDog = new com.a.Dog();
P0969 |         samePackageDog.show();
P0970 |         com.b.Dog otherPackageDog = new com.b.Dog();
P0971 |         otherPackageDog.show();
P0973 |         System.out.println("\n5. 跨包普通类 AccessDemo");
P0974 |         // System.out.println("a = " + animal.a); // private 不可访问
P0975 |         // System.out.println("b = " + animal.b); // 不在同一个包
P0976 |         // System.out.println("c = " + animal.c); // 不同包，AccessDemo 也不是 Animal 的子类
P0977 |         System.out.println("d = " + animal.d);
P0979 |         otherPackageDog.compareReferences();
P0980 |     }
P0981 | }
P0983 | package com.b;
P0985 | import com.a.Animal;
P0987 | public class Dog extends Animal {
P0988 |     public void show() {
P0989 |         System.out.println("\n4. 跨包子类 com.b.Dog");
P0991 |         // System.out.println("a = " + a); // private 不可访问
P0992 |         // System.out.println("b = " + b); // 离开 com.a 后，默认权限失效
P0993 |         System.out.println("c = " + c);    // 子类可以访问继承来的 protected 字段
P0994 |         System.out.println("d = " + d);
P0995 |     }
P0997 |     public void compareReferences() {
P0998 |         System.out.println("\n6. 跨包访问 protected 时，看看引用的声明类型");
P0999 |         Dog dog = new Dog();
P1000 |         Animal animal = dog; // 两个引用指向同一个对象
P1002 |         System.out.println("dog.c = " + dog.c);
P1003 |         // System.out.println("animal.c = " + animal.c); // 声明类型是 Animal，编译不通过
P1004 |         System.out.println("animal.d = " + animal.d);    // public 不受这个限制
P1005 |     }
P1006 | }
P1009 | C:\Users\12908\.jdks\openjdk-27.0.1.1\bin\java.exe "-javaagent:D:\IntelliJ IDEA 2026.3.1\plugins\java\lib\idea_rt.jar=61836" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath C:\Users\12908\IdeaProjects\test\out\production\test com.b.AccessDemo
P1010 | Animal 的字段权限 | a 私有 | b 默认 | c 受保护 | d 公开
P1011 | 1. 本类 Animal
P1012 | a = 10
P1013 | b = 20
P1014 | c = 30
P1015 | d = 40
P1017 | 2. 同包普通类 SamePackageTest
P1018 | b = 20
P1019 | c = 30
P1020 | d = 40
P1022 | 3. 同包子类 com.a.Dog
P1023 | b = 20
P1024 | c = 30
P1025 | d = 40
P1027 | 4. 跨包子类 com.b.Dog
P1028 | c = 30
P1029 | d = 40
P1031 | 5. 跨包普通类 AccessDemo
P1032 | d = 40
P1034 | 6. 跨包访问 protected 时，看看引用的声明类型
P1035 | dog.c = 30
P1036 | animal.d = 40
P1038 | 进程已结束，退出代码为 0
P1041 | E:\java-mes-study\week-02\com
P1045 | 多态
P1046 | 多态:事物的多种形态
P1047 | 一、核心定义（图1）
P1048 | 权限修饰符：Java 中的关键字，用来控制一个成员被访问的范围
P1049 | 可修饰内容：成员变量、成员方法、构造方法……（还可修饰内部类）
P1050 | 注意：它管的是"谁能看见我"，跟"能不能继承"是两回事。
P1052 | 二、四宫格对照表（图2，原样还原）
表2 | 修饰符 | 同一个类 | 本包中其他类 | 不同包下的子类 | 不同包下的无关类
表2 | private | ✓ |  |  |
表2 | 空着不写(default) | ✓ | ✓ |  |
表2 | protected | ✓ | ✓ | ✓ |
表2 | public | ✓ | ✓ | ✓ | ✓
P1053 | 这张表的三个关键观察点：
P1054 | 从上到下，权限越来越大，每一行比上一行多一个 ✓
P1055 | private 和 public 是两个极端：一个只认自己，一个谁都认
P1056 | 空着不写 = default（默认权限），它不是关键字，不能写出来（写了 default 反而报错，那是 switch 里的）
P1058 | 三、怎么记这张表（三种记忆法，挑顺手的）
P1059 | 方法一：看"多出来的那一列"
P1060 | private    → 只多了"同一个类"
P1061 | 空着不写   → 多了"本包"
P1062 | protected  → 多了"不同包的子类"   ← 只比 default 多这一格
P1063 | public     → 多了"不同包无关类"
P1064 | 方法二：范围同心圆
P1065 | public        ← 整个项目
P1066 |       protected       ← 项目 + 异地子类
P1067 |        (空着)         ← 同一个包
P1068 |        private        ← 只有自己
P1069 | 方法三：一句话口诀
P1070 | 私自家，默同包，护带子，公天下。
P1072 | 四、四个空格子为什么是空的（理解比死记重要）
表3 | 空格 | 原因
表3 | private 跨不出本类 | 设计初衷就是"藏起来"，只给本类用
表3 | default 管不到不同包子类 | 包是它的唯一边界，出了包就失效，哪怕你是儿子
表3 | protected 进不了无关类 | 它专门为"继承"开的口子，没有关系就不给进
P1073 | protected 的精髓：它是 default 的"升级版"，唯一的升级内容就是允许不同包的子类访问。面试问"protected 和 default 区别"，答这一句就满分。
P1075 | 五、真实代码验证
P1076 | package com.a;public class Fu {
P1077 |     private void m1(){}
P1078 |     void m2(){}            // default
P1079 |     protected void m3(){}
P1080 |     public void m4(){}
P1082 |     public void test(){
P1083 |         m1(); m2(); m3(); m4();   // 本类：四个全通 ✓
P1084 |     }
P1085 | }
P1086 | // 同包其他类package com.a;class TongBao {
P1087 |     void f(){
P1088 |         Fu f = new Fu();
P1089 |         // f.m1();  ❌ private
P1090 |         f.m2(); f.m3(); f.m4();   // ✓
P1091 |     }
P1092 | }
P1093 | // 不同包的子类package com.b;import com.a.Fu;public class Zi extends Fu {
P1094 |     void f(){
P1095 |         // m2();    ❌ default 出包失效
P1096 |         m3(); m4();           // ✓ protected 开放给子类
P1097 |     }
P1098 | }
P1099 | // 不同包无关类package com.b;import com.a.Fu;class WuGuan {
P1100 |     void f(){
P1101 |         Fu f = new Fu();
P1102 |         // 只有 f.m4()  ✓
P1103 |     }
P1104 | }
P1106 | 六、3 个高频易错点
P1107 | 易错 1：protected 的"子类访问"有条件
P1108 | public class Zi extends Fu {
P1109 |     void ok(){
P1110 |         m3();              // ✓ 自己的继承来的
P1111 |     }
P1112 |     void no(Fu other){
P1113 |         // other.m3();    ❌ 通过父类对象访问，不同包下不允许！
P1114 |     }
P1115 | }
P1116 | protected 的跨包访问，只能通过 this/super 拿到自己的那份，不能拿别人（其他对象）的。这条能淘汰一大半人。
P1117 | 易错 2：权限修饰"类"时只有两种
P1118 | 外部类只能用 public 或 default，写 private class A{} 直接报错（内部类除外）。表里的四档只针对类成员。
P1119 | 易错 3：重写不能缩小权限
P1120 | class Fu { public void show(){} }class Zi extends Fu {
P1121 |     private void show(){}   // ❌ 报错：正在尝试分配更低的访问权限
P1122 | }
P1123 | 可以放大（protected→public），不能缩小。原因回到上一页的虚方法表：子类对象要能被当父类用，权限变小会让父类引用调不动。
P1125 | 七、开发中怎么选（实战建议）
表4 | 场景 | 用哪个
表4 | 成员变量 | 几乎一律 private + getter/setter（封装）
表4 | 对外功能方法 | public
表4 | 只给子类用的"钩子"方法 | protected
表4 | 工具方法、内部协作 | default（空着不写）
表4 | 构造方法 | 一般 public；单例/工具类用 private
P1126 | 记住一条行业铁律：能小就别大。权限给大了，后期改起来就是灾难。
P1128 | 需要我把这几页（构造方法 → 虚方法表 → 权限修饰符）串成一份继承专题的思维导图或速记卡吗？这三块是继承章节的连环考点，放一起复习效率最高。
P1130 | 已处理
```
