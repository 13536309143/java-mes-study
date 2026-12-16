---
id: W02-C22
title: "数组复制、计时与对象相等"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/17-system-object/raw.md
---

# 数组复制、计时与对象相等

[本周目录](../README.md) · [原稿 P2998～P3067](../../1、自己笔记/17-system-object/raw.md) · [课程第 147 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=147)

## 本章要解决的问题

打印对象时为什么能看到角色属性？复制数组后为什么还会互相影响？

## 核心概念

System.arraycopy(src, from, dst, to, count) 的最后一项是数量。对基本类型复制值，对引用数组复制引用值。修改副本里的共享对象会影响原数组看到的内容，替换副本槽位则不会。

currentTimeMillis 适合记录时间戳。测量同一进程里的耗时更适合用 nanoTime 的差值。打印一万行的时间包括控制台输出。System.exit 会结束虚拟机，退出一个菜单通常用 return 即可。

Object 是类层次的根。默认 equals 按身份，toString 默认形如类名、@ 与哈希值的十六进制表示。项目 Character 重写了 toString，没重写 equals。按业务值重写 equals 时必须保证相等对象的 hashCode 一致。

## 示例与实践

[原始练习](../../4、完整代码/src/com/itheima/bean/Character.java) · [AI 补充完整源码](../../4、完整代码/examples/58-CopyObject/CopyObject.java) · [全部例程](../../4、完整代码/README.md)

```java
public class CopyObject {
    public static void main(String[] args) {
        long start = System.nanoTime();
        StringBuilder[] a = {new StringBuilder("A")};
        StringBuilder[] b = new StringBuilder[1];
        System.arraycopy(a, 0, b, 0, 1);
        b[0].append("B");
        b[0] = new StringBuilder("C");
        System.out.println(a[0]);
        Item x = new Item(7), y = new Item(7);
        System.out.println(x);
        System.out.println(x == y);
        System.out.println(x.equals(y) && x.hashCode() == y.hashCode());
        System.out.println(System.nanoTime() - start >= 0);
    }

    static final class Item {
        final int id;
        Item(int id) { this.id = id; }
        @Override public String toString() { return "编号 " + id; }
        @Override public boolean equals(Object o) {
            return o instanceof Item that && id == that.id;
        }
        @Override public int hashCode() { return Integer.hashCode(id); }
    }
}
```

在当前源码目录运行 `java CopyObject.java`，Java 21 实测结果如下。

```text
AB
编号 7
false
true
true
```

## 常见误区与纠正

P3040 的后缀不能当作真实内存地址。两个对象哈希值相同也不保证 equals 为真。对象数组的复制没有自动创建新对象。

## 我的理解与未解决问题

原稿见 [P2998 起](../../1、自己笔记/17-system-object/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

再执行 b[0] = new StringBuilder("C")，a[0] 呢？

参考答案　仍是 AB。前一次 append 改了共享对象，这一次只改 b 中保存的引用。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[System](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/System.html) · [Object](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html)
