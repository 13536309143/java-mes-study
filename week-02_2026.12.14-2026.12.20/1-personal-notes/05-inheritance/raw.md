---
id: W02-C10-RAW
title: "继承、重写与构造顺序"
status: 已有记录
---

# 继承、重写与构造顺序 · 原文

[12.14.docx](../12.14.docx)　P0707～P0869 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch05)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P0707 | 面向对象三大特征
P0708 | 封装
P0709 | 继承
P0710 | 多态
P0712 | 面向对象第二大特征:继承
P0713 | 什么是继承?继承的好处?
P0714 | 继承是类与类之间的一种父子关系，Java中提供关键字extends，用于建立类与类之间的关系
P0716 | public class Student extends Person {
P0717 |     // 子类(派生类)    extends    父类(基类/超类)
P0718 | }
P0719 | 继承的好处
P0720 | 可以把多个子类中重复的代码抽取到父类中了，提高代码的复用性
P0721 | 子类可以在父类的基础上，增加其他的功能，使子类更强大
P0722 | [继承示意图，见下方原图]
P0724 | Java只支持单继承，不支持多继承，但支持多层继承
P0725 | 单继承:一个子类只能继承一个父类
P0726 | 不能多继承:子类不能同时继承多个父类
P0728 | 顶级父类Object
P0731 | 继承中成员变量的查找顺序：就近原则
P0732 | 就近原则——谁离我近，我就用谁。
P0735 | public class Fu {
P0736 |     String name = "Fu";          // 第①层：父类成员
P0737 | }
P0739 | public class Zi extends Fu {
P0740 |     String name = "Zi";          // 第②层：子类成员
P0742 |     public void show() {
P0743 |         String name = "ziShow";  // 第③层：方法内局部变量
P0744 |         System.out.println(name);         // ?
P0745 |         System.out.println(this.name);    // ?
P0746 |         System.out.println(super.name);   // ?
P0747 |     }
P0748 | }
P0750 | ziShow
P0751 | Zi
P0752 | Fu
P0754 | 关键字作用指向
P0755 | this本类当前对象（含从父类继承来的成员）
P0756 | super父类直接父类的成员
P0759 | thissuper
P0760 | 访问成员变量this.name（本类）super.name（父类）
P0761 | 访问成员方法this.show()（本类）super.show()（父类）
P0762 | 调用构造方法this()（本类其他构造）super()（父类构造）
P0764 | @Override 是什么
P0765 | @Override 是一个标记性注解，告诉编译器："我这个方法是在重写父类的方法，请帮我检查格式对不对。"
P0766 | class Zi extends Fu {
P0767 |     @Override
P0768 |     public void show() { ... }   // 编译器会校验：父类里真有 show() 吗？
P0769 | }
P0770 | 构造方法不能被继承，只能被 super(...) 调用
P0771 | 概念是否成立说明
P0772 | 子类继承父类构造方法❌ 不成立构造方法名必须与类名相同，Zi 不可能继承一个叫 Fu 的方法
P0773 | 子类调用父类构造方法✅ 必须通过 supersuper() 调无参，super(name, age) 调有参
P0775 | Fu.java（父类）
P0776 | public class Fu {
P0777 |     String name;
P0778 |     int age;
P0779 |     public Fu(){}                    // 无参构造
P0780 |     public Fu(String name, int age){ // 有参构造
P0781 |         this.name = name;
P0782 |         this.age = age;
P0783 |     }
P0784 | }
P0785 | Zi.java（子类）
P0786 | public class Zi extends Fu {
P0787 |     public Zi(){
P0788 |         super();          // → 调用 Fu 的无参构造
P0789 |     }
P0790 |     public Zi(String name, int age){
P0791 |         super(name, age); // → 调用 Fu 的有参构造
P0792 |     }
P0793 | }
P0794 | 执行 new Zi("张三", 20) 时的顺序是：
P0795 | 进入 Zi(String, int)
P0796 | super(name, age) → 跳到 Fu(String, int)，完成 name、age 赋值
P0797 | 父类构造执行完毕，回到子类构造继续执行剩余代码
P0798 | 子类对象创建完成
P0800 | 规则 1：super(...) 必须是构造方法中的第一条语句
P0801 | public Zi(){
P0802 |     System.out.println("xxx");
P0803 |     super();   // ❌ 编译报错：Call to 'super()' must be first statement
P0804 | }
P0805 | 规则 2：不写 super 时，编译器自动送你一个 super()
P0806 | public Zi(){
P0807 |     // 这里什么都没写，但编译时会自动加上 super();
P0808 | }
P0809 | 这也是新手最容易踩坑的地方 👇
P0810 | 规则 3：父类一旦只定义了有参构造，子类会报错
P0811 | class Fu {
P0812 |     public Fu(String name){}  // 只有有参构造，无参构造消失
P0813 | }
P0814 | class Zi extends Fu {
P0815 |     public Zi(){}  // ❌ 报错：隐式 super() 找不到 Fu 的无参构造
P0816 | }
P0817 | 解决办法二选一：父类补写无参构造，或子类显式写 super("xxx")。
P0818 | 规则 4：this(...) 和 super(...) 不能同时出现
P0819 | public Zi(){
P0820 |     this("默认", 0);
P0821 |     super();   // ❌ 报错，两者都要求自己是第一条语句
P0822 | }
P0823 | 注意：this(...) 最终也会去找 super(...)，所以不会漏掉父类初始化。
P0826 | package com.itheima.oopextendstest9;
P0828 | public class Student extends Person {
P0829 |     String grade;
P0831 |     // 1. 空参构造
P0832 |     public Student(){
P0833 |         System.out.println("子类Student的空参构造执行了~~");
P0834 |     }
P0836 |     // 2. 带全部参数构造（父 + 子）
P0837 |     public Student(String name, int age, String grade){
P0838 |         super(name, age);      // 父类属性：交给父类构造
P0839 |         this.grade = grade;    // 子类属性：自己赋值
P0840 |     }
P0841 | }
P0843 | 个构造方法的职责区分（图里注释的重点）
P0844 | 构造方法
P0846 | 作用
P0848 | 典型使用场景
P0851 | Student() 空参
P0853 | 只管创建空对象
P0855 | 反射、框架（如 MyBatis、Jackson 反序列化）必须要有
P0858 | Student(String, int, String) 全参
P0860 | 一次成型：父类属性 + 子类属性全赋值
P0862 | 业务代码里 new Student("张三",20,"大三")
P0863 | super(name, age) 这句是整张图的灵魂：
P0864 | name、age 虽然是 Student 对象的属性，但定义在 Person 里
P0865 | 子类够不着父类的 private 属性，所以不能 this.name = name
P0866 | 正确做法就是把参数"转手"给父类构造，让父类自己初始化自己的私有属性
P0867 | 一句话记忆：谁的属性，谁负责赋值。
```

![原稿 P0722 继承示意图](../source-assets/image1.png)
