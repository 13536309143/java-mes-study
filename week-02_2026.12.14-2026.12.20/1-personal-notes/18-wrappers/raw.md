---
id: W02-C23-RAW
title: "包装类、拆箱与字符串解析"
status: 已有记录
---

# 包装类、拆箱与字符串解析 · 原文

[12.14.docx](../12.14.docx)　P3068～P3138 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch18)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P3068 | 包装类
P3069 | 包装类就是把基本数据类型包装成对象。
P3070 | 1. 八种基本数据类型对应的包装类
P3071 | 基本数据类型
P3072 | 包装类
P3073 | byte
P3074 | Byte
P3075 | short
P3076 | Short
P3077 | int
P3078 | Integer
P3079 | long
P3080 | Long
P3081 | float
P3082 | Float
P3083 | double
P3084 | Double
P3085 | char
P3086 | Character
P3087 | boolean
P3088 | Boolean
P3089 | 重点记住 int 和 char，它们的包装类名称变化比较大。
P3090 | 2. 为什么需要包装类？
P3091 | 例如你之前学过 ArrayList 集合。
P3092 | ArrayList<int> list = new ArrayList<>(); // 错误
P3094 | 泛型参数需要使用引用类型，所以要写成：
P3095 | ArrayList<Integer> list = new ArrayList<>();
P3097 | list.add(10);
P3098 | list.add(20);
P3099 | list.add(30);
P3101 | 3. 自动装箱和自动拆箱
P3102 | Integer a = 100; // 自动装箱
P3103 | int b = a;       // 自动拆箱
P3105 | 可以理解为 Java 自动帮你完成了下面的操作。
P3106 | Integer a = Integer.valueOf(100);
P3107 | int b = a.intValue();
P3109 | 4. 字符串转换成数字
P3110 | 这是非常实用的一个知识点。
P3111 | String str = "123";
P3113 | int num = Integer.parseInt(str);
P3115 | System.out.println(num + 1); // 124
P3117 | 其他类型也可以转换。
P3118 | double d = Double.parseDouble("3.14");
P3119 | long l = Long.parseLong("10086");
P3121 | 你的游戏在读取玩家分配的属性点时就使用了 Integer.parseInt()，可以查看 FightingGame.java。
P3122 | 5. Integer 缓存机制
P3123 | 这是本集容易出错的地方。
P3124 | Integer a = 127;
P3125 | Integer b = 127;
P3127 | System.out.println(a == b); // true
P3128 | Integer a = 128;
P3129 | Integer b = 128;
P3131 | System.out.println(a == b); // 默认情况下通常为 false
P3133 | 因为 Integer 默认会缓存 -128～127 范围内的对象。
P3134 | 所以比较两个 Integer 对象的数值时，建议使用：
P3135 | equals(b);
```
