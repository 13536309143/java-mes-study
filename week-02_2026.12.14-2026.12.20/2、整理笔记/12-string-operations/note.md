---
id: W02-C17
title: "查找、截取、替换与清理文本"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/12-string-operations/raw.md
---

# 查找、截取、替换与清理文本

[本周目录](../README.md) · [原稿 P2188～P2558](../../1、自己笔记/12-string-operations/raw.md) · [课程第 128 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=128)

## 本章要解决的问题

如何只保留首字或最后四位，同时避免下标越界？

## 核心概念

substring(begin,end) 左闭右开，长度为 end − begin，要求 0 ≤ begin ≤ end ≤ length。单参数版本取到末尾。abcdefg 从 1 取到 5 得到 bcde。遮盖姓名时先排除空串，表情开头可用 offsetByCodePoints 找边界。

contains 判断是否包含一段文本，startsWith 和 endsWith 判断前后缀。indexOf、lastIndexOf 找不到返回 −1，起点命中是 0。replace 按字面替换，replaceAll 和 matches 使用正则。matches 要匹配整串。

trim 仅去掉两端不大于 U+0020 的码元，strip 按 Character.isWhitespace 处理，能去掉全角空格。toUpperCase 和 toLowerCase 的结果可能受语言区域影响。处理固定格式代码可选 Locale.ROOT。

## 示例与实践

[原始练习](../../4、完整代码/src/com/itheima/ui/Login.java) · [AI 补充完整源码](../../4、完整代码/examples/49-TextTools/TextTools.java) · [全部例程](../../4、完整代码/README.md)

```java
import java.util.*;

public class TextTools {
    public static void main(String[] args) {
        String s = "　A-007　";
        String clean = s.strip().replace("-", "");
        System.out.println(clean.substring(1));
        System.out.println(clean.indexOf("A"));
        System.out.println(clean.matches("A[0-9]{3}"));
        System.out.println(clean.startsWith("A") && clean.endsWith("07"));
        System.out.println(clean.contains("00"));
        System.out.println(clean.toLowerCase(Locale.ROOT));
        System.out.println(clean.replaceAll("[0-9]", "*"));
    }
}
```

在当前源码目录运行 `java TextTools.java`，Java 21 实测结果如下。

```text
007
0
true
true
true
a007
A***
```

## 常见误区与纠正

P2553 的“全部返回新对象”不准确。String 的内容不变，方法在无变化时可以返回原引用。replace(" ", "") 只去普通空格。所有需要保留的转换结果都应接住。

## 我的理解与未解决问题

原稿见 [P2188 起](../../1、自己笔记/12-string-operations/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

文件名 .env 的最后一个点在 0，是否一定有扩展名？

参考答案　不一定。可先约定“点不在首尾”，再判断 pos > 0 且 pos < length − 1。规则取决于需求。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[String](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)
