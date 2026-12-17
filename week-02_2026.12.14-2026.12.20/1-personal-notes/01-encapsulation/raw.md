---
id: W02-C06-RAW
title: "封装与数据校验"
status: 已有记录
---

# 封装与数据校验 · 原文

[12.14.docx](../12.14.docx)　P0001～P0143 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch01)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P0001 | 面向对象
P0002 | 面向对象中的数据安全问题
P0003 | private关键字
P0004 | 是一个权限修饰符，可以修饰成员变量和成员方法。
P0005 | 特点:一旦被private修饰，只能在本类中才能访问，外界无法访问。
P0006 | 封装（Encapsulation）——用「私有化成员变量 + 公开 get/set 方法」解决对象数据被随意篡改的安全问题。
P0007 | 一、问题本质
P0008 | 如果把成员变量写成 public，外部就可以直接赋值：
P0009 | Dog d = new Dog();
P0010 | d.age = -200;   // 一只 -200 岁的狗，语法合法但逻辑荒谬
P0011 | 字段完全暴露 → 调用方可以绕过任何校验写入非法值，这就是图中右下角那个红叉想表达的意思。
P0012 | 二、标准解法：封装三步走
P0013 | 用 private 修饰成员变量，切断外部直接访问的路径；
P0014 | 提供 public 的 setXxx() 赋值，在方法体内加合法性判断（这是封装的灵魂）；
P0015 | 提供 public 的 getXxx() 取值，可按需做只读、脱敏、格式转换。
P0016 | 完整代码（补全图中省略的校验逻辑）：
P0017 | public class Dog {
P0018 |     private String name;
P0019 |     private int age;
P0021 |     // set（赋值）——入口把关
P0022 |     public void setAge(int num) {
P0023 |         if (num >= 0 && num <= 30) {   // 判断num是否满足要求
P0024 |             age = num;
P0025 |         } else {
P0026 |             System.out.println("年龄不合法：" + num);
P0027 |             // 也可 throw new IllegalArgumentException("年龄必须在0~30之间");
P0028 |         }
P0029 |     }
P0031 |     // get（获取）
P0032 |     public int getAge() {
P0033 |         return age;
P0034 |     }
P0036 |     public void setName(String name) { this.name = name; }
P0037 |     public String getName() { return name; }
P0038 | }
P0039 | 调用效果正如图中右下角所示：
P0040 | Dog d = new Dog();
P0041 | d.name = "小白";      // 若 name 为 public 才能这么写，规范要求同样私有化后走 setName
P0042 | d.setAge(2);          // ✔ 合法，赋值成功
P0043 | d.setAge(-200);       // ✘ 被拦截，age 保持原值
P0044 | 注意：图中 d.name = "小白" 能直接赋值，说明示例里 name 没加 private。按封装规范，应统一写成 private String name; + setName/getName，否则 name 依然是可被任意篡改的缺口。
P0047 | package com.itheima.ooptest5;
P0049 | public class Dog {
P0050 |     // 姓名、年龄
P0051 |     private String name;
P0052 |     private int age;
P0054 |     // get/set
P0056 |     // name
P0057 |     // value：表示将来要赋的值 小白
P0058 |     // 给对象中的属性进行赋值
P0059 |     public void setName(String value) {
P0060 |         name = value;
P0061 |     }
P0063 |     public String getName() {
P0064 |         return name;
P0065 |     }
P0067 |     // age
P0068 |     public void setAge(int value) {
P0069 |         if (value >= 0 && value <= 30) {   // 判断value是否满足要求
P0070 |             age = value;
P0071 |         } else {
P0072 |             System.out.println("年龄不合法：" + value);
P0073 |         }
P0074 |     }
P0076 |     public int getAge() {
P0077 |         return age;
P0078 |     }
P0079 | }
P0082 | package com.itheima.ooptest5;
P0084 | public class Student {
P0085 |     // 在校学生有属性：姓名、年龄、身高、体重
P0086 |     private String name;
P0087 |     private int age;
P0088 |     private int height;   // 单位 cm
P0089 |     private int weight;   // 单位 kg
P0091 |     // 无参构造（JavaBean 规范，框架反射会用到）
P0092 |     public Student() {
P0093 |     }
P0095 |     // 全参构造（可选，方便一次性创建）
P0096 |     public Student(String name, int age, int height, int weight) {
P0097 |         this.name = name;
P0098 |         this.age = age;
P0099 |         this.height = height;
P0100 |         this.weight = weight;
P0101 |     }
P0103 |     // 行为：学习
P0104 |     public void study() {
P0105 |         System.out.println(name + "正在努力学习...");
P0106 |     }
P0108 |     // get/set
P0109 |     public String getName() { return name; }
P0110 |     public void setName(String name) { this.name = name; }
P0112 |     public int getAge() { return age; }
P0113 |     public void setAge(int age) { this.age = age; }
P0115 |     public int getHeight() { return height; }
P0116 |     public void setHeight(int height) { this.height = height; }
P0118 |     public int getWeight() { return weight; }
P0119 |     public void setWeight(int weight) { this.weight = weight; }
P0120 | }
P0122 | public class DogTest {
P0123 |     public static void main(String[] args) {
P0124 |         Dog d = new Dog();
P0125 |         d.setName("小白");
P0126 |         d.setAge(2);
P0127 |         System.out.println(d.getName() + "，" + d.getAge() + "岁");  // 小白，2岁
P0129 |         d.setAge(-200);   // 被 setAge 中的判断拦截
P0130 |         System.out.println(d.getAge());                            // 仍是 2
P0131 |     }
P0132 | }
P0135 | int newWeight = s.getWeight() + 10;   // ① 先取出原值
P0136 | s.setWeight(newWeight);               // ② 运算后设回去
P0137 | Java 里没有 s.weight += 10 这种写法（属性是私有的），"变化"必须走 get → 计算 → set 这个闭环，这正是上一题强调封装的意义。
P0139 | E:\java-mes-study\week-02\learn\src\test1\Test.java
P0140 | E:\java-mes-study\week-02\learn\src\test1\Student.java
```
