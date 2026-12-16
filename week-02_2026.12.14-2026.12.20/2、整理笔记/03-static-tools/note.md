---
id: W02-C08
title: "静态字段、工具类与状态共享"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/03-static-tools/raw.md
---

# 静态字段、工具类与状态共享

[本周目录](../README.md) · [原稿 P0315～P0509](../../1、自己笔记/03-static-tools/raw.md) · [课程第 97–100 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=97)

## 本章要解决的问题

换一位老师，两名学生为什么都显示了新名字？

## 核心概念

原稿里学生姓名各自独立，teacherName 却属于 Student 类。两个实例读的是同一份类变量（static field）。Student.teacherName 比用某个学生引用来访问更能表达共享含义。

实例方法有接收对象，可以读取该对象的字段。静态方法没有当前实例，仍然能通过参数访问某个对象。工具方法适合只依赖参数的操作，例如数组求最大值。空数组没有最大值，需要先决定如何报告。

只提供静态方法的工具类可以用私有构造器阻止误建实例。项目的 EnemyCharacter.randomOpponent(random, wins) 则是静态工厂方法，它返回新对手，每场都有独立的生命值。

## 示例与实践

[原始练习](../../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) · [AI 补充完整源码](../../4、完整代码/examples/40-Shared/Shared.java) · [全部例程](../../4、完整代码/README.md)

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

在当前源码目录运行 `java Shared.java`，Java 21 实测结果如下。

```text
小林 王老师
小明 王老师
-3
```

## 常见误区与纠正

P323～326 的“静态区”和“直到程序结束”是过度简化。按类理解共享即可，类也可能卸载。P505 的“静态只能调用静态”漏了“没有显式实例时”这个前提。

## 我的理解与未解决问题

原稿见 [P0315 起](../../1、自己笔记/03-static-tools/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

把每个角色的 hp 改成 static 会怎样？

参考答案　角色将共用生命值。一个受伤，另一个读到的生命也会变。POINTS 这种统一规则才适合共用。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)
