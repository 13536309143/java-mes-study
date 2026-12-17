# 第 02 周　面向对象、集合与综合项目

**2026.12.14-2026.12.20**　　Java 21　　19 章　　23 个独立示例

从对象的状态变化开始，依次练习继承、字符串、集合与项目。跨包访问和文字格斗项目按标注的路径分别保存文件。独立示例可用 JDK 21 直接运行。

<a id="toc"></a>

## 目录

- [01　封装与数据校验](#ch01)
- [02　this、构造方法与对象引用](#ch02)
- [03　静态字段、工具类与状态共享](#ch03)
- [04　final 与枚举的使用边界](#ch04)
- [05　继承、重写与构造顺序](#ch05)
- [06　哪些成员能继承，哪些能访问](#ch06)
- [07　多态、字段隐藏与安全转型](#ch07)
- [08　抽象类与接口的分工](#ch08)
- [09　嵌套类、匿名内部类与 Lambda](#ch09)
- [10　读 API、导包与随机数的范围](#ch10)
- [11　String 的创建、比较与遍历](#ch11)
- [12　查找、截取、替换与清理文本](#ch12)
- [13　StringBuilder 与字符算法](#ch13)
- [14　ArrayList、泛型和删除重载](#ch14)
- [15　综合项目：从主菜单到结算](#ch15)
- [16　Math、质数与自幂数](#ch16)
- [17　数组复制、计时与对象相等](#ch17)
- [18　包装类、拆箱与字符串解析](#ch18)
- [19　大整数与十进制精确计算](#ch19)
- [综合复习与自测](#recap)
- [练习核对与勘误](#checks)
- [分集、原稿与代码索引](#episodes)
- [两周学习回顾](#review)
- [Java 课程 149 集与项目源码对照](#course)

第一周用变量和数组存放数据，用方法处理数据。第二周从学生的年龄和体重出发，把可修改的状态和允许的操作放进同一个类。再用 Person 统一处理不同角色，用集合保存多个对象。

复习时先读规则，再手算输出。章内程序均可独立运行。完整项目、跨包练习和字符串算法另见本周代码目录和本书相应章节。

依据 12.14.docx和课程分集索引。P 为正文段落序号。原稿例题经过归纳，勘误与可运行程序为 AI 补充。整理进度与本人掌握情况分开记录。

<a id="ch01"></a>

## 01　封装与数据校验

[查看原始记录](../1-personal-notes/01-encapsulation/raw.md)　W02-C06　12.14.docx   P0001～P0143 　第 88–89 集 　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

[原始练习](../3-practice-code/learn/src/test1/Test.java) · [完整示例文件](../4-complete-code/examples/38-Encapsulation/Encapsulation.java) · [全部例程](../4-complete-code/README.md)

<a id="ex38"></a>

**例 38**　**把年龄设成 private，为什么还可能出现负数？**

原稿用 Dog 的年龄说明封装（encapsulation）。示例先设为 2，再传入 −200。校验失败时保留 2，这条推理正确。学生练习则用同一个对象记录几次变化，体重依次是 60、70、67、67 千克。

private 限制谁能直接访问字段。真正决定“允许写入什么”的是构造方法和修改方法。test1.Student 的 setAge 直接赋值，全参构造也直接赋值，两个入口都可能写进负数。可以把规则集中在同一处，并明确失败时保留旧值还是抛出异常。

学生练习里 getWeight 读值、加 10、setWeight 写回是可行做法。若多处都要调整体重，也可以由对象自己提供 changeWeight 方法。只读属性可以只提供查询方法。

**易错点**　P41 的 d.name 与原稿前文的 private name 冲突。外部测试类应写 d.setName("小白")。0～30 是这道练习的约定。学生程序还没有输出题目中的学校。

**完整代码**　`Encapsulation.java`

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

**实际输出**

```text
false
2
```

**动手改一改**　年龄原来是 2，依次传 30 和 31，最终是多少？

**参考答案**　30。第一次成功，第二次返回 false。再试 0 与 −1，确认下边界。

[对应课程第 88–89 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=88) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

[返回目录](#toc)

<a id="ch02"></a>

## 02　this、构造方法与对象引用

[查看原始记录](../1-personal-notes/02-this-constructor/raw.md)　W02-C07　12.14.docx   P0144～P0314 　第 90–96 集 　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

[原始练习](../3-practice-code/learn/src/test2/Test.java) · [完整示例文件](../4-complete-code/examples/39-Constructor/Constructor.java) · [全部例程](../4-complete-code/README.md)

<a id="ex39"></a>

**例 39**　**同样写 age，什么时候改到了对象，什么时候只改了形参？**

原稿的局部变量 age 为 10，未赋值的 int 实例字段为 0。局部同名变量遮蔽字段。this 是当前对象的引用，this.age 选中字段。age = age 只把形参赋给自身，原字段可能已经有值。

构造方法（constructor）与类同名且没有返回类型。new 选择匹配的构造方法。Java 21 中可以在首条语句写 this(...) 委托本类其他构造，或 super(...) 调父类构造。this.show() 才是普通实例方法调用。

接上周的数组实验。调用方法时复制的是引用的值。两个变量能指向同一个 Student，借一个引用改年龄，另一个也能看见。把形参改指向新对象，调用者的变量仍指向原对象。

**易错点**　P313 的无参和全参是练习约定。普通类没有声明任何构造器时才隐式提供默认构造器。只提供带参构造可以要求创建时就给出必要数据。链式 setter 还要返回 this。

**完整代码**　`Constructor.java`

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

**实际输出**

```text
19
0
```

**动手改一改**　对 new Student(18) 调 change，调用方随后读到多少？

**参考答案**　19。先改了共享对象，再只改了局部形参。若删除显式无参构造，main 中的 new Student() 将无法编译。

[对应课程第 90–96 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=90) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

[返回目录](#toc)

<a id="ch03"></a>

## 03　静态字段、工具类与状态共享

[查看原始记录](../1-personal-notes/03-static-tools/raw.md)　W02-C08　12.14.docx   P0315～P0509 　第 97–100 集 　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

[原始练习](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) · [完整示例文件](../4-complete-code/examples/40-Shared/Shared.java) · [全部例程](../4-complete-code/README.md)

<a id="ex40"></a>

**例 40**　**换一位老师，两名学生为什么都显示了新名字？**

原稿里学生姓名各自独立，teacherName 却属于 Student 类。两个实例读的是同一份类变量（static field）。Student.teacherName 比用某个学生引用来访问更能表达共享含义。

实例方法有接收对象，可以读取该对象的字段。静态方法没有当前实例，仍然能通过参数访问某个对象。工具方法适合只依赖参数的操作，例如数组求最大值。空数组没有最大值，需要先决定如何报告。

只提供静态方法的工具类可以用私有构造器阻止误建实例。项目的 EnemyCharacter.randomOpponent(random, wins) 则是静态工厂方法，它返回新对手，每场都有独立的生命值。

**易错点**　P323～326 的“静态区”和“直到程序结束”是过度简化。按类理解共享即可，类也可能卸载。P505 的“静态只能调用静态”漏了“没有显式实例时”这个前提。

**完整代码**　`Shared.java`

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

**实际输出**

```text
小林 王老师
小明 王老师
-3
```

**动手改一改**　把每个角色的 hp 改成 static 会怎样？

**参考答案**　角色将共用生命值。一个受伤，另一个读到的生命也会变。POINTS 这种统一规则才适合共用。

[对应课程第 97–100 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=97) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

[返回目录](#toc)

<a id="ch04"></a>

## 04　final 与枚举的使用边界

[查看原始记录](../1-personal-notes/04-final-enum/raw.md)　W02-C09　12.14.docx   P0510～P0706 　第 101–103 集 　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

[原始练习](../3-practice-code/learn/src/test3/Season.java) · [完整示例文件](../4-complete-code/examples/41-Seasons/Seasons.java) · [全部例程](../4-complete-code/README.md)

<a id="ex41"></a>

**例 41**　**哪些值可以修改，哪些选项应该在定义时就列全？**

final 变量在完成赋值后不能重新赋值。局部变量可以稍后赋值，但每条读它的路径上都必须先明确赋值。final 引用限制重新指向，数组元素仍能改变。final 方法禁止重写，final 类禁止派生子类。

枚举（enum）用命名实例表示有限集合。原稿的季节与订单状态、项目的敌人类型都适合这种表示。常量列表先于字段和方法。后面还有成员时用分号隔开。枚举构造器只能是私有的，省略访问修饰符也可以。

values() 按声明顺序给出常量数组。valueOf 按常量名精确匹配，和自定义中文描述无关。枚举能实现接口，不能另写 extends 继承普通类。switch 可按枚举常量分支。

**易错点**　P623～631 的“第一行”指声明次序。枚举常量是枚举实例，能作 case 标签。Java 语言所称的常量变量限于以常量表达式初始化的 final 基本类型或 String，不能把两者混同。

**完整代码**　`Seasons.java`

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

**实际输出**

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

[返回目录](#toc)

<a id="ch05"></a>

## 05　继承、重写与构造顺序

[查看原始记录](../1-personal-notes/05-inheritance/raw.md)　W02-C10　12.14.docx   P0707～P0869 　第 104–111 集 　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

[原始练习](../3-practice-code/learn/src/test4/Student.java) · [完整示例文件](../4-complete-code/examples/42-Parents/Parents.java) · [全部例程](../4-complete-code/README.md)

<a id="ex42"></a>

**例 42**　**Student 为什么可以直接 eat，却要把 name 交给 Person 初始化？**

原稿把学生和其他人员共有的姓名、年龄与行为提到 Person。继承（inheritance）适合表达“学生是一种人”。一个类只有一个直接父类，可以多层继承。Student 自己再定义 school 和 study。

构造器不会被继承。执行 new Student 时，先沿构造调用链完成父类部分的初始化，再完成本类的实例初始化和构造器剩余语句。父类的私有字段由父类负责维护。子类可通过公开的 getName() 读取。

在普通子类构造器中，没有显式 this(...) 或 super(...) 时会隐含 super()。如果找不到可访问的无参父类构造，就要显式选择可用构造。super.show() 选择父类实现，@Override 让编译器检查重写意图。

**易错点**　P810 的“父类只有有参构造，子类会报错”缺少条件。例中的 Student 可以编译，因为显式传了 n。P855 所说框架是否需要无参构造，取决于实例化方式。

**完整代码**　`Parents.java`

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

**实际输出**

```text
父类初始化
子类初始化
小林同学
```

**动手改一改**　删掉上例的 super(n) 会怎样？

**参考答案**　编译器尝试调用 Person()，该构造不存在。实际 test4.Person 有空参构造，因此两个例子要分开判断。

[对应课程第 104–111 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=104) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

[返回目录](#toc)

<a id="ch06"></a>

## 06　哪些成员能继承，哪些能访问

[查看原始记录](../1-personal-notes/06-access-control/raw.md)　W02-C11　12.14.docx   P0870～P1130 　第 112–113 集 　[JLS 第 6 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

[原始练习](../3-practice-code/packages/src/com/b/Dog.java) · [完整示例文件](../4-complete-code/examples/43-Access/Access.java) · [全部例程](../4-complete-code/README.md)

<a id="ex43"></a>

**例 43**　**为什么同一个 Dog 对象，换个变量就不能读取 c？**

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

**完整代码**　`Access.java`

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

**实际输出**

```text
7
9
3
```

**动手改一改**　P1116 说跨包只能用 this 或 super，反例在哪里？

**参考答案**　dog.c 合法，dog 甚至可以是另一只 Dog。去掉访问限制会掩盖练习真正要观察的声明类型差别。

[对应课程第 112–113 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=112) · [JLS 第 6 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)

### 跨包访问的五个源文件

将下面的五个文件按标注路径保存，编译两个包后运行 com.b.AccessDemo。观察同包、跨包子类与跨包普通类的区别。

**源文件**　`com/a/Animal.java`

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

**源文件**　`com/a/Dog.java`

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

**源文件**　`com/a/SamePackageTest.java`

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

**源文件**　`com/b/AccessDemo.java`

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

**源文件**　`com/b/Dog.java`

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

在包含 com 文件夹的目录执行以下命令。

```powershell
javac --release 21 -encoding UTF-8 -d build com/a/*.java com/b/*.java
java -cp build com.b.AccessDemo
```

**实测输出**

```text
Animal 的字段权限 | a 私有 | b 默认 | c 受保护 | d 公开
1. 本类 Animal
a = 10
b = 20
c = 30
d = 40

2. 同包普通类 SamePackageTest
b = 20
c = 30
d = 40

3. 同包子类 com.a.Dog
b = 20
c = 30
d = 40

4. 跨包子类 com.b.Dog
c = 30
d = 40

5. 跨包普通类 AccessDemo
d = 40

6. 跨包访问 protected 时，看看引用的声明类型
dog.c = 30
animal.d = 40
```

[返回目录](#toc)

<a id="ch07"></a>

## 07　多态、字段隐藏与安全转型

[查看原始记录](../1-personal-notes/07-polymorphism/raw.md)　W02-C12　12.14.docx   P1131～P1570 　第 114–116 集 　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [JLS 第 5 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html)

[原始练习](../3-practice-code/packages/src/com/itheima/test2/Test.java) · [完整示例文件](../4-complete-code/examples/44-Dispatch/Dispatch.java) · [全部例程](../4-complete-code/README.md)

<a id="ex44"></a>

**例 44**　**为什么先打印“动物”，随后却是“小狗在吃狗粮”？**

原练习声明 Animal a = new Dog()。编译器先按 Animal 检查可访问成员，并决定字段或重载签名。运行时对可重写的实例方法按实际对象选择实现，这就是动态分派（dynamic dispatch）。

字段按表达式的编译期类型选取。Dog 和 Animal 各有一个 name，两个值可同时存在。子类没重写的方法可继续使用父类实现。多态引用本身不要求子类一定重写方法，重写让差异更显眼。

StudentManager.register(Person person) 接收三种用户，调用同一行 person.work()，分别执行学生、教师、管理员的实现。若只想给学生交作业，先用 instanceof 检查类型。

**易错点**　P1139～1144 还可写接口类型引用。向下转型没有把父类对象变成子类对象，只是检查并改变表达式的静态类型。不兼容的强转可能抛 ClassCastException。null 做 instanceof 测试为 false。

**完整代码**　`Dispatch.java`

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

**实际输出**

```text
动物
小狗在吃狗粮
小黑
汪汪
```

**动手改一改**　让 a 指向真正的 Animal，哪几行发生变化？

**参考答案**　字段仍来自 Animal，eat 执行父类实现，if 块被跳过。直接写 a.bark() 始终不能通过编译。

[对应课程第 114–116 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=114) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [JLS 第 5 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html)

[返回目录](#toc)

<a id="ch08"></a>

## 08　抽象类与接口的分工

[查看原始记录](../1-personal-notes/08-abstract-interface/raw.md)　W02-C13　12.14.docx   P1571～P1763 　第 117–120 集 　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [JLS 第 9 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html)

[原始练习](../3-practice-code/packages/src/com/itheima/test1/Person.java) · [完整示例文件](../4-complete-code/examples/45-Contract/Contract.java) · [全部例程](../4-complete-code/README.md)

<a id="ex45"></a>

**例 45**　**类都要工作，但工作内容不同，父类要把方法写到哪一步？**

抽象类（abstract class）可以保存实例状态、有构造器、提供具体方法，也可以声明没有方法体的抽象方法。它不能直接实例化。具体子类必须拥有所有抽象方法的实现，已有继承实现也可以满足要求。

接口（interface）描述能力。一个类能实现多个接口，接口也能扩展多个接口。接口字段隐含 public static final。接口没有实例构造器。没有方法体的普通接口方法隐含 public abstract，实现时不能降低可见性。

Java 8 引入接口默认方法和静态方法，Java 9 允许私有辅助方法。默认方法可为实现类提供行为，接口静态方法用接口名调用。两个无关接口提供相同签名的冲突默认方法时，类需要明确解决冲突。

**易错点**　P1732 和 P1735 是等价写法，同一接口里只能保留一条。P1750 只适合描述抽象方法。项目 Character 是抽象类，虽然它没声明抽象方法，这依然合法。

**完整代码**　`Contract.java`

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

**实际输出**

```text
吃虫
准备
蛙泳
遵守规则
```

**动手改一改**　给不同继承树里的类添加游泳能力，哪种形式更合适？

**参考答案**　用 Swim 接口共享能力约定。若要共享姓名和初始化逻辑，可像 Person 那样用抽象父类。

[对应课程第 117–120 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=117) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [JLS 第 9 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html)

[返回目录](#toc)

<a id="ch09"></a>

## 09　嵌套类、匿名内部类与 Lambda

[查看原始记录](../1-personal-notes/09-nested-classes/raw.md)　W02-C14　12.14.docx   P1764～P1994 　第 121–124 集 　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [JLS 第 9 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html) · [JLS 第 15 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html)

[原始练习](../3-practice-code/learn/src/AnonInnerClassTest.java) · [完整示例文件](../4-complete-code/examples/46-Nested/Nested.java) · [全部例程](../4-complete-code/README.md)

<a id="ex46"></a>

**例 46**　**把一条排序规则交给集合，为什么能有几种不同写法？**

非静态成员内部类关联外部实例，用 outer.new Inner() 创建。静态嵌套类用 new Outer.Nested()，不需要外部实例。局部类定义在方法等局部作用域内。匿名类在 new 表达式中声明并创建，可继承类或实现接口。

局部类、匿名类与 Lambda 捕获局部变量时，变量必须是 final 或事实上不再赋值。捕获的引用指向可变列表时，仍能修改列表内容。匿名类不能显式声明构造器，编译器会隐式声明一个。需要初始化时能用实例初始化块。

Lambda 的目标类型须为函数式接口。匿名类中的 this 指向该匿名对象，Lambda 沿用外层作用域的 this。匿名比较器与 Lambda 都可按长度排序。Comparator.comparingInt(String::length) 用方法引用提取长度。

本例先按长度排序，pear 和 kiwi 都是 4 个字母，所以保留相对次序。最后切换比较器，apple 虽有 5 个字母，却排在最前。比较打印结果时只改动一条排序规则。

**易错点**　原练习第 11 项用的 String.CASE_INSENSITIVE_ORDER 是比较器常量，按忽略大小写的字典顺序排列。第 10 项预测的 this$0 在本机 javap 检查中未出现，不能依赖编译器字段名。

**完整代码**　`Nested.java`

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

**实际输出**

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

[返回目录](#toc)

<a id="ch10"></a>

## 10　读 API、导包与随机数的范围

[查看原始记录](../1-personal-notes/10-api-random/raw.md)　W02-C15　12.14.docx   P1995～P2045 　第 125 集 　[RandomGenerator](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/random/RandomGenerator.html)

[原始练习](../3-practice-code/learn/src/test1.java) · [完整示例文件](../4-complete-code/examples/47-Range/Range.java) · [全部例程](../4-complete-code/README.md)

<a id="ex47"></a>

**例 47**　**怎样从方法签名推出随机数能取到的最小值和最大边界？**

先查类所在的包、方法是否静态，再看参数、返回值和异常。java.lang 中的公开类型由编译单元隐式导入。同包类型通常可直接使用。其他包可以 import，也可以写全限定名。通配符不会递归导入子包。

Random.nextInt(10) 给出 0～9 的整数，加 1 得到 1～10。nextDouble() 范围是 [0,1)，nextDouble(1.5,2.7) 范围是 [1.5,2.7)。双参数调用要求有限的下界严格小于上界。

长度为 4 的字符串有 4 个字符位置和 5 个插入空隙。取字符时上界传 4，插入数字时传 5。固定种子方便重复观察；验证范围应检查边界条件，不能靠一次输出猜测。

**易错点**　P2039 和 test1.java 第三行注释写了 [0,10)，实际调用给了 1.5 和 2.7。P1998 的隐式导入发生在编译环节，包名相同还需要区分类型是否可见。

**完整代码**　`Range.java`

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

**实际输出**

```text
true
4ABCD
```

**动手改一改**　随机挑最后一个字母，能把 length() 当作字符下标吗？

**参考答案**　不能。末尾下标是 length() − 1。若用 insert 在末尾追加，才允许等于 length()。

[对应课程第 125 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=125) · [RandomGenerator](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/random/RandomGenerator.html)

[返回目录](#toc)

<a id="ch11"></a>

## 11　String 的创建、比较与遍历

[查看原始记录](../1-personal-notes/11-string-equality/raw.md)　W02-C16　12.14.docx   P2046～P2187 　第 126–127 集 　[String](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)

[原始练习](../4-complete-code/src/com/itheima/ui/Login.java) · [完整示例文件](../4-complete-code/examples/48-Strings/Strings.java) · [全部例程](../4-complete-code/README.md)

<a id="ex48"></a>

**例 48**　**屏幕都显示 abc，为什么有时比较会得到 false？**

双引号字面量可以复用同一实例。new String("abc") 显式创建新对象。== 对引用比较身份，equals 按字符串内容比较，equalsIgnoreCase 适合题目允许忽略大小写的字段。空串 "" 可以调用方法，null 不可以。

无参构造得到空串。可以从 char[] 构造文本，或从字节数组按字符集解码。new String(bytes) 使用默认字符集，字节 97～101 在 UTF-8 下恰好得到 abcde。与文件交互时可明确使用 StandardCharsets.UTF_8。

length 和 charAt 以 UTF-16 码元为单位。统计 ASCII 字母数字时可逐个扫描。要按 Unicode 码点遍历可用 codePoints()。登录练习中用户名精确比较，验证码忽略大小写，密码不要擅自改写。

**易错点**　P2115 的“有变量就必用 StringBuilder”过于绝对。常量变量可参与常量折叠，运行期拼接的具体实现也不固定。对可能为 null 的输入，可用已知非空字面量调用 equals。

**完整代码**　`Strings.java`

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

**实际输出**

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

[返回目录](#toc)

<a id="ch12"></a>

## 12　查找、截取、替换与清理文本

[查看原始记录](../1-personal-notes/12-string-operations/raw.md)　W02-C17　12.14.docx   P2188～P2558 　第 128 集 　[String](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)

[原始练习](../4-complete-code/src/com/itheima/ui/Login.java) · [完整示例文件](../4-complete-code/examples/49-TextTools/TextTools.java) · [全部例程](../4-complete-code/README.md)

<a id="ex49"></a>

**例 49**　**如何只保留首字或最后四位，同时避免下标越界？**

substring(begin,end) 左闭右开，长度为 end − begin，要求 0 ≤ begin ≤ end ≤ length。单参数版本取到末尾。abcdefg 从 1 取到 5 得到 bcde。遮盖姓名时先排除空串，表情开头可用 offsetByCodePoints 找边界。

contains 判断是否包含一段文本，startsWith 和 endsWith 判断前后缀。indexOf、lastIndexOf 找不到返回 −1，起点命中是 0。replace 按字面替换，replaceAll 和 matches 使用正则。matches 要匹配整串。

trim 仅去掉两端不大于 U+0020 的码元，strip 按 Character.isWhitespace 处理，能去掉全角空格。toUpperCase 和 toLowerCase 的结果可能受语言区域影响。处理固定格式代码可选 Locale.ROOT。

例如编号 AB007521 长度为 8，保留末四位可从 8 − 4 = 4 处截取，得到 7521。短于四位时可以先把起点限制在 0 以上，使用 s.substring(Math.max(0, s.length() - 4))。

**易错点**　P2553 的“全部返回新对象”不准确。String 的内容不变，方法在无变化时可以返回原引用。replace(" ", "") 只去普通空格。所有需要保留的转换结果都应接住。

**完整代码**　`TextTools.java`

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

**实际输出**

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

[返回目录](#toc)

<a id="ch13"></a>

## 13　StringBuilder 与字符算法

[查看原始记录](../1-personal-notes/13-string-builder/raw.md)　W02-C18　12.14.docx   P2559～P2789 　第 129–132 集 　[StringBuilder](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/StringBuilder.html)

[原始练习](../4-complete-code/src/com/itheima/ui/Login.java) · [完整示例文件](../4-complete-code/examples/50-Builder/Builder.java) · [全部例程](../4-complete-code/README.md)

<a id="ex50"></a>

**例 50**　**反转字符串后，怎样保留反转前的内容？**

StringBuilder 是可变字符序列。append 追加，insert 插入，delete 和 replace 操作左闭右开区间，setCharAt 修改一位。reverse 原地反转并返回自身。需要保留旧内容时先调用 toString 得到 String 快照。

length 是已有内容的长度，capacity 是当前容量。反复追加时可复用同一个容器。少量固定拼接用加号也清楚。StringBuffer 提供同步方法，多步操作是否需要整体同步还要另行判断。

判断回文时保留原串再比较反转结果。第 131 集的长整数加法可同样利用反转，先从个位逐位相加，把每位结果追加到容器，最后反转。这个算法是补充练习，原稿未给出完整题解。

**易错点**　P2700 的 append(null) 不能直接编译，因为存在多个可匹配的重载。append((String) null) 会追加文本 null。显式传入空 char[] 引用则可能抛空指针异常。

**完整代码**　`Builder.java`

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

**实际输出**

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

<a id="ex51"></a>

### 例 51　反转、回文和随机打乱

**反转与打乱的区别是什么？**

反转后每个位置都由原长度和下标唯一决定。回文串和反转后的文本相同。随机打乱则要求保留字符数量和各字符出现次数，顺序不固定。

先用 substring 取出两侧标记之间的文本，再做比较。打乱部分只处理简单英文字母。若逐个 char 交换含表情的字符串，可能拆散一对代理码元。

**完整代码**　`Palindrome.java`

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

**实际输出**

```text
true
lelve
```

**动手改一改**　把 level 换成 java 会怎样？

**参考答案**　反转后为 avaj，与原文不同。第一行变为 false。打乱结果偶尔和原文一样也合法。

[对应课程第 130 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=130) · AI 补充题

<a id="ex52"></a>

### 例 52　长整数字符串逐位相加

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

**完整代码**　`AddStrings.java`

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

**实际输出**

```text
1000
100000000000000000024
```

**动手改一改**　删掉循环条件中的 carry 检查会怎样？

**参考答案**　999 + 1 会丢掉最后的 1，只剩 000。测试 0 + 0 和 99 + 11 可检查普通与连续进位。

[对应课程第 131 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=131) · AI 补充题

<a id="ex53"></a>

### 例 53　扫描单词与转换字符

**行末有多个空格，最后一个单词有多长？**

先让下标从右向左跳过空白，再记下最后一个非空白字符的位置。继续向左，直到遇到空白或越过开头。两次下标之差就是长度。

这里用 Character.isWhitespace 判断分隔符，按 char 统计英文单词。全是空白时第一次循环让下标变为 −1，第二次循环会跳过，返回 0。

**完整代码**　`LastWord.java`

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

**实际输出**

```text
4
0
ABC
```

**动手改一改**　把 Hello Java 换成单个词 Code 会得到什么？

**参考答案**　右端下标为 3，扫描完整个词后 i 等于 −1，所以长度为 4。

[对应课程第 132 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=132) · AI 补充题

[返回目录](#toc)

<a id="ch14"></a>

## 14　ArrayList、泛型和删除重载

[查看原始记录](../1-personal-notes/14-array-list/raw.md)　W02-C19　12.14.docx   P2790～P2928 　第 133–134 集 　[ArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html) · [LinkedList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/LinkedList.html)

[原始练习](../3-practice-code/packages/src/com/itheima/test1/StudentManager.java) · [完整示例文件](../4-complete-code/examples/54-ListOps/ListOps.java) · [全部例程](../4-complete-code/README.md)

<a id="ex54"></a>

**例 54**　**在装着整数的列表中，remove(1) 究竟删除了什么？**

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

**完整代码**　`ListOps.java`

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

**实际输出**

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

<a id="ex55"></a>

### 例 55　对象集合、按编号查找和批量删除

**如何在列表中找到编号 A02，并删除连续两条无效记录？**

集合中放的是对象引用。查找编号时比较字符串内容，命中后可直接返回对象。无匹配项时本例返回 null，调用处要先检查。

同一对象的多个引用共享字段。删除时正向逐个 remove 容易跳过左移到当前位置的元素。可以用 removeIf，或从最后一项倒序处理。

**完整代码**　`StudentList.java`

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

**实际输出**

```text
A02
1 A03
```

**动手改一改**　删除后 found 还能读取原学生吗？

**参考答案**　可以。列表不再保存它，局部变量仍引用它。此处零分删除只是题目假设。

[对应课程第 134 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=134) · AI 补充题

[返回目录](#toc)

<a id="ch15"></a>

## 15　综合项目：从主菜单到结算

[查看原始记录](../1-personal-notes/15-project/raw.md)　W02-C20　12.14.docx   P2929～P2930 　第 135–145 集 　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [ArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html)

[原始练习](../4-complete-code/src/com/itheima/App.java) · [完整示例文件](../4-complete-code/examples/56-RoundTrip/RoundTrip.java) · [全部例程](../4-complete-code/README.md)

<a id="ex56"></a>

**例 56**　**输入一次行动后，哪些对象变了，程序又回到哪里？**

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

**完整代码**　`RoundTrip.java`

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

**实际输出**

```text
26
190 / 54
```

**动手改一改**　为什么打满三场，生命上限变了却没有回满？

**参考答案**　levelUp 调用 grow 只改变上限和攻防。若升级前恰好 200/200，升级后为 200/230。下一场的对手也按 3 胜增强。

[对应课程第 135–145 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=135) · [JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [ArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html)

### 文字格斗项目的七个源文件

从 4-complete-code 目录运行 run.cmd，或按包名编译 src 下的七个文件后运行 com.itheima.App。选择 2 可注册练习账号，选择 3 退出。输入 1 后可按屏幕提示使用试玩账号，验证码每次随机生成。加点连续回车三次得到 10、5、5。

**源文件**　`com/itheima/App.java`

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

**源文件**　`com/itheima/bean/Character.java`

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

**源文件**　`com/itheima/bean/EnemyCharacter.java`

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

**源文件**　`com/itheima/bean/HeroCharacter.java`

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

**源文件**　`com/itheima/bean/User.java`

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

**源文件**　`com/itheima/ui/FightingGame.java`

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

**源文件**　`com/itheima/ui/Login.java`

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

在 4-complete-code 目录启动项目，在主菜单输入 `3` 退出。

```powershell
./run.cmd
```

**实测输出**

```text
┌──────────────────────────────┐
│         文字格斗游戏         │
└──────────────────────────────┘
试玩账号 demo    密码 demo123
账号只在本次运行中有效，请勿使用真实密码。

[1] 登录    [2] 注册    [3] 退出
请选择 > 再见！
```

[返回目录](#toc)

<a id="ch16"></a>

## 16　Math、质数与自幂数

[查看原始记录](../1-personal-notes/16-math/raw.md)　W02-C21　12.14.docx   P2931～P2997 　第 146 集 　[Math](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html)

[原始练习](../4-complete-code/src/com/itheima/bean/Character.java) · [完整示例文件](../4-complete-code/examples/57-Numbers/Numbers.java) · [全部例程](../4-complete-code/README.md)

<a id="ex57"></a>

**例 57**　**判断 49 是不是质数，为什么必须试到 7？**

大于 1 的合数可写成两个大于 1 的整数的积。若两个因子都大于平方根，乘积会大于原数，所以只需查到平方根并包含端点。对正整数用 i <= n / i 可以避免 i * i 溢出。

自幂数把每个十进制数位的 k 次幂相加，k 是位数。153 有三位，1 + 125 + 27 = 153。用 % 10 取末位，用 / 10 去掉末位。Math.pow 返回 double，整数练习可用 long 连乘保存精确结果。

Math.max 与 min 可以分别限制下界和上界。ceil 向正无穷取整，floor 向负无穷取整，round 取最近整数且正好一半时取较大的整数。sqrt、cbrt 分别计算平方根和立方根，random 返回 [0,1) 内的值。

**易错点**　P2946 的“四舍五入”要补负数反例。Math.round(-1.5) 为 −1。Math.abs(Integer.MIN_VALUE) 仍然是负数，要先转成 long 再求绝对值。

**完整代码**　`Numbers.java`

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

**实际输出**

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

[返回目录](#toc)

<a id="ch17"></a>

## 17　数组复制、计时与对象相等

[查看原始记录](../1-personal-notes/17-system-object/raw.md)　W02-C22　12.14.docx   P2998～P3067 　第 147 集 　[System](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/System.html) · [Object](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html)

[原始练习](../4-complete-code/src/com/itheima/bean/Character.java) · [完整示例文件](../4-complete-code/examples/58-CopyObject/CopyObject.java) · [全部例程](../4-complete-code/README.md)

<a id="ex58"></a>

**例 58**　**打印对象时为什么能看到角色属性？复制数组后为什么还会互相影响？**

System.arraycopy(src, from, dst, to, count) 的最后一项是数量。对基本类型复制值，对引用数组复制引用值。修改副本里的共享对象会影响原数组看到的内容，替换副本槽位则不会。

currentTimeMillis 适合记录时间戳。测量同一进程里的耗时更适合用 nanoTime 的差值。打印一万行的时间包括控制台输出。System.exit 会结束虚拟机，退出一个菜单通常用 return 即可。

Object 是类层次的根。默认 equals 按身份，toString 默认形如类名、@ 与哈希值的十六进制表示。项目 Character 重写了 toString，没重写 equals。按业务值重写 equals 时必须保证相等对象的 hashCode 一致。

**易错点**　P3040 的后缀不能当作真实内存地址。两个对象哈希值相同也不保证 equals 为真。对象数组的复制没有自动创建新对象。

**完整代码**　`CopyObject.java`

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

**实际输出**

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

[返回目录](#toc)

<a id="ch18"></a>

## 18　包装类、拆箱与字符串解析

[查看原始记录](../1-personal-notes/18-wrappers/raw.md)　W02-C23　12.14.docx   P3068～P3138 　第 148 集 　[JLS 第 5 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html)

[原始练习](../4-complete-code/src/com/itheima/ui/FightingGame.java) · [完整示例文件](../4-complete-code/examples/59-Boxing/Boxing.java) · [全部例程](../4-complete-code/README.md)

<a id="ex59"></a>

**例 59**　**输入框给出的是字符串，怎样得到一个可以计算的整数？**

八组对应关系为 byte 与 Byte、short 与 Short、int 与 Integer、long 与 Long、float 与 Float、double 与 Double、char 与 Character、boolean 与 Boolean。集合的类型参数需要引用类型，所以用 `ArrayList<Integer>`。

把 int 赋给 Integer 会装箱，反过来会拆箱。Integer.parseInt("123") 返回 int，Integer.valueOf("123") 返回 Integer。Double.parseDouble 和 Long.parseLong 可解析其他数值。项目先 trim，空串走默认值，再转换并检查剩余点数。

对两个 Integer 用 == 比较的是身份。在规定范围内对某些常量装箱有身份保证，超出范围不能依赖结果。比较可空包装对象可用 Objects.equals。和 int 混合比较时留意自动拆箱。

**易错点**　P3135 应写 a.equals(b) 或 Objects.equals(a,b)。强行拆箱 null 会抛 NullPointerException。超出 int 范围的十进制文本会抛 NumberFormatException，不能靠范围判断替代解析失败处理。

**完整代码**　`Boxing.java`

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

**实际输出**

```text
true
124
20
超出 int 范围
```

**动手改一改**　字符串 "020" 解析后是多少？能用它保存编号吗？

**参考答案**　parseInt 默认十进制，结果为 20。若前导零有含义，应把编号保留为字符串。

[对应课程第 148 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=148) · [JLS 第 5 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html)

[返回目录](#toc)

<a id="ch19"></a>

## 19　大整数与十进制精确计算

[查看原始记录](../1-personal-notes/19-big-numbers/raw.md)　W02-C24　12.14.docx   P3139～P3214 　第 149 集 　[BigInteger](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigInteger.html) · [BigDecimal](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html)

[原始练习](../4-complete-code/src/com/itheima/ui/FightingGame.java) · [完整示例文件](../4-complete-code/examples/60-DecimalMath/DecimalMath.java) · [全部例程](../4-complete-code/README.md)

<a id="ex60"></a>

**例 60**　**为什么 0.1 加 0.2 打印出一长串数字？大整数超过 long 怎么办？**

BigInteger 可表达超出 long 范围的整数。用十进制字符串构造，add、subtract、multiply、divide 分别做加减乘除。divideAndRemainder 一次给出商与余数。pow、max、min 可求整数次幂或比较。它不可变，要接收返回值。

二进制浮点通常不能精确表示 0.1。BigDecimal 适合保留输入的十进制含义，优先直接读字符串。new BigDecimal(0.1) 会把已有 double 的实际值带进来。valueOf(0.1) 使用该 double 的标准字符串表示，无法挽回之前计算已丢失的精度。

除法可能有无限循环小数。10 除以 3 时明确给出小数位数和舍入规则。HALF_UP 在恰好居中时向远离零的方向舍入。比较纯数值用 compareTo，equals 还会检查 scale，也就是小数位尺度。

**易错点**　原稿的 0.3 和 3.33 均正确。无舍入参数的精确除法遇到无法有限表示的结果会抛 ArithmeticException。游戏实际使用 int，这一节是独立数值练习。

**完整代码**　`DecimalMath.java`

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

**实际输出**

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

[返回目录](#toc)

<a id="recap"></a>

## 综合复习与自测

### 把三个容易混淆的动作拆开

继承决定子类拥有哪些成员，访问控制决定某行代码能否使用它们，重写决定运行时执行哪个实例方法。对照第 6～7 章的 final 方法、受保护字段和 eat 方法，逐一说出三种判断的结果。

### 综合练习　跟踪一次学员登记

给 Student 增加唯一编号。创建两个不同的学生，再试登记空对象和重复编号。查找时按字符串内容比较，登记成功才加入集合。预期最后保留两人。原 StudentManager 只检查空对象，重复校验留作练习。

### 项目练习　把一轮操作画成表

先记录玩家 200、对手 80。使用强力一击后分别是 190、54。把玩家生命降到 10 再试，预期技能被拒绝，对手数值不变。记录每次方法调用前后的值，就能区分修改对象与重新赋值。

### 自测参考

改名后两个变量同时读到新名字，先检查是否共享同一对象。所有实例一起换老师，检查字段是否为 static。列表中删错整数，检查传入的是 int 下标还是 Integer 值。

### 复核范围

2026-12-16 用 JDK 21 核对本周 9 个练习入口、项目菜单与部分分支，运行 Check 断言和 23 个独立例程。项目未逐条遍历随机路径。第 145 集扩展及原计划中的 MES 业务尚待本人练习。详细结果见练习核对。

### 资料与下一步

依据 12.14.docx 正文、9 张表、1 张图、原始源码及 课程分集索引 分集说明。各章链接为 Java SE 21 规则或 API，核对日期为 2026-12-16。分集仅作主题索引，未逐集观看。复习时可先独立复写一节，再核对输出。

[返回目录](#toc)

<a id="checks"></a>

## 练习核对与勘误

2026-12-16 使用 JDK 21，编译参数为 `javac --release 21 -encoding UTF-8`。分开编译 learn、packages 和完整项目，产物在 build/week-02_2026.12.14-2026.12.20/review1216 下。以下为 AI 复测，待本人复核。

| 原稿或程序 | 观察与修正 |
|---|---|
| test1.Test | 张三从 18 岁、183 cm、60 kg 到 21 岁、185 cm、67 kg。没有输出校名，setAge 也没有判断负数。 |
| test2.Test | 空参加赋值和全参构造均运行。空参构造输出一次提示。P313 的两种构造是练习约定。 |
| test3.test、test4.test | 输出春天及四季描述，学生可吃饭、睡觉、学习。枚举项先于成员声明，父类构造器由 super 调用。 |
| com.b.AccessDemo | 同一实例可经 Dog 变量访问 c。P1116 的“只能通过 this/super”过窄。 |
| com.itheima.test1.Test | 依次执行三种 work 实现，学生可向下转型交作业。 |
| com.itheima.test2.Test | a.name 是动物，d.name 是小黑。两次 eat 都执行 Dog 实现。 |
| AnonInnerClassTest | 11 组输出。长度排序为 pear、kiwi、apple、banana；最后的 CASE_INSENSITIVE_ORDER 是比较器常量，排序结果为 apple、banana、kiwi、pear。 |
| test1 | 第三个数本次约 1.9793。P2039 应按实际参数解释为 [1.5, 2.7)。 |
| P1732、P1735 | 同一接口中两行 swim 只能择一。P2700 的 append(null) 会产生重载歧义。 |

### 独立验证

用 `javap -p -classpath build/week-02/review1216/learn 'AnonInnerClassTest$1'` 反汇编，看到带外部对象参数的构造器和 eat 方法，未见注释预测的 this$0 字段。不能靠字段名判断 Java 语义。

在隔离文件中分别编译子类读取父类私有字段、重写 final 方法、缺少父类无参构造调用和 append(null)，四次都按预期编译失败。原源码未被修改。另有 23 个独立例程逐个编译运行，实际输出在对应 output.txt。

### 完整项目

空输入正常退出，输入 0 后输入 3 可恢复并退出。试注册时分别输入纯数字、重复用户名和有效用户名，最后注册成功。尝试查询不存在的用户，得到未注册提示。

[Check.java](../4-complete-code/checks/Check.java) 用 -ea 实测数值、继承、引用、集合、字符串以及项目对象。10、5、5 加点后首击返回 26，双方剩 190 和 54。恢复至上限后升级为 200/230，生命恰好 10 时技能被拒，分配 19 点抛异常。没有穷举随机对局和交互式验证码。第 145 集四项扩展未见实现。

原稿的 9 张表、1 张图与正文见[来源表](../1-personal-notes/source-map.md)。本次按 课程分集索引 和实际源码核对，未逐集观看视频。

[返回目录](#toc)

<a id="episodes"></a>

## 分集、原稿与代码索引

以下对应 课程分集索引 的主题。题目经过改编，原项目分类不代表个人学习进度。第 94～95 集衔接上周值传递。第 130～132 集含补充题。第 145 集是待做扩展。

| 集数 | 主题 | 原稿或关联知识 | 完整源码 |
|---|---|---|---|
| [88–89](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=88) | 封装与数据校验 | [原稿](../1-personal-notes/01-encapsulation/raw.md) | [Encapsulation](../4-complete-code/examples/38-Encapsulation/Encapsulation.java) |
| [90–96](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=90) | this、构造方法与对象引用 | [原稿](../1-personal-notes/02-this-constructor/raw.md) | [Constructor](../4-complete-code/examples/39-Constructor/Constructor.java) |
| [97–100](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=97) | 静态字段、工具类与状态共享 | [原稿](../1-personal-notes/03-static-tools/raw.md) | [Shared](../4-complete-code/examples/40-Shared/Shared.java) |
| [101–103](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=101) | final 与枚举的使用边界 | [原稿](../1-personal-notes/04-final-enum/raw.md) | [Seasons](../4-complete-code/examples/41-Seasons/Seasons.java) |
| [104–111](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=104) | 继承、重写与构造顺序 | [原稿](../1-personal-notes/05-inheritance/raw.md) | [Parents](../4-complete-code/examples/42-Parents/Parents.java) |
| [112–113](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=112) | 哪些成员能继承，哪些能访问 | [原稿](../1-personal-notes/06-access-control/raw.md) | [Access](../4-complete-code/examples/43-Access/Access.java) |
| [114–116](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=114) | 多态、字段隐藏与安全转型 | [原稿](../1-personal-notes/07-polymorphism/raw.md) | [Dispatch](../4-complete-code/examples/44-Dispatch/Dispatch.java) |
| [117–120](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=117) | 抽象类与接口的分工 | [原稿](../1-personal-notes/08-abstract-interface/raw.md) | [Contract](../4-complete-code/examples/45-Contract/Contract.java) |
| [121–124](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=121) | 嵌套类、匿名内部类与 Lambda | [原稿](../1-personal-notes/09-nested-classes/raw.md) | [Nested](../4-complete-code/examples/46-Nested/Nested.java) |
| [125](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=125) | 读 API、导包与随机数的范围 | [原稿](../1-personal-notes/10-api-random/raw.md) | [Range](../4-complete-code/examples/47-Range/Range.java) |
| [126–127](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=126) | String 的创建、比较与遍历 | [原稿](../1-personal-notes/11-string-equality/raw.md) | [Strings](../4-complete-code/examples/48-Strings/Strings.java) |
| [128](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=128) | 查找、截取、替换与清理文本 | [原稿](../1-personal-notes/12-string-operations/raw.md) | [TextTools](../4-complete-code/examples/49-TextTools/TextTools.java) |
| [129–132](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=129) | StringBuilder 与字符算法 | [原稿](../1-personal-notes/13-string-builder/raw.md) | [Builder](../4-complete-code/examples/50-Builder/Builder.java) |
| [130](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=130) | 反转、回文和随机打乱 | [补充题](../1-personal-notes/13-string-builder/raw.md) | [Palindrome](../4-complete-code/examples/51-Palindrome/Palindrome.java) |
| [131](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=131) | 长整数字符串逐位相加 | [补充题](../1-personal-notes/13-string-builder/raw.md) | [AddStrings](../4-complete-code/examples/52-AddStrings/AddStrings.java) |
| [132](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=132) | 扫描单词与转换字符 | [补充题](../1-personal-notes/13-string-builder/raw.md) | [LastWord](../4-complete-code/examples/53-LastWord/LastWord.java) |
| [133–134](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=133) | ArrayList、泛型和删除重载 | [原稿](../1-personal-notes/14-array-list/raw.md) | [ListOps](../4-complete-code/examples/54-ListOps/ListOps.java) |
| [134](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=134) | 对象集合、按编号查找和批量删除 | [补充题](../1-personal-notes/14-array-list/raw.md) | [StudentList](../4-complete-code/examples/55-StudentList/StudentList.java) |
| [135–145](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=135) | 综合项目：从主菜单到结算 | [原稿](../1-personal-notes/15-project/raw.md) | [RoundTrip](../4-complete-code/examples/56-RoundTrip/RoundTrip.java) |
| [146](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=146) | Math、质数与自幂数 | [原稿](../1-personal-notes/16-math/raw.md) | [Numbers](../4-complete-code/examples/57-Numbers/Numbers.java) |
| [147](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=147) | 数组复制、计时与对象相等 | [原稿](../1-personal-notes/17-system-object/raw.md) | [CopyObject](../4-complete-code/examples/58-CopyObject/CopyObject.java) |
| [148](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=148) | 包装类、拆箱与字符串解析 | [原稿](../1-personal-notes/18-wrappers/raw.md) | [Boxing](../4-complete-code/examples/59-Boxing/Boxing.java) |
| [149](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=149) | 大整数与十进制精确计算 | [原稿](../1-personal-notes/19-big-numbers/raw.md) | [DecimalMath](../4-complete-code/examples/60-DecimalMath/DecimalMath.java) |

[返回目录](#toc)

<a id="review"></a>

## 两周学习回顾

12.7 的记录从变量、输入开始。Demo15 中的 1 和 10 恰好落在开区间之外，能用它检查需求中的“之间”到底含不含端点。接着用循环和数组管理多项数据，把打印、查找、去重抽成方法。去重后数组长度不变，改变的是有效前缀和元素内容。对象与方法重载也已经在本周出现。

12.14 的记录把分散的数据放进 Student。同一个对象经历数次变化，从 18 岁、183 cm、60 kg 到 21 岁、185 cm、67 kg。继续看 Person 和三个子类，就能理解为什么同一句 person.work() 会执行不同的实现。跨包练习把继承、访问权限和重写三个问题分开。

两周最适合连着复现的是 [PassValue](../../week-01_2026.12.7-2026.12.13/4-complete-code/examples/30-PassValue/PassValue.java)、[Constructor](../4-complete-code/examples/39-Constructor/Constructor.java) 和 [RoundTrip](../4-complete-code/examples/56-RoundTrip/RoundTrip.java)。先看数组槽位，再看年龄和角色生命，追踪引用复制后哪个对象被改动。

项目中，字符串用于录入和比较，集合保存多个用户，枚举列出对手类型。技能消耗和恢复是两步，升级只增加上限。项目可与工具类一起看，但 BigDecimal 和 BigInteger 是单独的数值练习。

[第一周勘误](../../week-01_2026.12.7-2026.12.13/2-study-notes/week-01-java-notes.md#checks) · [第二周勘误](#checks)。原始材料未提供完整学习时长或逐题验收记录。第 79～84、130～132 集补充了可复现的算法练习。第 145 集扩展仍保留为作业。

[返回目录](#toc)

<a id="course"></a>

## Java 课程 149 集与项目源码对照

想快速读懂游戏，先看第 135 集，再顺着下面的路线追踪一次登录和战斗。每行的集数可打开对应视频。点文件名查看当前项目源码，在 IDEA 里按 Ctrl+G 输入行号。

| 学习路线 | 读代码时要回答的问题 | 相关集数 |
|---|---|---|
| 入口与主菜单 | 先找 main，再看输入 1、2、3 后分别执行哪个方法。 | [7](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=7)、[20](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=20)、[41](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=41)、[49](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=49)、[69](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=69)、[135](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=135) |
| 注册与登录 | 跟踪一次注册，解释为什么验证码错误不会扣密码机会。 | [88](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=88)、[91](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=91)、[127](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=127)、[129](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=129)、[133](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=133)、[134](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=134)、[136](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=136)、[137](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=137) |
| 角色与血条 | 手算 10 / 5 / 5 加点，比较玩家与对手的构造方法。 | [14](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=14)、[37](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=37)、[95](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=95)、[102](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=102)、[104](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=104)、[109](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=109)、[117](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=117)、[138](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=138)、[139](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=139)、[140](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=140) |
| 一回合的伤害 | 从玩家选择 2 跟到敌人扣血，再回到敌方行动条件。 | [23](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=23)、[33](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=33)、[46](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=46)、[50](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=50)、[108](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=108)、[114](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=114)、[115](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=115)、[141](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=141)、[142](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=142)、[146](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=146) |
| 胜负与下一场 | 追踪 wins 和 round 的作用域，解释为什么第 3 胜会升级。 | [15](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=15)、[29](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=29)、[48](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=48)、[76](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=76)、[143](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=143)、[144](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=144) |
| 课后与补充 | 区分还没做的扩展，以及工具类在游戏里的具体用法。 | [145](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=145)、[146](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=146)、[147](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=147)、[148](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=148)、[149](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=149) |

**怎么读这份表**　直接（85 集）表示本集至少有一个主要知识点在代码中出现。迁移（39 集）表示同样的解题思路能用到游戏，原题和实现可能不同。未用（16 集）表示当前没有对应功能。环境（9 集）涵盖导学、配置和运行原理。每集只选一个主要分类。

依据 B 站 149 集分集标题、部分视频的课件与代码画面，以及本地 7 个 Java 文件和启动脚本整理。没有逐集完整观看。源码位置按 2026-12-16 的本地版本标注，修改文件后行号可能变化。

### 课程索引 01

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [1 · 阿玮寄语](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=1) | 课程导学与学习目标 | 环境 · 启动 | 先跑通一局，再按“输入、状态变化、输出”复述发生了什么。导学没有单独的业务代码。 | — |

### 程序运行与源码定位（2–11）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [2 · 初始Java](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=2) | Java 程序和运行入口 | 环境 · 启动 | 先找到 App 类。运行 main 后，程序会创建输入对象，进入登录菜单。 | [App.java](../4-complete-code/src/com/itheima/App.java) 8–12 |
| [3 · JDK的下载和安装](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=3) | JDK、编译器和运行时 | 环境 · 启动 | JDK 提供 javac 和 java。脚本先检查电脑上能否找到编译器。 | [启动游戏.cmd](../4-complete-code/run.cmd) 5–9 |
| [4 · 环境变量](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=4) | 命令搜索路径 PATH | 环境 · 启动 | 理解为什么在项目目录里也能执行 javac。脚本临时把 JDK 的 bin 目录放到 PATH 前面。 | [启动游戏.cmd](../4-complete-code/run.cmd) 5–8 |
| [5 · JDK配置到环境变量](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=5) | 配置并验证 JAVA_HOME | 环境 · 启动 | 先找这台电脑上 IDEA 安装的 JDK，再尝试 JAVA_HOME 和原有 PATH。换电脑时先检查这几行。 | [启动游戏.cmd](../4-complete-code/run.cmd) 5–11 |
| [6 · IDEA的下载和安装](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=6) | IDEA、项目与 SDK | 环境 · 启动 | 打开 test 项目，确认项目 SDK，运行 App.main 或选择“文字格斗游戏”配置。 | [App.java](../4-complete-code/src/com/itheima/App.java) 8–12 |
| [7 · HelloWorld](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=7) | main 入口与控制台输出 | 直接 · 启动 | 从打印一行扩展到打印主菜单。println 换行，print 让光标留在输入提示后面。 | [App.java](../4-complete-code/src/com/itheima/App.java) 8–15<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 19–27 |
| [8 · IDEA的基本设置和AI插件安装](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=8) | IDE 设置、编码与辅助工具 | 环境 · 启动 | 中文和血条依赖正确的字符编码。脚本指定 UTF-8，启动游戏不依赖 AI 插件。 | [启动游戏.cmd](../4-complete-code/run.cmd) 4–11 |
| [9 · 注释](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=9) | 注释解释规则和意图 | 直接 · 回合 | 读伤害公式前的注释，理解为何要保留 1 点伤害。再看防御状态何时清除。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 51–56<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 47–50 |
| [10 · 解释HelloWorld-关键字](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=10) | 类声明、关键字、main 方法签名 | 直接 · 启动 | 在入口辨认 public、class、static、void。main 可以由 JVM 调用，无需先创建 App 对象。 | [App.java](../4-complete-code/src/com/itheima/App.java) 8–12 |
| [11 · AI时代下正确的学习方法](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=11) | 借助 AI 学习和验证程序 | 环境 · 启动 | 练习时先预测“生命恰好为 10 能否用技能”，再读代码验证。这里是学习建议。 | — |

### 变量与运算符（12–35）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [12 · 字面量](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=12) | 整数字面量、字符串字面量 | 直接 · 角色 | 20 是可分配点数，10 是技能消耗。加点不合法时的提示文字也是字面量。 | [HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 4–10 |
| [13 · 变量](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=13) | 变量声明、初始化与更新 | 直接 · 结算 | wins 从 0 开始，每赢一场加 1。它定义在场次循环外，所以换对手时仍保留。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 17–21<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 31–35 |
| [14 · 变量练习-街头霸王](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=14) | 用变量计算攻击、防御与剩余生命 | 迁移 · 角色 | 把两个角色各自的变量放进对象。先用攻击、倍率和对手防御算伤害，再从对手生命中扣除。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 4–9<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–56<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 35–37 |
| [15 · 变量的注意事项](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=15) | 变量作用域和生命周期 | 直接 · 回合 | 比较 wins 和 round。胜场属于本局，回合数在每次进入 fight 时重新从 1 计起。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 17–21<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 75–78 |
| [16 · 计算机的存储规则](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=16) | 数据表示、字符与编码 | 迁移 · 启动 | 可结合血条字符理解源码如何编码和显示。游戏没有手动实现二进制编码转换。 | [启动游戏.cmd](../4-complete-code/run.cmd) 4–11<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 67–70 |
| [17 · 数据类型](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=17) | 基本类型和引用类型 | 直接 · 角色 | hp 用 int，defending 用 boolean，名字用 String。敌人类型 type 是指向枚举值的引用。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 4–9<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 25–26 |
| [18 · 数据类型练习-计算BMI](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=18) | 根据公式选择数值类型 | 迁移 · 角色 | BMI 练习要考虑小数，游戏的初始生命和攻击用整数公式计算。比较两者何时能接受取整。 | [HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 7–10 |
| [19 · 标识符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=19) | 标识符与命名习惯 | 直接 · 角色 | 对比类名 HeroCharacter、方法名 healthBar、常量名 SKILL_COST。名称能提示它们各自的用途。 | [HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 3–8<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 67–70 |
| [20 · 键盘录入](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=20) | Scanner 与键盘录入 | 直接 · 启动 | main 只创建一个 Scanner，传进登录模块。菜单通过 nextLine 读取整行。 | [App.java](../4-complete-code/src/com/itheima/App.java) 9–11<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 25–29 |
| [21 · 键盘录入练习-两数之和](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=21) | 多次输入与计算 | 迁移 · 角色 | 把“读两个数再相加”迁移到加点。读取生命和攻击后，从总点数中依次扣掉它们。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 48–53 |
| [22 · 键盘录入练习-BMI](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=22) | 输入、公式计算与结果验证 | 迁移 · 角色 | 对照 BMI 的处理过程。输入 10、5、5，按属性公式应得到 200 生命、20 攻击、5 防御。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 44–53<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 7–9 |
| [23 · 算数运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=23) | 加减乘除、取余与整数除法 | 直接 · 回合 | 伤害按攻击乘倍率再除以 100。wins % 3 等于 0 时触发成长，两个地方的除法用途不同。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–56<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 31–35 |
| [24 · 运算符练习-数值拆分](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=24) | 整除和取余拆分数值 | 迁移 · 结算 | 数位拆分常用 % 10。游戏用 % 3 判断是否满三胜，没有拆出数字的各位。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 31–35 |
| [25 · 运算符练习-时间转换](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=25) | 时间单位换算与余数 | 未用 · 结算 | 当前只统计胜场，没有计时。可加一项练习，把总秒数按除以 60 的商和余数显示成分、秒。 | — |
| [26 · 类型转换](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=26) | 自动类型提升和强制转换 | 迁移 · 回合 | 伤害公式中各项都是 int，结果会截去小数。parseInt 是解析文本，与数值类型的强制转换不同。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–54<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 59–64 |
| [27 · 字符运算](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=27) | char 与数值运算 | 迁移 · 登录 | 验证码从字符串按下标取字符，随后追加到构建器。没有使用字符编码加减来生成字母。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 98–105 |
| [28 · 字符串拼接操作](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=28) | 加号拼接字符串与对象 | 直接 · 角色 | 打印“我方”加角色时会取得角色的字符串表示。观察数字如何和中文属性名拼成一行。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 73–76<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 22–24 |
| [29 · 自增自减运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=29) | 前后缀自增与自减 | 直接 · 结算 | wins++ 记录胜利，attemptsLeft-- 记录输错密码。打印 round++ 时本次先显示旧值再递增。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 31–34<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 75–78<br>[User.java](../4-complete-code/src/com/itheima/bean/User.java) 35–40 |
| [30 · 赋值运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=30) | 简单赋值和复合赋值 | 直接 · 角色 | 升级用 += 增加三项属性，加点用 -= 扣掉已分配的攻击点。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 45–49<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 48–52 |
| [31 · 关系运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=31) | 关系运算与布尔结果 | 直接 · 回合 | 存活只要求 hp 大于 0，技能要求生命大于 10。因此剩 10 点仍能普攻，但不能放技能。 | [HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 14–16<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 31–33 |
| [32 · 逻辑运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=32) | 与、或、非组合条件 | 直接 · 回合 | 选择 2 或 3，同时生命不足，才要求重选。选择 1 不受技能门槛影响。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 98–104 |
| [33 · 短路逻辑运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=33) | 短路求值与条件顺序 | 直接 · 回合 | 我方已倒下时，循环条件不再检查敌方。普攻时也不会求值右侧的技能资格判断。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 77–82<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 100–103 |
| [34 · 三元运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=34) | 三元表达式按条件取值 | 直接 · 回合 | 防御中返回减半后的伤害，否则返回原伤害。另一个例子是按 useSkill 选择行动名称。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 42–45<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 84–87 |
| [35 · 运算符的优先级](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=35) | 运算顺序和括号 | 直接 · 回合 | 攻击 20、倍率 180、防御 8 时伤害为 28。把 180 / 100 提前算会因整数除法得到错误结果。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–54<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 100–103 |

### 判断、选择与循环（36–55）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [36 · if的第一种格式](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=36) | 单分支 if | 直接 · 结算 | 胜场能被 3 整除才调用 levelUp。赢第 2 场时，程序直接跳过升级代码。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 31–37 |
| [37 · 练习：游戏血条计算](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=37) | 扣血、回血和生命上下限 | 直接 · 角色 | 课堂用 if 把生命限制在 0 到 200。本版用 Math.max 和 Math.min 把生命限制在 0 到 maxHp，再把比例换成 20 格血条。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 35–42<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 67–70 |
| [38 · if语句的细节](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=38) | if 控制的语句范围 | 直接 · 回合 | 敌人倒下就立即 break。后面的敌方行动只有在敌人存活时才会执行。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 81–85 |
| [39 · if的第二种格式和练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=39) | if / else 二选一 | 直接 · 回合 | 伤害为 0 时提示对手进入防御姿态，否则打印行动和伤害。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 84–91 |
| [40 · if的第三种格式和多个经典案例](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=40) | if / else if / else 与分支顺序 | 直接 · 注册 | 先验证用户名格式，再查重，两项通过才跳出输入循环。顺序决定先看到哪条提示。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 65–76 |
| [41 · switch语句](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=41) | switch 按选项分发 | 直接 · 启动 | 输入 1 登录、2 注册、3 返回并退出。其他输入走 default，重新显示菜单。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 25–41 |
| [42 · switch的其他知识点](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=42) | 箭头分支和 switch 表达式 | 直接 · 回合 | 对比菜单执行动作和敌方返回伤害。刺客分支要执行多条语句，用 yield 交回结果。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 51–62<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 28–40 |
| [43 · for循环](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=43) | for 的初值、条件、更新 | 直接 · 登录 | 从 i = 0 开始，只要 i 小于 4 就追加一个字母。循环结束再插入数字。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 98–105 |
| [44 · for的4道基本练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=44) | 确定循环边界、累加与计数 | 迁移 · 登录 | 把固定次数练习用到验证码。若想改为 5 个字母加 1 个数字，要同时把插入位置的上界从 5 改到 6。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 99–104 |
| [45 · for的3道算法题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=45) | 区间条件统计、数列递推 | 迁移 · 结算 | 对照循环里更新状态的思路。游戏只累计胜场并按余数触发升级，没有计算斐波那契数列。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 31–38 |
| [46 · while循环](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=46) | 条件控制的 while 循环 | 直接 · 回合 | 回合次数事先未知。双方都活着才进入下一轮，玩家先行动。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 75–85 |
| [47 · while的3道算法题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=47) | 按条件反复更新数值、控制终止 | 迁移 · 回合 | 将练习中“每轮改变一个量”的思路迁移到剩余生命。确认每次受击后是否仍能继续。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 75–92<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 35–37 |
| [48 · dowhile循环](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=48) | do-while 先执行再判断 | 直接 · 结算 | 登录后至少打一次。赢了才询问是否继续，输了直接 break 进入总胜场结算。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 17–28<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 31–41 |
| [49 · 无限循环](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=49) | 无限循环的出口 | 直接 · 启动 | while (true) 反复显示菜单。选择 3 时 return 结束 start，主程序随之结束。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 25–42 |
| [50 · break关键字和综合练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=50) | break 退出最近一层循环 | 直接 · 回合 | 击败对手时退出回合循环，我方失败时退出场次循环。两个 break 退出的范围不同。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 77–85<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 26–29 |
| [51 · continue关键字和综合练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=51) | continue 跳过本轮余下步骤 | 直接 · 回合 | 生命不足或选项非法时回到输入提示，不让对手白白获得一次行动。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 98–115 |
| [52 · 练习：猜数字小游戏](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=52) | 随机目标、输入反馈与重试 | 迁移 · 登录 | 猜数和验证码都要生成随机值再比较。验证码输错后会重新生成，用户不需要猜大小关系。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 98–105<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 123–130 |
| [53 · 循环嵌套](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=53) | 双层循环与内外层退出条件 | 直接 · 登录 | 外层控制密码机会，内层重试验证码。内层 break 只代表验证码通过，还要校验密码。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 118–135 |
| [54 · 练习：打印多个复杂图形](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=54) | 按位置重复输出字符 | 迁移 · 角色 | 图形题按行列组织输出。这里把血条看作一行图形，用 repeat 拼出填充区与空白区。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 67–71 |
| [55 · 练习：打印九九乘法表](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=55) | 嵌套循环、三角形边界和格式化 | 未用 · 回合 | 游戏只按回合逐行输出，没有九九乘法表。可练习打印一张攻击与防御组合的伤害表。 | — |

### 数组（56–68）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [56 · 什么是数组？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=56) | 数组存放同类元素 | 直接 · 角色 | Type.values() 返回 Type 数组。它列出的是敌人种类，每场再按选中类型创建一个敌人对象。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [57 · 数组的学习内容](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=57) | 数组类型、长度与下标 | 直接 · 角色 | 分清 types、types.length、types[i]，分别表示整组类型、种类数量和选中的一个类型。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [58 · 数组的静态初始化](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=58) | 静态初始化和固定元素 | 迁移 · 角色 | 四种敌人写在枚举声明中。数组由 values() 返回，源码没有手写数组初始化列表。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 6–10<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–35 |
| [59 · 数组中元素的访问](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=59) | 用下标访问数组元素 | 直接 · 角色 | nextInt(types.length) 返回合法下标。四种类型对应下标 0 到 3。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [60 · 数组的遍历](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=60) | 按顺序访问每个元素 | 迁移 · 登录 | 查用户时遍历的是 ArrayList。敌人类型数组只随机取一个元素，没有逐个遍历。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 45–51<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–35 |
| [61 · 数组的动态初始化](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=61) | 按长度创建数组及元素默认值 | 未用 · 结算 | 游戏没有用 new int[n] 存每场成绩。可练习用固定长度数组记录最近五场的回合数。 | — |
| [62 · 数组的常见问题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=62) | 数组下标越界与有效范围 | 直接 · 角色 | 数组长度本身不能作为下标。用长度作 nextInt 的排他上界，可以避免抽到下标 4。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [63 · 练习1：查找数据](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=63) | 线性查找和未找到的返回值 | 迁移 · 登录 | 将数组查找迁移到用户列表。找到就返回 User，找完仍没有就返回 null。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 45–52 |
| [64 · 练习2：数组中的最大值](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=64) | 维护当前最大值 | 未用 · 结算 | 没有一组历史胜场供遍历。maxHp 是生命上限，不是遍历数组找出的最高分。 | — |
| [65 · 练习3：打乱数组中的数据](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=65) | 随机下标与交换元素 | 迁移 · 角色 | 当前只抽一个敌人，不改动数组顺序。若希望四种敌人轮流出场且一轮内不重复，才需要洗牌。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [66 · 练习4：去除重复元素](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=66) | 重复检测与去重 | 迁移 · 注册 | 注册前阻止同名账号，生成编号时避开已有 ID。这里是新增前检查，没有清洗已有数组。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 69–74<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 54–59 |
| [67 · 练习5：快慢指针](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=67) | 快慢指针与原地压缩 | 未用 · 注册 | 当前用户列表不删除元素，也不用两个指针压缩数据。可以单独用一组重复编号练习去重。 | — |
| [68 · 数组的作业（作业要交哦）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=68) | 两数之和、有序数组合并、查找插入位置 | 未用 · 结算 | 这三道作业没有对应功能。如果增加两个有序排行榜的合并，可以练习第二题。 | — |

### 方法（69–73）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [69 · 什么是方法？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=69) | 方法封装一项行为 | 直接 · 回合 | isAlive 返回能否行动，takeDamage 改变生命，heal 返回实际恢复值。对比每个方法的职责。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 31–42 |
| [70 · 三道方法练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=70) | 用方法封装判断、遍历与输出 | 迁移 · 回合 | 对照练习中的方法设计。canUseSkill 返回布尔值，healthBar 返回字符串，界面决定如何显示。 | [HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 14–21<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 67–70 |
| [71 · 定义方法的小诀窍（重要）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=71) | 按输入和结果设计参数、返回值 | 直接 · 角色 | readPoints 接收属性名、上下界、默认值，返回一个合法整数。三个属性共用一个方法。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 48–53<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 56–64 |
| [72 · 方法的重载和总结](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=72) | 同名不同参数的重载 | 直接 · 登录 | append 和 insert 在 JDK 中各有多种参数版本。观察这里如何根据 char 和 int 选中各自的重载。子类覆盖 reduceDamage 则属于重写。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 99–105<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 42–45 |
| [73 · 方法的作业（作业要交哦）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=73) | 评分、班级统计、运费计算中的方法拆分 | 迁移 · 结算 | 沿用把一项业务拆成小方法的思路，把回血、升级、询问是否继续分开。当前没有计算平均成绩或运费。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 31–42<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 30–36 |

### 运行机制与内存（74–78）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [74 · Java的运行机制](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=74) | 源码编译、字节码与 JVM | 环境 · 启动 | 脚本用 javac 编译到 out/text-game，再用 java 按类名运行 com.itheima.App。 | [启动游戏.cmd](../4-complete-code/run.cmd) 8–12<br>[App.java](../4-complete-code/src/com/itheima/App.java) 8–12 |
| [75 · 内存和内存地址](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=75) | 引用、对象身份与空引用 | 迁移 · 登录 | findUser 返回找到的对象引用。返回 null 时要先处理，不能直接调用 isLocked。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 45–51<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 112–118 |
| [76 · 变量和方法的内存分配](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=76) | 方法调用、局部变量与栈帧 | 迁移 · 结算 | start 调用 fight，fight 又调用 playerTurn。每次 fight 返回后，本场的 round 不再保留。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 17–25<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 75–82 |
| [77 · 数组的内存分配](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=77) | 数组引用与数组中的元素 | 迁移 · 角色 | types 指向一个数组，数组元素指向枚举常量。new EnemyCharacter 创建的是本场对手。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [78 · 数组在方法中传递](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=78) | 引用类型参数按值传递 | 迁移 · 回合 | 本版传递的是角色对象。方法接收引用的副本，修改目标对象的生命后，调用方能观察到变化。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 75–82<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–56 |

### 算法训练（79–84）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [79 · 删除数据](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=79) | 删除指定数据、保留有效元素 | 未用 · 注册 | 当前账号只能添加和查询。输错三次会锁定，用户对象仍在集合里，不会被删除。 | — |
| [80 · 红包问题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=80) | 红包分配中的总额和剩余量 | 迁移 · 角色 | 分配 20 点属性也要维护剩余总量，最后一项用完余额。这里由玩家分配，并不随机发红包。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 48–53 |
| [81 · 二路归并找中位数](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=81) | 两个有序数组归并、奇偶长度与中位数 | 未用 · 结算 | 游戏没有保存两组有序战绩。若将来比较两轮挑战的回合数，可练习合并后找中位数。 | — |
| [82 · 多数据统计](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=82) | 用下标分类计数、统计票数 | 迁移 · 结算 | 当前只用 wins 统计总胜场。可将投票统计思路迁移为按四种敌人分别统计获胜次数。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 19–21<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 31–34 |
| [83 · 接雨水](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=83) | 用左右边界计算各位置的积水量 | 未用 · 回合 | 当前血量限制只需比较当前值和上下限，不需要找一组高度的左右边界。 | — |
| [84 · 大乐透](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=84) | 随机选数、不重复约束和结果核对 | 迁移 · 角色 | 游戏也随机抽取，但两场可以遇到相同对手。若要同一轮不重复，抽取后就需记录选过的类型。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–36 |

### 面向对象基础（85–93）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [85 · 什么是面向对象？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=85) | 按对象划分状态与行为 | 直接 · 角色 | User 管账号和登录机会，Character 管生命与伤害。登录名可作为角色名，密码无需传入战斗。 | [User.java](../4-complete-code/src/com/itheima/bean/User.java) 3–12<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 4–16 |
| [86 · 类和对象](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=86) | 类是模板，对象是一次创建的实例 | 直接 · 角色 | 每局创建一名玩家，每场创建一个对手。胜利后玩家保留当前生命，对手换成新对象。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 17–25<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 44–53 |
| [87 · 面向对象中的小细节](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=87) | 成员变量与局部变量、对象方法 | 直接 · 角色 | hp 属于角色，before 只在 heal 内使用。保存旧值才能算出实际恢复量。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 5–16<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 39–43 |
| [88 · 面向对象中数据安全的问题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=88) | 封装字段，通过行为维护状态 | 直接 · 登录 | attemptsLeft 是私有字段。界面只调用 checkPassword，扣次数和成功重置由 User 完成。 | [User.java](../4-complete-code/src/com/itheima/bean/User.java) 3–7<br>[User.java](../4-complete-code/src/com/itheima/bean/User.java) 27–41 |
| [89 · 数据安全的练习：学生](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=89) | 用私有属性和受控方法保护数据 | 迁移 · 角色 | 像保护学生属性一样限制生命的修改。外部可读取 hp，变更则通过扣血或治疗方法。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 19–25<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 35–43 |
| [90 · 就近原则和this关键字](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=90) | 同名参数与 this | 直接 · 注册 | this.username 表示当前对象的字段，等号右边的 username 是调用构造方法时传入的值。 | [User.java](../4-complete-code/src/com/itheima/bean/User.java) 9–13 |
| [91 · 构造方法](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=91) | 构造方法初始化新对象 | 直接 · 注册 | 注册时把新编号、用户名和密码交给 User 构造方法，初始化完成后才加入列表。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 91–93<br>[User.java](../4-complete-code/src/com/itheima/bean/User.java) 9–13 |
| [92 · 构造方法的注意事项](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=92) | 有参构造、默认构造和参数要求 | 直接 · 角色 | HeroCharacter 已声明有参构造。不能直接 new HeroCharacter()，需要提供名字和三项点数。 | [HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 7–12<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 48–53 |
| [93 · 面向对象小结](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=93) | 从建模到创建对象、调用方法 | 直接 · 角色 | 跟踪一局中创建玩家、创建对手、进入 fight 的顺序。技能资格判断留在玩家类中。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 17–25<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 14–21 |

### 对象与内存（94–96）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [94 · Java中对象的内存分配](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=94) | 对象分配与引用的生命周期 | 迁移 · 角色 | hero 在场次循环外创建，enemy 在循环内重新创建。用这两行画图解释为什么换敌人不会重置玩家。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 17–25<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 28–35 |
| [95 · 对象在方法中进行传递](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=95) | 对象引用按值传递，方法可修改对象 | 直接 · 回合 | 同一个敌人先后传给 fight、strongHit 和 strike。最后调用 takeDamage，外层读到的生命也随之变化。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 75–82<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 18–22<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–56 |
| [96 · this关键字的本质](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=96) | this 指向正在初始化或调用方法的对象 | 直接 · 角色 | 创建两个用户时，同一段 this.id 赋值会分别作用于两个对象。角色的生命也各自独立。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 11–16<br>[User.java](../4-complete-code/src/com/itheima/bean/User.java) 9–13 |

### static、final 与枚举（97–103）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [97 · static修饰成员变量](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=97) | static 类字段与实例字段 | 直接 · 角色 | POINTS 和 SKILL_COST 由类提供，所有玩家共用规则。每个角色的 hp 则独立变化。 | [HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 3–8<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 48–49 |
| [98 · static静态变量的内存图](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=98) | 静态数据与对象数据的归属 | 迁移 · 角色 | 画两名玩家时，各画一份生命值，点数规则只需标一份。静态常量不属于某一局的玩家。 | [HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 3–5<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 5–9 |
| [99 · static修饰成员方法（工具类）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=99) | 静态方法与类名调用 | 直接 · 角色 | 无需预先拥有敌人对象，就能调用 EnemyCharacter.randomOpponent 创建对手。这是静态工厂方法。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–36<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 19–22 |
| [100 · static关键字的注意事项](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=100) | 静态上下文与实例上下文 | 直接 · 角色 | 生成对手要传入随机数生成器和胜场。getSkill 读取当前敌人的 type，必须有具体对象。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–39 |
| [101 · final关键字](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=101) | final 限制重新赋值 | 直接 · 登录 | users 的引用不能改指向另一张表，仍然可以 add 新用户。技能消耗则是不可重新赋值的整数常量。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 9–16<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 91–93<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 4–5 |
| [102 · 枚举](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=102) | 枚举描述有限的备选项 | 直接 · 角色 | 把战士、刺客、坦克、法师列成 Type，每一项附带初始生命、攻击、防御和技能名。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 5–14 |
| [103 · 枚举的注意事项](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=103) | 枚举字段、构造、values 与分支 | 直接 · 角色 | values 获取候选类型，switch 按枚举分派技能。要新增一种敌人，除了填属性还要补全行动分支。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 12–22<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 33–36<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 51–62 |

### 继承、多态与抽象（104–124）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [104 · 什么是继承？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=104) | extends 继承与代码复用 | 直接 · 角色 | 玩家和敌人都属于 Character，因此不必分别实现生命、攻击、防御和血条。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 4–11<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 3–8<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 5–10 |
| [105 · 如何设计一个复杂的继承结构](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=105) | 提取共同父类、分配子类职责 | 直接 · 角色 | 共同的扣血和回复放在父类。玩家技能消耗和敌人随机行动规则在各自子类中实现。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 31–43<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 14–21<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 47–53 |
| [106 · 继承的特点](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=106) | 单继承与同级子类 | 直接 · 角色 | 两个子类都只直接继承 Character。敌人可以使用父类普攻，但不会因此获得玩家的强力一击。 | [HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 3–8<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 5–10<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 4–9 |
| [107 · 继承中成员变量的特点](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=107) | 继承层次中的字段访问 | 直接 · 角色 | hp 在父类中私有，子类用 getHp 取值。子类不再声明一份同名生命值。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 4–9<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 23–25<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 14–16 |
| [108 · 继承中成员方法的特点](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=108) | 继承已有方法与重写特定行为 | 直接 · 回合 | 双方复用 normalAttack。只有敌人根据防御姿态重写 reduceDamage，父类默认返回原伤害。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–64<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 42–45 |
| [109 · 继承中构造方法的特点](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=109) | super 调用父类构造方法 | 直接 · 角色 | 玩家把加点换算为属性，敌人把胜场换算为难度。两者都让父类完成基础字段赋值。 | [HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 7–12<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 28–31<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 11–17 |
| [110 · 带有继承结构的标准javabean类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=110) | 继承结构中的构造器和访问方法 | 迁移 · 角色 | 可对照课程中的 JavaBean 写法。本版通过有参构造和行为方法维护规则，没有为每个字段开放 setter。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 11–29<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 7–12 |
| [111 · 继承的作业](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=111) | 继承作业中的通用规则和差异化计算 | 迁移 · 回合 | 运费题让不同运输方式调整基础费用。在游戏中可对照坦克对基础伤害的特殊处理。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 42–45<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 59–61 |
| [112 · 子类到底能继承父类的哪些内容？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=112) | 构造器、私有字段和可访问的方法 | 直接 · 角色 | 子类通过 super 调用父类构造器，不能继承构造器。它可调用 takeDamage，但不能直接写父类私有 hp。 | [HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 7–21<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 11–16<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 35–37 |
| [113 · Java中的权限修饰符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=113) | public、protected、包访问、private | 直接 · 角色 | 界面可以调用公开的 levelUp。它内部调用受保护的 grow，ui 包里的界面不能直接改父类私有字段。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 5–11<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 35–45<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 30–35 |
| [114 · 什么是多态？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=114) | 父类形参接收子类对象、动态分派 | 直接 · 回合 | target 声明为 Character。传入敌人时，target.reduceDamage 会执行 EnemyCharacter 的重写版本。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–56<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 42–45 |
| [115 · 多态调用成员的特点和弊端以及解决方案](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=115) | 编译时能调用什么、运行时执行哪个实现 | 直接 · 回合 | 父类形参能调用 reduceDamage，不能直接调用玩家独有的 strongHit。本版通过具体类型参数调用专属技能，没有向下转型。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–60<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 42–45<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 18–22 |
| [116 · 多态的综合练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=116) | 用父类形参统一处理不同子类 | 迁移 · 回合 | 课程用不同交通工具练习多态。游戏让普攻接收 Character，玩家和敌人都能作为目标。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 63–65<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 47–52 |
| [117 · 抽象类和抽象方法](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=117) | 抽象类与抽象方法的区别 | 直接 · 角色 | Character 声明为 abstract，不能直接实例化。它的现有方法都有实现，抽象类可以不声明抽象方法。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 4–11<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 59–65 |
| [118 · 接口和接口中的成员？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=118) | 接口定义一组行为约定 | 未用 · 角色 | 游戏没有自定义技能接口。可尝试把各技能的调用约定抽成接口，比较和当前 switch 的差别。 | — |
| [119 · 接口和抽象类的综合案例](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=119) | 运动员与教练案例中的共性和额外能力 | 迁移 · 角色 | 角色的共性已经抽到 Character。现有敌方技能用枚举分支管理，没有把跨类型能力组合成接口。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 4–11<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 47–62 |
| [120 · 接口在JDK8和9的新特性](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=120) | 接口默认方法、静态方法和私有方法 | 未用 · 角色 | 项目没有自定义接口。randomOpponent 是类的静态方法，不能拿它当作接口静态方法的例子。 | — |
| [121 · 内部类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=121) | 类的嵌套与作用范围 | 迁移 · 角色 | Type 写在 EnemyCharacter 内，适合观察嵌套类型。成员枚举隐式为静态，不需要先创建一个敌人实例。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 5–14 |
| [122 · 成员内部类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=122) | 非静态成员内部类与外围实例 | 未用 · 角色 | 本版没有依附某个外部实例的成员内部类。嵌套的 Type 枚举与这种内部类不同。 | — |
| [123 · 静态内部类和匿名内部类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=123) | 静态嵌套类型、匿名内部类 | 迁移 · 角色 | Type 可通过外部类名访问，性质接近静态嵌套类。代码没有手写静态嵌套普通类或匿名内部类。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 5–22 |
| [124 · 匿名内部类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=124) | 匿名内部类的一次性实现 | 未用 · 登录 | 编号查重中的 user -> ... 是 Lambda 表达式。当前没有使用 new 接口名(){...} 这种匿名内部类写法。 | — |

### 字符串与集合（125–134）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [125 · API和API帮助文档](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=125) | 查 API 的参数、返回值和边界 | 迁移 · 登录 | 以 nextInt(bound) 为例，查清上界不包含在结果内，就能解释为何四个字母需要五个数字插入位置。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 98–105 |
| [126 · 字符串的概述](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=126) | String 保存文本、不可变字符串 | 直接 · 注册 | 账号和密码用 String 表示。trim 返回处理后的字符串，读取密码时保留原始输入。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 64–72<br>[User.java](../4-complete-code/src/com/itheima/bean/User.java) 4–7 |
| [127 · 字符串的比较、遍历和两个小练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=127) | 字符串相等、按下标取字符、登录校验 | 直接 · 登录 | 用户名用 equals 精确比较，验证码用 equalsIgnoreCase 忽略大小写。charAt 取候选字母。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 45–49<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 98–105<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 123–131 |
| [128 · 字符串的截取、替换和其他常见方法](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=128) | 字符串处理、判空与格式校验 | 直接 · 注册 | 本版直接用 trim、isEmpty 和 matches 检查输入。没有用 substring 或 replace 来截取、替换用户名。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 66–74<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 78–84 |
| [129 · StringBuilder](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=129) | StringBuilder 的追加、插入与转为字符串 | 直接 · 登录 | 先 append 四个随机字母，再把一个数字 insert 到五个位置之一，最后 toString 得到五位验证码。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 98–106 |
| [130 · 字符串的四个算法小练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=130) | 反转、字符扫描、截取和随机打乱 | 迁移 · 登录 | 验证码也涉及字符下标和随机位置。这里插入数字，没有像打乱字符串练习那样交换已有字符。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 98–105 |
| [131 · 算法练习-字符串计算（难）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=131) | 长整数字符串逐位相加与进位 | 未用 · 角色 | 加点输入只需转成范围很小的 int。超长数字会被判为非法输入，不用模拟大整数加法。 | — |
| [132 · 字符串的作业](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=132) | 字符串作业中的单词长度、字符处理与转换 | 迁移 · 注册 | 可借逐个判断字符的思路重写用户名校验。当前通过正则约束字母、数字和长度，没有实现单词统计。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 69–72<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 81–87 |
| [133 · ArrayList集合](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=133) | ArrayList 的泛型、创建与添加 | 直接 · 注册 | 用 ArrayList<User> 保存对象。启动时加入演示用户，注册通过后再 add 一个用户，关闭程序后数据清空。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 9–16<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 91–94 |
| [134 · ArrayList练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=134) | 遍历对象集合、按字段查找 | 直接 · 登录 | 课堂按编号找学生，本版按用户名找 User。找到后直接返回对象，未找到则返回 null。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 45–51<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 112–116 |

### 文字格斗项目（135–145）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [135 · 项目介绍和主页面搭建](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=135) | 项目入口、循环菜单和功能分发 | 直接 · 启动 | 从 main 进入 Login.start。登录成功才启动战斗，选择注册完成后会回到菜单。 | [App.java](../4-complete-code/src/com/itheima/App.java) 8–12<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 19–42 |
| [136 · 用户类和注册的业务](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=136) | 用户建模、校验、查重、保存 | 直接 · 注册 | 用户名 3～16 位且不能纯数字，密码 3～8 位且兼有字母和数字。两次输入一致才生成编号并保存。 | [User.java](../4-complete-code/src/com/itheima/bean/User.java) 3–13<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 54–61<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 63–95 |
| [137 · 验证码和登录业务的完整实现](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=137) | 随机验证码、身份校验、失败锁定 | 直接 · 登录 | 验证码错误只刷新验证码。通过验证后才检查密码，连续输错三次锁定该账号，成功后重置机会。 | [Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 98–106<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 118–138<br>[User.java](../4-complete-code/src/com/itheima/bean/User.java) 27–41 |
| [138 · 准备工作（编写游戏角色的继承结构）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=138) | 父类共性与两种子类的初始化 | 直接 · 角色 | 先看角色共有的名字、生命和攻防，再比较玩家按点数构造、敌人按类型与胜场构造。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 4–17<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 3–12<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 25–31 |
| [139 · 准备工作（创建敌我双方的角色）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=139) | 创建玩家和对手、管理对象生命周期 | 直接 · 角色 | 本局只调用一次 createHero。每场根据随机类型和已有胜场重新创建对手，避免沿用上一场的残血。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 17–25<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 44–54<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 28–36 |
| [140 · 战斗前（增强属性，选择敌人，打印血条）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=140) | 难度成长、随机选敌与血条展示 | 直接 · 角色 | 第 4 场已有 3 胜，敌人比基础值多 30 生命、9 攻击、6 防御。每回合按当前生命比例打印 20 格血条。 | [EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 28–36<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 67–71<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 75–81 |
| [141 · 战斗中（我方回合）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=141) | 玩家行动、技能消耗与伤害结算 | 直接 · 回合 | 先判断技能能否使用。强力一击扣 10 HP 后按 180% 攻击计算。生命吸取扣 10 HP 后随机恢复 0～20 HP。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 95–116<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 14–28<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–56 |
| [142 · 战斗中（敌方回合）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=142) | 敌方行动、枚举技能和临时状态 | 直接 · 回合 | 敌人存活才行动，随机选择普攻或技能。战士猛击，刺客连击，坦克防御，法师放火球。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 81–91<br>[EnemyCharacter.java](../4-complete-code/src/com/itheima/bean/EnemyCharacter.java) 42–62<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–56 |
| [143 · 战斗结算（恢复血量，增加属性，是否继续）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=143) | 胜场累计、回血、每三胜成长、继续挑战 | 直接 · 结算 | 胜利随机回复 20～40 点且不超过上限。每三胜增加生命上限 30、攻击 5、防御 3，提高上限不等于回满。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 26–39<br>[HeroCharacter.java](../4-complete-code/src/com/itheima/bean/HeroCharacter.java) 30–36<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 119–127 |
| [144 · 游戏最终结算](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=144) | 战败与主动结束汇合、输出总胜场 | 直接 · 结算 | 战败用 break，主动结束让 continueGame 返回 false。两条路径共用胜场输出，本版结算后回到主菜单。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 25–29<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 38–42<br>[Login.java](../4-complete-code/src/com/itheima/ui/Login.java) 28–36 |
| [145 · 阶段项目的作业](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=145) | 忘记密码、蓝条、战败嘲讽、道具系统 | 未用 · 扩展 | 四项都是课后扩展，本版未实现。可从 User 的账号信息、玩家技能消耗、战败分支和行动菜单四处分别入手。 | — |

### 常用工具类（146–149）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [146 · Math类和两道算法题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=146) | Math 取整、极值、开方、幂和算法题 | 直接 · 回合 | 游戏用 max 防止负血、保证最低伤害，用 min 限制回血。判断质数和自幂数两道题未用于战斗。 | [Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 35–42<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 52–54 |
| [147 · System类和Object类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=147) | System、Object、toString 与 equals | 直接 · 角色 | System.in/out 负责交互，打印角色会调用重写的 toString。账号比较用 String.equals，角色类未重写 equals。 | [App.java](../4-complete-code/src/com/itheima/App.java) 9–14<br>[Character.java](../4-complete-code/src/com/itheima/bean/Character.java) 73–76<br>[FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 21–24 |
| [148 · 包装类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=148) | 包装类、装箱拆箱、缓存与字符串转整数 | 直接 · 角色 | readPoints 用 Integer.parseInt 解析输入，非整数或超范围时捕获异常。这里返回 int，不依赖 Integer 缓存。 | [FightingGame.java](../4-complete-code/src/com/itheima/ui/FightingGame.java) 56–66 |
| [149 · BigInteger和BigDecimal](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=149) | BigInteger 大整数、BigDecimal 精确十进制与舍入 | 未用 · 扩展 | 目前生命、攻击和胜场都是 int。若增加按元标价的道具商店，可练习 BigDecimal。超大累计数值可考虑 BigInteger。 | — |

[返回目录](#toc)
