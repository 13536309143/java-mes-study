---
id: W02-C13-RAW
title: "抽象类与接口的分工"
status: 已有记录
---

# 抽象类与接口的分工 · 原文

[12.14.docx](../12.14.docx)　P1571～P1763 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch08)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P1571 | 抽象类和抽象方法
P1572 | 抽象方法:将共性的行为(方法)抽取到父类之后。因为每一个子类的方法体是不一样，
P1573 | 所以，在父类中不能确定具体的方法体。该方法就可以定义为抽象方法。
P1575 | 抽象类和抽象方法的定义格式
P1576 | 抽象方法
P1577 | public abstract 返回值类型方法名(参数列表);
P1578 | 抽象类
P1579 | public abstract class 类名{...}
P1581 | 抽象类和抽象方法
P1582 | 抽象方法:将共性的行为(方法)抽取到父类之后。因为每一个子类的方法体是不一样，所以，在父类中不能确定具体的方法体。该方法就可以定义为抽象方法。
P1583 | 抽象类:如果一个类中存在抽象方法，那么该类就必须声明为抽象类
P1588 | Animal.java（抽象类）
P1589 | package com.itheima.test4;
P1591 | public abstract class Animal {      // ← 抽象类
P1593 |     private String name;            // 名字
P1594 |     private String color;           // 颜色
P1596 |     public Animal() {}
P1597 |     public Animal(String name, String color) {
P1598 |         this.name = name;
P1599 |         this.color = color;
P1600 |     }
P1602 |     public String getName()  { return name; }
P1603 |     public void setName(String name) { this.name = name; }
P1604 |     public String getColor() { return color; }
P1605 |     public void setColor(String color) { this.color = color; }
P1607 |     // 行为：eat()抽象方法，喝水
P1608 |     // 好处1：让父类不再纠结方法体到底写什么
P1609 |     // 好处2：强制让子类必须要重写抽象方法，否则代码就会报错
P1610 |     public abstract void eat();     // ← 抽象方法：没方法体
P1612 |     public void drink() {           // ← 普通方法：有实现
P1613 |         System.out.println("喝水");
P1614 |     }
P1615 | }
P1616 | Cat.java
P1617 | public class Cat extends Animal {
P1618 |     public Cat() {}
P1619 |     public Cat(String name, String color) {
P1620 |         super(name, color);
P1621 |     }
P1622 |     @Override
P1623 |     public void eat() {
P1624 |         System.out.println("猫吃鱼");
P1625 |     }
P1626 |     public void catchMouse() {      // 子类特有方法
P1627 |         System.out.println("猫抓老鼠");
P1628 |     }
P1629 | }
P1630 | Dog.java
P1631 | public class Dog extends Animal {
P1632 |     public Dog() {}
P1633 |     public Dog(String name, String color) {
P1634 |         super(name, color);
P1635 |     }
P1636 |     @Override
P1637 |     public void eat() {
P1638 |         System.out.println("狗吃骨头");
P1639 |     }
P1640 |     public void lookHome() {
P1641 |         System.out.println("狗看家");
P1642 |     }
P1643 | }
P1644 | Test.java
P1645 | Cat c = new Cat("咪咪", "白色");
P1646 | System.out.println(c.getName() + ", " + c.getColor());
P1647 | c.eat();
P1648 | c.catchMouse();
P1649 | c.drink();
P1650 | 二、运行结果
P1651 | 咪咪, 白色
P1652 | 猫吃鱼
P1653 | 猫抓老鼠
P1654 | 喝水
P1656 | 、图里注释的三条精华（这就是本页考点）
P1657 | ① alt + 回车：自动修复代码中的 bug
P1658 | 在 IDEA 里，写完 public abstract void eat(); 后，Cat/Dog 会标红报错。光标放上去按 Alt + Enter → 选"实现方法"，IDEA 自动生成 @Override 方法骨架。
P1659 | 反过来也成立：如果 Animal 写成 abstract 但你忘了给类加 abstract 关键字，同样 Alt+Enter 一键修。
P1660 | ② 好处 1：让父类不再纠结方法体到底写什么
P1661 | 这是抽象类存在的根本理由。想想看：
P1662 | public void eat(){
P1663 |     // 写什么？"动物在吃东西"？太笼统
P1664 |     // 写"猫吃鱼"？那狗怎么办
P1665 |     // → 根本写不出来，因为"动物"本身就是个抽象概念
P1666 | }
P1667 | 写不出来就别硬写，声明成 abstract void eat();，把实现推给具体的子类。
P1668 | ③ 好处 2：强制子类必须重写，否则报错
P1669 | class Cat extends Animal {
P1670 |     // 不写 eat() → 直接编译报错：Cat 不是抽象的，
P1671 |     // 并且未覆盖 Animal 中的抽象方法 eat()
P1672 | }
P1673 | 这是一种"契约式"约束：父类规定"所有动物都必须会吃"，子类想当动物就得自己交代怎么吃。
P1675 | 接口
P1676 | 接口:接口就是一个规则，而且是独立于继承体系以外的规则。(可以理解为干爹)
P1681 | 接口：接口就是一个规则，而且是独立于继承体系以外的规则。（可以理解为干爹）
P1682 | 两个关键词：
P1683 | 关键词
P1685 | 含义
P1688 | 规则​
P1690 | 只规定"你必须会什么"，不管你怎么实现
P1693 | 独立于继承体系以外​
P1695 | 它不挂在 动物类 这棵继承树上，是平行的另一套体系
P1698 | 动物类(亲爹)              接口(干爹)
P1699 |        ╱    │    ╲               ╱    ╲
P1700 |    兔子类  青蛙类  狗类  ←────── 青蛙类  狗类
P1701 |      └──────┴──────┘           （虚线橙色）
P1702 |        黑色虚线=继承             橙色虚线=实现
P1704 | 亲爹（继承）干爹（接口）
P1705 | 数量只能一个​可以多个​
P1706 | 关系性质血缘，天生的，改不了认的，想认就认，能认好几个
P1707 | 传递性爷爷→爸爸→儿子，代代传不传，谁认谁有
P1708 | 给的什么基因（属性 + 实现）只是个名分 + 要求你会几样本事
P1711 | // 亲爹：唯一
P1712 | public class Dog extends Animal { }
P1714 | // 干爹：随便认
P1715 | public class Dog extends Animal implements Swim, Run, Guard { }
P1717 | 接口
P1718 | 接口:接口就是一个规则，而且是独立于继承体系以外的规则。(可以理解为干爹)
P1719 | public interface 口名{...}
P1720 | 格式:关键字interface来定义
P1721 | 使用:接口和类之间的是实现关系，通过implements关键字表示
P1722 | public class 类名 implements 接口{...}
P1723 | 注意点1:接口不能实例化
P1724 | 注意点2:接口的子类(实现类)，要么重写接口中所有的抽象方法，要么实现类是一个抽象类
P1725 | 注意点3:一个类可以实现多个接口，也可以在继承一个类的同时，实现多个接口
P1726 | public class 类名 implements 接口1,口2{...}
P1727 | public class 类名 extends 父类implements 口1,口2{...)
P1729 | // 定义接口
P1730 | public interface Swim {
P1731 |     // JDK 8 之前：只能有抽象方法
P1732 |     public abstract void swim();
P1734 |     // 上面这行可以简写成（默认就是 public abstract）：
P1735 |     void swim();
P1736 | }
P1738 | // 实现接口
P1739 | public class Frog extends Animal implements Swim {
P1740 |     @Override
P1741 |     public void swim() {
P1742 |         System.out.println("青蛙在蛙泳");
P1743 |     }
P1744 | }
P1747 | 接口中成员的特点
P1748 | 成员变量:只能是常量。默认修饰符:publicstaticfinal
P1749 | 构造方法:没有
P1750 | 成员方法:只能是抽象方法。默认修饰符:publicabstract
P1751 | JDK7以前:接口中只能定义抽象方法
P1752 | JDK8的新特性、接口中可以定义有方法体的方法
P1753 | JDK9的新特性:接口中可以定义私有方法
P1756 | 接口和类之间的关系
P1757 | 类和类的关系
P1758 | 继承关系，只能单继承，不能多继承，但是可以多层继承
P1759 | 类和接口的关系
P1760 | 实现关系，可以单实现，也可以多实现，还可以在继承一个类的同时实现多个接口
P1761 | 接口和接口的关系
P1762 | 继承关系，可以单继承，也可以多继承
```
