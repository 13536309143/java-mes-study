---
id: W02-C12
title: "多态、字段隐藏与安全转型"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/07-polymorphism/raw.md
---

# 多态、字段隐藏与安全转型

[本周目录](../README.md) · [原稿 P1131～P1570](../../1、自己笔记/07-polymorphism/raw.md) · [课程第 114–116 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=114)

## 本章要解决的问题

为什么先打印“动物”，随后却是“小狗在吃狗粮”？

## 核心概念

原练习声明 Animal a = new Dog()。编译器先按 Animal 检查可访问成员，并决定字段或重载签名。运行时对可重写的实例方法按实际对象选择实现，这就是动态分派（dynamic dispatch）。

字段按表达式的编译期类型选取。Dog 和 Animal 各有一个 name，两个值可同时存在。子类没重写的方法可继续使用父类实现。多态引用本身不要求子类一定重写方法，重写让差异更显眼。

StudentManager.register(Person person) 接收三种用户，调用同一行 person.work()，分别执行学生、教师、管理员的实现。若只想给学生交作业，先用 instanceof 检查类型。

## 示例与实践

[原始练习](../../3、练习代码/packages/src/com/itheima/test2/Test.java) · [AI 补充完整源码](../../4、完整代码/examples/44-Dispatch/Dispatch.java) · [全部例程](../../4、完整代码/README.md)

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

在当前源码目录运行 `java Dispatch.java`，Java 21 实测结果如下。

```text
动物
小狗在吃狗粮
小黑
汪汪
```

## 常见误区与纠正

P1139～1144 还可写接口类型引用。向下转型没有把父类对象变成子类对象，只是检查并改变表达式的静态类型。不兼容的强转可能抛 ClassCastException。null 做 instanceof 测试为 false。

## 我的理解与未解决问题

原稿见 [P1131 起](../../1、自己笔记/07-polymorphism/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

让 a 指向真正的 Animal，哪几行发生变化？

参考答案　字段仍来自 Animal，eat 执行父类实现，if 块被跳过。直接写 a.bark() 始终不能通过编译。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [JLS 第 5 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html)
