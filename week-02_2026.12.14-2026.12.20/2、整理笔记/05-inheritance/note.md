---
id: W02-C10
title: "继承、重写与构造顺序"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/05-inheritance/raw.md
---

# 继承、重写与构造顺序

[本周目录](../README.md) · [原稿 P0707～P0869](../../1、自己笔记/05-inheritance/raw.md) · [课程第 104–111 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=104)

## 本章要解决的问题

Student 为什么可以直接 eat，却要把 name 交给 Person 初始化？

## 核心概念

原稿把学生和其他人员共有的姓名、年龄与行为提到 Person。继承（inheritance）适合表达“学生是一种人”。一个类只有一个直接父类，可以多层继承。Student 自己再定义 school 和 study。

构造器不会被继承。执行 new Student 时，先沿构造调用链完成父类部分的初始化，再完成本类的实例初始化和构造器剩余语句。父类的私有字段由父类负责维护。子类可通过公开的 getName() 读取。

在普通子类构造器中，没有显式 this(...) 或 super(...) 时会隐含 super()。如果找不到可访问的无参父类构造，就要显式选择可用构造。super.show() 选择父类实现，@Override 让编译器检查重写意图。

## 示例与实践

[原始练习](../../3、练习代码/learn/src/test4/Student.java) · [AI 补充完整源码](../../4、完整代码/examples/42-Parents/Parents.java) · [全部例程](../../4、完整代码/README.md)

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

在当前源码目录运行 `java Parents.java`，Java 21 实测结果如下。

```text
父类初始化
子类初始化
小林同学
```

## 常见误区与纠正

P810 的“父类只有有参构造，子类会报错”缺少条件。上面的 Student 可以编译，因为显式传了 n。P855 所说框架是否需要无参构造，取决于实例化方式。

## 我的理解与未解决问题

原稿见 [P0707 起](../../1、自己笔记/05-inheritance/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

删掉上例的 super(n) 会怎样？

参考答案　编译器尝试调用 Person()，该构造不存在。实际 test4.Person 有空参构造，因此两个例子要分开判断。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)
