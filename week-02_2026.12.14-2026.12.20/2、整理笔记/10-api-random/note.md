---
id: W02-C15
title: "读 API、导包与随机数的范围"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/10-api-random/raw.md
---

# 读 API、导包与随机数的范围

[本周目录](../README.md) · [原稿 P1995～P2045](../../1、自己笔记/10-api-random/raw.md) · [课程第 125 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=125)

## 本章要解决的问题

怎样从方法签名推出随机数能取到的最小值和最大边界？

## 核心概念

先查类所在的包、方法是否静态，再看参数、返回值和异常。java.lang 中的公开类型由编译单元隐式导入。同包类型通常可直接使用。其他包可以 import，也可以写全限定名。通配符不会递归导入子包。

Random.nextInt(10) 给出 0～9 的整数，加 1 得到 1～10。nextDouble() 范围是 [0,1)，nextDouble(1.5,2.7) 范围是 [1.5,2.7)。双参数调用要求有限的下界严格小于上界。

长度为 4 的字符串有 4 个字符位置和 5 个插入空隙。取字符时上界传 4，插入数字时传 5。固定种子方便重复观察；验证范围应检查边界条件，不能靠一次输出猜测。

## 示例与实践

[原始练习](../../3、练习代码/learn/src/test1.java) · [AI 补充完整源码](../../4、完整代码/examples/47-Range/Range.java) · [全部例程](../../4、完整代码/README.md)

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

在当前源码目录运行 `java Range.java`，Java 21 实测结果如下。

```text
true
4ABCD
```

## 常见误区与纠正

P2039 和 test1.java 第三行注释写了 [0,10)，实际调用给了 1.5 和 2.7。P1998 的隐式导入发生在编译环节，包名相同还需要区分类型是否可见。

## 我的理解与未解决问题

原稿见 [P1995 起](../../1、自己笔记/10-api-random/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

随机挑最后一个字母，能把 length() 当作字符下标吗？

参考答案　不能。末尾下标是 length() − 1。若用 insert 在末尾追加，才允许等于 length()。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[RandomGenerator](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/random/RandomGenerator.html)
