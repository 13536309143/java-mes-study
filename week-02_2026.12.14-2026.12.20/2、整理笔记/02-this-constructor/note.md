---
id: W02-C07
title: "this、构造方法与对象引用"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/02-this-constructor/raw.md
---

# this、构造方法与对象引用

[本周目录](../README.md) · [原稿 P0144～P0314](../../1、自己笔记/02-this-constructor/raw.md) · [课程第 90–96 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=90)

## 本章要解决的问题

同样写 age，什么时候改到了对象，什么时候只改了形参？

## 核心概念

原稿的局部变量 age 为 10，未赋值的 int 实例字段为 0。局部同名变量遮蔽字段。this 是当前对象的引用，this.age 选中字段。age = age 只把形参赋给自身，原字段可能已经有值。

构造方法（constructor）与类同名且没有返回类型。new 选择匹配的构造方法。Java 21 中可以在首条语句写 this(...) 委托本类其他构造，或 super(...) 调父类构造。this.show() 才是普通实例方法调用。

接上周的数组实验。调用方法时复制的是引用的值。两个变量能指向同一个 Student，借一个引用改年龄，另一个也能看见。把形参改指向新对象，调用者的变量仍指向原对象。

## 示例与实践

[原始练习](../../3、练习代码/learn/src/test2/Test.java) · [AI 补充完整源码](../../4、完整代码/examples/39-Constructor/Constructor.java) · [全部例程](../../4、完整代码/README.md)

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

在当前源码目录运行 `java Constructor.java`，Java 21 实测结果如下。

```text
19
0
```

## 常见误区与纠正

P313 的无参和全参是练习约定。普通类没有声明任何构造器时才隐式提供默认构造器。只提供带参构造可以要求创建时就给出必要数据。链式 setter 还要返回 this。

## 我的理解与未解决问题

原稿见 [P0144 起](../../1、自己笔记/02-this-constructor/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

对 new Student(18) 调 change，调用方随后读到多少？

参考答案　19。先改了共享对象，再只改了局部形参。若删除显式无参构造，main 中的 new Student() 将无法编译。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)
