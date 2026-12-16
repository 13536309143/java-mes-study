---
id: W02-C06
title: "封装与数据校验"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/01-encapsulation/raw.md
---

# 封装与数据校验

[本周目录](../README.md) · [原稿 P0001～P0143](../../1、自己笔记/01-encapsulation/raw.md) · [课程第 88–89 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=88)

## 本章要解决的问题

把年龄设成 private，为什么还可能出现负数？

## 核心概念

原稿用 Dog 的年龄说明封装（encapsulation）。示例先设为 2，再传入 −200。校验失败时保留 2，这条推理正确。学生练习则用同一个对象记录几次变化，体重依次是 60、70、67、67 千克。

private 限制谁能直接访问字段。真正决定“允许写入什么”的是构造方法和修改方法。test1.Student 的 setAge 直接赋值，全参构造也直接赋值，两个入口都可能写进负数。可以把规则集中在同一处，并明确失败时保留旧值还是抛出异常。

学生练习里 getWeight 读值、加 10、setWeight 写回是可行做法。若多处都要调整体重，也可以由对象自己提供 changeWeight 方法。只读属性可以只提供查询方法。

## 示例与实践

[原始练习](../../3、练习代码/learn/src/test1/Test.java) · [AI 补充完整源码](../../4、完整代码/examples/38-Encapsulation/Encapsulation.java) · [全部例程](../../4、完整代码/README.md)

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

在当前源码目录运行 `java Encapsulation.java`，Java 21 实测结果如下。

```text
false
2
```

## 常见误区与纠正

P41 的 d.name 不能和上面的 private name 直接组合使用。外部测试类应写 d.setName("小白")。0～30 是这道练习的约定。学生程序还没有输出题目中的学校。

## 我的理解与未解决问题

原稿见 [P0001 起](../../1、自己笔记/01-encapsulation/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

年龄原来是 2，依次传 30 和 31，最终是多少？

参考答案　30。第一次成功，第二次返回 false。再试 0 与 −1，确认下边界。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)
