---
id: W02-C09-RAW
title: "final 与枚举的使用边界"
status: 已有记录
---

# final 与枚举的使用边界 · 原文

[12.14.docx](../12.14.docx)　P0510～P0706 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch04)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P0510 | final 关键字
P0511 | final 修饰变量：两条特点
P0512 | final = 一旦赋值，不能再改
P0513 | 它能修饰三样东西——变量、类、方法
P0514 | final int x = 10;
P0515 | // x = 20;   ❌ 编译报错：无法为最终变量 x 分配值
P0516 | 命名规范：常量名全大写，单词间用下划线
P0517 | final double PI = 3.14159;
P0518 | final int MAX_COUNT = 100;
P0519 | 局部变量成员变量静态成员变量
P0520 | 写法方法里 final int xfinal int xstatic final int X
P0521 | 赋值时机定义时定义时 或 构造方法定义时 或 静态代码块
P0522 | 用途防止误改每个对象一份的常值全局常量（最常用）
P0524 | 修饰方法：不能被重写
P0525 | class Parent {
P0526 |     public final void show() {
P0527 |         System.out.println("我是最终方法");
P0528 |     }
P0529 | }
P0531 | class Child extends Parent {
P0532 |     // ❌ 编译报错：不能重写父类的 final 方法
P0533 |     // public void show() { }
P0534 | }
P0537 | final int[] arr = {1, 2, 3};
P0538 | arr[0] = 100;        // ✅ 合法！改的是数组里的内容
P0539 | // arr = new int[5]; // ❌ 报错！不能让 arr 指向新数组
P0541 | Circle.java
P0542 | public class Circle {
P0543 |     // 属性
P0544 |     private double radius;              // 半径
P0545 |     private static final double PI = 3.1415926535;   // π（常量，共享）
P0547 |     // 构造方法
P0548 |     public Circle() {
P0549 |     }
P0551 |     public Circle(double radius) {
P0552 |         this.radius = radius;
P0553 |     }
P0555 |     // GET/SET（只有 radius 有，PI 没有 set）
P0556 |     public double getRadius() {
P0557 |         return radius;
P0558 |     }
P0560 |     public void setRadius(double radius) {
P0561 |         this.radius = radius;
P0562 |     }
P0564 |     public static double getPi() {
P0565 |         return PI;   // 只提供 get，不提供 set
P0566 |     }
P0568 |     // 行为：计算圆的面积
P0569 |     public double getArea() {
P0570 |         return PI * radius * radius;
P0571 |     }
P0573 |     // 行为：计算圆的周长
P0574 |     public double getLength() {
P0575 |         return PI * radius * 2;
P0576 |     }
P0577 | }
P0579 | FinalTest2.java（测试类）
P0580 | ublic class FinalTest2 {
P0581 |     public static void main(String[] args) {
P0582 |         /*
P0583 |             定义一个Javabean类描述圆
P0584 |             属性：半径和π
P0585 |             行为：计算圆的面积和周长
P0586 |          */
P0588 |         // 创建一个圆的对象
P0589 |         Circle c = new Circle(1.5);
P0591 |         // 获取圆里面的属性
P0592 |         System.out.println(c.getRadius());
P0593 |         System.out.println(Circle.getPi());
P0595 |         // 获取圆的面积
P0596 |         System.out.println(c.getArea());
P0598 |         // 获取圆的周长
P0599 |         System.out.println(c.getLength());
P0600 |     }
P0601 | }
P0606 | 枚举
P0607 | 枚举是一个特殊的Javabean类，这个类的对象是有限个
P0608 | 枚举（enum）：对象个数被"锁死"的特殊类
P0609 | public enum 枚举类名 {
P0610 |     枚举项1, 枚举项2, 枚举项3;   // ← 必须写在第一行
P0612 |     属性
P0613 |     行为
P0614 | }
P0615 | public enum Season {
P0616 |     SPRING, SUMMER, AUTUMN, WINTER;   // 四个枚举项，就是四个对象
P0617 | }
P0619 | E:\java-mes-study\week-02\learn\src\test3\Season.java
P0620 | E:\java-mes-study\week-02\learn\src\test3\test.java
P0622 | 六条硬性规则
P0623 | 枚举项必须写在类的第一行，后面有属性/方法时要加分号 ;
P0624 | 构造方法必须是 private（不写也默认私有，写 public 反而报错）
P0625 | 不能 new 对象，对象由枚举项在类加载时自动创建
P0626 | 枚举不能继承任何类（因为它已经继承了 Enum，Java 单继承）
P0627 | 枚举可以实现接口
P0628 | 枚举可以用在 switch 中，且枚举项是编译期常量
P0630 | 枚举的注意事项
P0631 | 每一个枚举项，都是该枚举类的对象枚举项在底层其实就是常量，默认用publicstaticfinal修饰枚举类的第一行上必须是枚举项，枚举项之间用逗号隔开，以分号作为结尾枚举类的构造方法必须是private修饰，不让外界创建本类的对象编译器会给枚举类新增两个默认存在的方法:values(valueof
P0634 | 四、完整修正版代码
P0635 | OrderState.java
P0636 | public enum OrderState {
P0638 |     // 在枚举类的第一行，把所有的对象都罗列出来了
P0639 |     PAYMENT_PENDING("待支付"),
P0640 |     PROCESSING("处理中"),
P0641 |     SHIPPED("已发货"),
P0642 |     OUT_FOR_DELIVERY("配货中"),
P0643 |     DELIVERED("已送达"),
P0644 |     CANCELLED("已取消");
P0646 |     private final String name;
P0648 |     // 构造方法：必须是 private（不写也默认私有）
P0649 |     private OrderState(String name) {
P0650 |         this.name = name;
P0651 |         // System.out.println("构造执行：" + name);  // 调试用，跑完删掉
P0652 |     }
P0654 |     public String getName() {
P0655 |         return name;
P0656 |     }
P0658 |     // 按中文名查枚举（补充方法）
P0659 |     public static OrderState getByName(String name) {
P0660 |         for (OrderState state : values()) {
P0661 |             if (state.name.equals(name)) {
P0662 |                 return state;
P0663 |             }
P0664 |         }
P0665 |         return null;
P0666 |     }
P0667 | }
P0668 | EnumTest2.java
P0669 | public class EnumTest2 {
P0670 |     public static void main(String[] args) {
P0671 |         /*
P0672 |             1. 每一个枚举项，都是该枚举类的对象，每一个对象都是通过构造方法创建出来的
P0673 |             2. 枚举项其实就是常量，默认用 public static final 修饰
P0674 |             3. 枚举类的第一行上必须是枚举项，枚举项之间用逗号隔开，以分号作为结尾
P0675 |             4. 枚举类的构造方法必须是 private 修饰，不让外界创建本类的对象
P0676 |             5. 编译器会给枚举类新增两个默认存在的方法：values()、valueOf()
P0677 |          */
P0679 |         // values()：获取所有枚举对象
P0680 |         OrderState[] arr = OrderState.values();
P0681 |         for (int i = 0; i < arr.length; i++) {
P0682 |             System.out.println(arr[i] + " -> " + arr[i].getName());
P0683 |         }
P0685 |         System.out.println("-------------------");
P0687 |         // valueOf()：按【枚举项名】查对象，参数是 SHIPPED 而不是"已发货"
P0688 |         OrderState shipped = OrderState.valueOf("SHIPPED");
P0689 |         System.out.println(shipped.getName());     // 已发货
P0691 |         // 按中文名查：用自己写的 getByName
P0692 |         OrderState s2 = OrderState.getByName("已发货");
P0693 |         System.out.println(s2);                    // SHIPPED
P0694 |     }
P0695 | }
P0696 | 输出：
P0697 | PAYMENT_PENDING -> 待支付
P0698 | PROCESSING -> 处理中
P0699 | SHIPPED -> 已发货
P0700 | OUT_FOR_DELIVERY -> 配货中
P0701 | DELIVERED -> 已送达
P0702 | CANCELLED -> 已取消
P0703 | -------------------
P0704 | 已发货
P0705 | SHIPPED
```
