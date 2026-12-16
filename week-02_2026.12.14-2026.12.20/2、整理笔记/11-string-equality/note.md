---
id: W02-C16
title: "String 的创建、比较与遍历"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/11-string-equality/raw.md
---

# String 的创建、比较与遍历

[本周目录](../README.md) · [原稿 P2046～P2187](../../1、自己笔记/11-string-equality/raw.md) · [课程第 126–127 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=126)

## 本章要解决的问题

屏幕都显示 abc，为什么有时比较会得到 false？

## 核心概念

双引号字面量可以复用同一实例。new String("abc") 显式创建新对象。== 对引用比较身份，equals 按字符串内容比较，equalsIgnoreCase 适合题目允许忽略大小写的字段。空串 "" 可以调用方法，null 不可以。

无参构造得到空串。可以从 char[] 构造文本，或从字节数组按字符集解码。new String(bytes) 使用默认字符集，字节 97～101 在 UTF-8 下恰好得到 abcde。与文件交互时可明确使用 StandardCharsets.UTF_8。

length 和 charAt 以 UTF-16 码元为单位。统计 ASCII 字母数字时可逐个扫描。要按 Unicode 码点遍历可用 codePoints()。登录练习中用户名精确比较，验证码忽略大小写，密码不要擅自改写。

## 示例与实践

[原始练习](../../4、完整代码/src/com/itheima/ui/Login.java) · [AI 补充完整源码](../../4、完整代码/examples/48-Strings/Strings.java) · [全部例程](../../4、完整代码/README.md)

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

在当前源码目录运行 `java Strings.java`，Java 21 实测结果如下。

```text
false
true
abc
abc
2 1
2
```

## 常见误区与纠正

P2115 的“有变量就必用 StringBuilder”过于绝对。常量变量可参与常量折叠，运行期拼接的具体实现也不固定。对可能为 null 的输入，可用已知非空字面量调用 equals。

## 我的理解与未解决问题

原稿见 [P2046 起](../../1、自己笔记/11-string-equality/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

一个表情 😀 的 length 是多少？

参考答案　2。它由一对代理码元表示。codePointCount(0, length()) 得到 1。一个视觉字符还可能含多个码点。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[String](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)
