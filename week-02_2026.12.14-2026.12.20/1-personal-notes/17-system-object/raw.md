---
id: W02-C22-RAW
title: "数组复制、计时与对象相等"
status: 已有记录
---

# 数组复制、计时与对象相等 · 原文

[12.14.docx](../12.14.docx)　P2998～P3067 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch17)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P2998 | System 和 Object 类
P2999 | 这集非常重要，尤其是 Object 类，后面学习集合时经常用到。
P3000 | 1. System 类
P3001 | 主要讲了三个方法。
P3002 | 方法
P3003 | 作用
P3004 | System.exit(0)
P3005 | 结束程序
P3006 | System.currentTimeMillis()
P3007 | 获取当前时间戳，单位为毫秒
P3008 | System.arraycopy()
P3009 | 数组复制
P3010 | 例如测试一段代码的运行时间。
P3011 | long start = System.currentTimeMillis();
P3013 | for (int i = 0; i < 10000; i++) {
P3014 |     System.out.println(i);
P3015 | }
P3017 | long end = System.currentTimeMillis();
P3019 | System.out.println("耗时：" + (end - start) + "毫秒");
P3021 | 2. Object 类
P3022 | Object 是 Java 中所有类的顶级父类。
P3023 | 即使你写了一个没有显式继承其他类的 Student 类。
P3024 | public class Student {
P3026 | }
P3028 | 它也会默认继承 Object。
P3029 | public class Student extends Object {
P3031 | }
P3033 | 这集重点讲了两个方法。
P3034 | ① toString() 方法
P3035 | 用于获取对象的字符串表示。
P3036 | Student s = new Student("张三", 18);
P3037 | System.out.println(s);
P3039 | 没有重写时，可能输出：
P3040 | Student@1b6d3586
P3042 | 重写之后：
P3043 | @Override
P3044 | public String toString() {
P3045 |     return "姓名：" + name + "，年龄：" + age;
P3046 | }
P3048 | 就可以直接输出：
P3049 | 姓名：张三，年龄：18
P3051 | 你的格斗游戏打印人物属性时，用的就是这个原理。
P3052 | ② equals() 方法
P3053 | 用于判断两个对象是否相等。
P3054 | Student s1 = new Student("张三", 18);
P3055 | Student s2 = new Student("张三", 18);
P3057 | 比较方式
P3058 | 结果
P3059 | s1 == s2
P3060 | false
P3061 | 默认的 s1.equals(s2)
P3062 | false
P3063 | 按姓名和年龄重写 equals 后
P3064 | true
P3065 | 记住：对于引用类型，== 判断是否指向同一个对象，equals() 的比较规则由具体类决定。
P3066 | 实际开发中，重写 equals() 时通常还要同时重写 hashCode()，IDEA 可以自动生成。
```
