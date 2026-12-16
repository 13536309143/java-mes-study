---
id: W02-C19
title: "ArrayList、泛型和删除重载"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/14-array-list/raw.md
---

# ArrayList、泛型和删除重载

[本周目录](../README.md) · [原稿 P2790～P2928](../../1、自己笔记/14-array-list/raw.md) · [课程第 133–134 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=133)

## 本章要解决的问题

在装着整数的列表中，remove(1) 究竟删除了什么？

## 核心概念

数组创建后长度固定。ArrayList 按需要扩容，size() 返回元素个数。add(e) 追加，add(i,e) 插入时允许 i 等于 size。get(i)、set(i,e) 和按索引删除都要求 0 ≤ i < size。set 返回旧值。

remove(int) 删除索引并返回原元素，remove(Object) 删除第一个相等元素并返回布尔值。查找可用 contains 或 indexOf。连续删除会移动后续元素，倒序遍历或 removeIf 能避免跳过相邻匹配项。

ArrayList<Person> 既能放 Student 也能放 Teacher，读取时按 Person 使用。原始类型会丢失泛型检查。subList 是视图，通过它修改会反映到原列表。需要独立列表时显式复制，元素引用仍可能共享。

## 示例与实践

[原始练习](../../3、练习代码/packages/src/com/itheima/test1/StudentManager.java) · [AI 补充完整源码](../../4、完整代码/examples/54-ListOps/ListOps.java) · [全部例程](../../4、完整代码/README.md)

```java
import java.util.*;

public class ListOps {
    public static void main(String[] args) {
        var xs = new ArrayList<>(List.of(1, 2, 1));
        System.out.println(xs.remove(1));
        System.out.println(xs.remove(Integer.valueOf(1)));
        System.out.println(xs);
        xs.add(3);
        xs.add(1, 2);
        System.out.println(xs.set(0, 9));
        System.out.println(xs.get(0) + " " + xs.size());
        xs.subList(1, 3).clear();
        System.out.println(xs);
    }
}
```

在当前源码目录运行 `java ListOps.java`，Java 21 实测结果如下。

```text
2
true
[1]
1
9 3
[9]
```

延伸练习　[StudentList](../../4、完整代码/examples/55-StudentList/StudentList.java)
## 常见误区与纠正

P2861 的 1.5 倍扩容不能作为通用保证。P2880 的链表中间插入还要算查找位置的成本。P2895 中普通类不会自动生成有业务含义的 toString，record 有专门的生成规则。

## 我的理解与未解决问题

原稿见 [P2790 起](../../1、自己笔记/14-array-list/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

原列表 [1,2,1] 先按下标删 1，再按值删 1，结果是什么？

参考答案　第一次删 2，第二次只删第一个 1，此时剩 [1]。接着插入 2、3 并替换首项，清除子视图后只剩 [9]。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[ArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html) · [LinkedList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/LinkedList.html)
