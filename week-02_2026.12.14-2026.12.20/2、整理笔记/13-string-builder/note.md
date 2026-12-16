---
id: W02-C18
title: "StringBuilder 与字符算法"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/13-string-builder/raw.md
---

# StringBuilder 与字符算法

[本周目录](../README.md) · [原稿 P2559～P2789](../../1、自己笔记/13-string-builder/raw.md) · [课程第 129–132 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=129)

## 本章要解决的问题

反转字符串后，怎样保留反转前的内容？

## 核心概念

StringBuilder 是可变字符序列。append 追加，insert 插入，delete 和 replace 操作左闭右开区间，setCharAt 修改一位。reverse 原地反转并返回自身。需要保留旧内容时先调用 toString 得到 String 快照。

length 是已有内容的长度，capacity 是当前容量。反复追加时可复用同一个容器。少量固定拼接用加号也清楚。StringBuffer 提供同步方法，多步操作是否需要整体同步还要另行判断。

判断回文时保留原串再比较反转结果。第 131 集的长整数加法可同样利用反转，先从个位逐位相加，把每位结果追加到容器，最后反转。这个算法是补充练习，原稿未给出完整题解。

## 示例与实践

[原始练习](../../4、完整代码/src/com/itheima/ui/Login.java) · [AI 补充完整源码](../../4、完整代码/examples/50-Builder/Builder.java) · [全部例程](../../4、完整代码/README.md)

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

在当前源码目录运行 `java Builder.java`，Java 21 实测结果如下。

```text
true
abc / cba
ABC
true
ABCnull
```

延伸练习　[Palindrome](../../4、完整代码/examples/51-Palindrome/Palindrome.java) · [AddStrings](../../4、完整代码/examples/52-AddStrings/AddStrings.java) · [LastWord](../../4、完整代码/examples/53-LastWord/LastWord.java)
## 常见误区与纠正

P2700 的 append(null) 不能直接编译，因为存在多个可匹配的重载。append((String) null) 会追加文本 null。显式传入空 char[] 引用则可能抛空指针异常。

## 我的理解与未解决问题

原稿见 [P2559 起](../../1、自己笔记/13-string-builder/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

要在 abc 中间插入 X，再恢复原串，怎样选边界？

参考答案　insert(1, "X") 得 aXbc，再 delete(1, 2) 恢复 abc。末尾插入时下标可等于长度。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[StringBuilder](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/StringBuilder.html)
