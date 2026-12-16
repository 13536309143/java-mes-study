---
id: W02-C09
title: "final 与枚举的使用边界"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/04-final-enum/raw.md
---

# final 与枚举的使用边界

[本周目录](../README.md) · [原稿 P0510～P0706](../../1、自己笔记/04-final-enum/raw.md) · [课程第 101–103 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=101)

## 本章要解决的问题

哪些值可以修改，哪些选项应该在定义时就列全？

## 核心概念

final 变量在完成赋值后不能重新赋值。局部变量可以稍后赋值，但每条读它的路径上都必须先明确赋值。final 引用限制重新指向，数组元素仍能改变。final 方法禁止重写，final 类禁止派生子类。

枚举（enum）用命名实例表示有限集合。原稿的季节与订单状态、项目的敌人类型都适合这种表示。常量列表先于字段和方法。后面还有成员时用分号隔开。枚举构造器只能是私有的，省略访问修饰符也可以。

values() 按声明顺序给出常量数组。valueOf 按常量名精确匹配，和自定义中文描述无关。枚举能实现接口，不能另写 extends 继承普通类。switch 可按枚举常量分支。

## 示例与实践

[原始练习](../../3、练习代码/learn/src/test3/Season.java) · [AI 补充完整源码](../../4、完整代码/examples/41-Seasons/Seasons.java) · [全部例程](../../4、完整代码/README.md)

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

在当前源码目录运行 `java Seasons.java`，Java 21 实测结果如下。

```text
8
true
春
夏
秋
冬
```

## 常见误区与纠正

P623～631 的“第一行”指声明次序。枚举常量是枚举实例，能作 case 标签。Java 语言所称的常量变量限于以常量表达式初始化的 final 基本类型或 String，不能把两者混同。

## 我的理解与未解决问题

原稿见 [P0510 起](../../1、自己笔记/04-final-enum/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

把 SPRING 换成“春天”会怎样？

参考答案　这里的 valueOf 会抛 IllegalArgumentException。原练习的 getName() 才会返回中文名称。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html)
