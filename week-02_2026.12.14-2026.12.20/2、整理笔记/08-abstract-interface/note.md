---
id: W02-C13
title: "抽象类与接口的分工"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/08-abstract-interface/raw.md
---

# 抽象类与接口的分工

[本周目录](../README.md) · [原稿 P1571～P1763](../../1、自己笔记/08-abstract-interface/raw.md) · [课程第 117–120 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=117)

## 本章要解决的问题

类都要工作，但工作内容不同，父类要把方法写到哪一步？

## 核心概念

抽象类（abstract class）可以保存实例状态、有构造器、提供具体方法，也可以声明没有方法体的抽象方法。它不能直接实例化。具体子类必须拥有所有抽象方法的实现，已有继承实现也可以满足要求。

接口（interface）描述能力。一个类能实现多个接口，接口也能扩展多个接口。接口字段隐含 public static final。接口没有实例构造器。没有方法体的普通接口方法隐含 public abstract，实现时不能降低可见性。

Java 8 引入接口默认方法和静态方法，Java 9 允许私有辅助方法。默认方法可为实现类提供行为，接口静态方法用接口名调用。两个无关接口提供相同签名的冲突默认方法时，类需要明确解决冲突。

## 示例与实践

[原始练习](../../3、练习代码/packages/src/com/itheima/test1/Person.java) · [AI 补充完整源码](../../4、完整代码/examples/45-Contract/Contract.java) · [全部例程](../../4、完整代码/README.md)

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

在当前源码目录运行 `java Contract.java`，Java 21 实测结果如下。

```text
吃虫
准备
蛙泳
遵守规则
```

## 常见误区与纠正

P1732 和 P1735 是等价写法，同一接口里只能保留一条。P1750 只适合描述抽象方法。项目 Character 是抽象类，虽然它没声明抽象方法，这依然合法。

## 我的理解与未解决问题

原稿见 [P1571 起](../../1、自己笔记/08-abstract-interface/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

给不同继承树里的类添加游泳能力，哪种形式更合适？

参考答案　用 Swim 接口共享能力约定。若要共享姓名和初始化逻辑，可像 Person 那样用抽象父类。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [JLS 第 9 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html)
