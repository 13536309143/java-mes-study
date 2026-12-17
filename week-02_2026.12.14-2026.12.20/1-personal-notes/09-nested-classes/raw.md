---
id: W02-C14-RAW
title: "嵌套类、匿名内部类与 Lambda"
status: 已有记录
---

# 嵌套类、匿名内部类与 Lambda · 原文

[12.14.docx](../12.14.docx)　P1764～P1994 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch09)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P1764 | 内部类（Inner Class）
P1766 | 内部类：在一个类的里面，再定义一个类。
P1767 | public class Outer {        // 外部类
P1768 |     public class Inner {    // 内部类
P1770 |     }
P1771 | }
P1773 | 类型写法特点
P1774 | 成员内部类​类里直接写 class Inner{}图里这一种，最基础
P1775 | 静态内部类​static class Inner{}加 static，不依赖外部类对象
P1776 | 局部内部类​方法里写 class Inner{}作用域仅限该方法，几乎不用
P1777 | 匿名内部类​new 接口/父类(){ ... }最常用，Lambda 的前身
P1780 | 成员内部类的三个核心语法
P1781 | ① 内部类可以直接访问外部类的所有成员（包括 private）
P1782 | public class Outer {
P1783 |     private String name = "外部类的私有属性";
P1785 |     public class Inner {
P1786 |         public void show() {
P1787 |             System.out.println(name);   // ✅ 直接拿，连 private 都能碰
P1788 |         }
P1789 |     }
P1790 | }
P1791 | 这是内部类最特殊的能力——打破了"private 只能本类访问"的限制。
P1792 | 原理：编译后会生成两个 class 文件——Outer.class 和 Outer$Inner.class。
P1793 | 内部类持有一个隐式的 this$0 引用指向外部类对象，所以它能摸到外部类的一切。
P1794 | ② 外部类访问内部类：必须创建对象
P1795 | public class Outer {
P1796 |     private String name = "外部";
P1798 |     public class Inner {
P1799 |         public void show() { System.out.println(name); }
P1800 |     }
P1802 |     // 外部类想用内部类，得先 new
P1803 |     public void test() {
P1804 |         Inner i = new Inner();
P1805 |         i.show();
P1806 |     }
P1807 | }
P1808 | ③ 外界创建内部类对象：特殊语法
P1809 | // 普通写法（不推荐）
P1810 | Outer out = new Outer();
P1811 | Outer.Inner in = out.new Inner();
P1813 | // 一行写法
P1814 | Outer.Inner in = new Outer().new Inner();
P1815 | 注意是 out.new Inner()，不是 new Outer().new Inner() 的那种直觉写法。
P1816 | 内部类对象必须依附于一个外部类对象存在——这是成员内部类的本质特征。
P1819 | 分类位置要求创建对象方式
P1820 | 成员内部类​类中、方法外了解outer.new Inner()
P1821 | 静态内部类​类中 + static了解new Outer.StaticInner()
P1822 | 局部内部类​方法里面了解只能在方法内 new
P1823 | 匿名内部类​表达式中重点掌握​new 接口/父类(){ }
P1825 | 二、前三个"了解级"——看懂就行
P1826 | ① 成员内部类（上一页已讲）
P1827 | public class Outer {
P1828 |     private String name = "外部";
P1829 |     public class Inner {
P1830 |         public void show(){ System.out.println(name); }  // 能摸到 private
P1831 |     }
P1832 | }
P1833 | Outer.Inner i = new Outer().new MemberInner();
P1834 | ② 静态内部类（加了 static，断了依附关系）
P1835 | public static class StaticInner {
P1836 |     public void show(){
P1837 |         System.out.println(count);        // ✅ 静态成员能拿
P1838 |         // System.out.println(outerName); // ❌ 非静态成员拿不到
P1839 |     }
P1840 | }
P1841 | StaticInner s = new StaticInner();      // 不需要外部类对象！
P1842 | 本质区别：静态内部类不持有 this$0 引用，所以它摸不到外部类的非静态成员，但创建时也不用先造外部类对象。
P1843 | 实际开发里，要序列化的内部类一律加 static，理由就在这。
P1844 | ③ 局部内部类（定义在方法里，几乎不用）
P1845 | public void method(){
P1846 |     final int localVar = 10;      // 必须是"实际上的最终变量"
P1847 |     class LocalInner {            // 出了这个方法就没了
P1848 |         public void show(){ System.out.println(localVar); }
P1849 |     }
P1850 |     new LocalInner().show();
P1851 | }
P1852 | 为什么局部变量必须是 final / 实际上最终？
P1853 | 因为方法执行完局部变量就销毁了，但内部类对象可能还活着。编译器实际是把变量值拷贝一份到内部类里，所以它不允许你改——改了两边就对不上了。
P1854 | 三、匿名内部类（重点中的重点）
P1855 | 语法骨架：
P1856 | new 父类或接口() {
P1857 |     // 重写方法
P1858 | };
P1859 | 本质：这是一个没有名字的类，它同时完成了"定义一个类"和"创建一个对象"两件事。
P1860 | ① 最基础写法（继承抽象类）
P1861 | abstract class Animal { public abstract void eat(); }
P1863 | Animal a = new Animal() {          // new 的不是 Animal，是"Animal 的一个匿名子类"
P1864 |     @Override
P1865 |     public void eat() {
P1866 |         System.out.println("猫吃鱼");
P1867 |     }
P1868 | };
P1869 | a.eat();
P1870 | ② 最常用场景：作为方法参数
P1871 | list.sort(new Comparator<String>() {
P1872 |     @Override
P1873 |     public int compare(String o1, String o2) {
P1874 |         return o1.length() - o2.length();
P1875 |     }
P1876 | });
P1877 | 这才是匿名内部类的真实价值——这个 Comparator 只用这一次，没必要专门建个文件。
P1878 | ③ 匿名内部类的三条铁律
P1879 | #
P1881 | 规则
P1884 | 1
P1886 | 必须有父类或要实现的接口（new Xxx() 后面必须带 ()）
P1889 | 2
P1891 | 只能创建一个对象（没名字，没法复用）
P1894 | 3
P1896 | 没有构造方法（没类名，构造方法名无从写起）
P1897 | 第 3 条是高频考点：匿名内部类真的没有构造器，但它有构造代码块可以补位。
P1898 | 四、Lambda 表达式 —— 匿名内部类的"瘦身版"
P1899 | 演进过程（同一件事，三种写法）：
P1900 | // ① 匿名内部类：7 行
P1901 | list.sort(new Comparator<String>() {
P1902 |     @Override
P1903 |     public int compare(String o1, String o2) {
P1904 |         return o1.length() - o2.length();
P1905 |     }
P1906 | });
P1908 | // ② Lambda：1 行
P1909 | list.sort((o1, o2) -> o1.length() - o2.length());
P1911 | // ③ 方法引用：更短
P1912 | list.sort(String::compareToIgnoreCase);
P1913 | Lambda 语法：
P1914 | (参数) -> { 方法体 }
P1915 | 场景
P1917 | 写法
P1920 | 无参
P1922 | () -> System.out.println("hi")
P1925 | 单参（可省括号）
P1927 | s -> s.length()
P1930 | 多参
P1932 | (a, b) -> a - b
P1935 | 单行（可省 return 和 {}）
P1937 | (a, b) -> a - b
P1940 | 多行
P1942 | (a, b) -> { int c = a+b; return c; }
P1943 | Lambda 的前提：目标类型必须是函数式接口（只有一个抽象方法的接口）。
P1944 | 比如 Runnable、Comparator、Consumer、Supplier —— 都带 @FunctionalInterface 注解。
P1945 | Lambda 和匿名内部类的本质区别：
P1947 | 匿名内部类
P1949 | Lambda
P1952 | 能实现的接口
P1954 | 任意（含多个抽象方法）
P1956 | 只能一个抽象方法​
P1959 | 能继承抽象类/普通类
P1961 | ✅ 能
P1963 | ❌ 不能
P1966 | 编译产物
P1968 | 生成 Outer$1.class
P1970 | 不生成 class 文件，用 invokedynamic 指令
P1973 | this 指向
P1975 | 匿名内部类自己
P1977 | 所在的外类对象​
P1978 | 最后一条最容易被忽略：Lambda 里的 this 不是 Lambda 自己，而是外层对象。因为 Lambda 压根不是类。
P1980 | 什么是匿名内部类？
P1981 | 没有名字的内部类。它是一个"一次性"的类定义，在声明的同时就完成实例化。
P1982 | 位置：可以写在成员位置（类中方法外），也可以写在局部位置（方法内、参数里）。
P1983 | 本质：定义类 + 创建对象一步完成，且这个类无法被复用。
P1984 | 2. 格式
P1985 | new 父类名 | 接口名(参数) {
P1986 |     // 重写（实现）抽象方法
P1987 |     @Override
P1988 |     public void method() { ... }
P1989 | };
P1991 | E:\java-mes-study\week-02\learn\src\AnonInnerClassTest.java
```
