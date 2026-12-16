---
id: W01-C14-RAW
title: "数组初始化、索引、遍历与默认值：Word 原文摘录"
status: 已有记录
---

# 数组初始化、索引、遍历与默认值：Word 原文摘录

来源：[12.7.docx](../12.7.docx)，文档段落 P1724～P1875。
段落号由 OOXML 正文中的段落顺序计算，不是 Word 页码；空段落会计入编号。
本文件是原有材料的顺序摘录，保留正文原句，不表示其中解释或生成代码已核实，也不据此认定本人已掌握。
Word 中已有教程或工具补充语句的，也作为来源材料保留，不冒充本人独立结论。

## 原文文字（按原顺序）

```text
P1724 | 数组
P1726 | 数组的静态初始化
P1727 | 初始化:是指在定义变量、数组、对象的时候进行赋值
P1728 | 静态:在定义变量、数组、对象的时候，数据是静止、确定的
P1729 | 完整格式
P1730 | 数据类型 数组名[] = new 数据类型[]{数据值, 数据值...};
P1732 | // 完整格式（如图示）
P1733 | int[] arr = new int[]{1, 2, 3, 4, 5};
P1735 | // 简化格式（日常开发最常用，编译器自动推导）
P1736 | int[] arr2 = {1, 2, 3, 4, 5};
P1738 | // 结合历史“循环遍历”（数组离不开循环）
P1739 | for (int i = 0; i < arr.length; i++) {
P1740 |     System.out.println("元素" + i + ": " + arr[i]);
P1741 | }
P1743 | // 结合历史“九九表/格式对齐”：打印数组元素用 \t
P1744 | for (int val : arr) {
P1745 |     System.out.print(val + "\t");
P1746 | }
P1750 | 数组的特点
P1751 | 特点1:连续的空间
P1752 | 特点2:一旦定义，长度不可变
P1755 | // 1. 年龄（int类型，3个元素）
P1756 | // 完整格式：明确写出 new int[]
P1757 | int[] ageArr1 = new int[]{18, 19, 20};
P1758 | // 简写格式：编译器自动推导类型，更简洁（日常最常用）
P1759 | int[] ageArr2 = {18, 19, 20};
P1761 | // 2. 身高（double类型，5个元素，注意图中高亮行末尾逗号）
P1762 | double[] heightArr1 = new double[]{1.93, 1.92, 1.21, 1.70, 1.75};
P1763 | double[] heightArr2 = {1.93, 1.92, 1.21, 1.70, 1.75};
P1765 | // 3. 姓名（String引用类型，3个元素）
P1766 | String[] nameArr1 = new String[]{"zhangsan", "lisi", "wangwu"};
P1767 | String[] nameArr2 = {"zhangsan", "lisi", "wangwu"};
P1769 | 索引
P1770 | 索引就是数组的一个编号，也叫作:角标、下标、编号:
P1771 | 特点:从0开始的，连续+1，不间断
P1774 | 1. 获取元素（读）
P1775 | 语法：变量 = 数组名[索引]
P1776 | 示例：int num = arr[5];
P1777 | 含义：将 arr 数组中第 6 个元素（索引从 0 开始，5 代表第 6 个）的值赋给变量 num。
P1778 | 2. 修改元素（写）
P1779 | 语法：数组名[索引] = 数据值;
P1780 | 示例：arr[5] = 10;
P1781 | 含义：将 arr 数组中索引为 5 的元素值修改为 10（原值被覆盖）。
P1785 | // 1. 静态初始化（简写格式，呼应历史知识点）
P1786 | int[] arr = {10, 20, 30, 40, 50}; 
P1787 | // 内存中：索引0=10, 1=20, 2=30, 3=40, 4=50
P1789 | // 2. 获取元素（读取）
P1790 | int num = arr[0]; // 获取索引0的值(10)，赋给变量num
P1791 | System.out.println(num);  // 输出 10
P1792 | System.out.println(arr[0]); // 直接打印索引0，输出 10
P1793 | System.out.println(arr[1]); // 获取索引1的值，输出 20
P1795 | // 3. 修改元素（写入/覆盖）
P1796 | // arr[索引] = 新数据; 原来的值被覆盖
P1797 | arr[0] = 100; // 索引0从 10 变为 100
P1799 | System.out.println(arr[0]); // 输出 100（已覆盖）
P1800 | // 此时数组实际内容：100, 20, 30, 40, 50
P1804 | // 1.利用静态初始化定义一个数组
P1805 | int[] arr = {10, 20, 30, 40, 50};
P1807 | // 2.一个一个获取数组中的内容
P1808 | /* System.out.println(arr[0]);
P1809 | System.out.println(arr[1]);
P1810 | System.out.println(arr[2]);
P1811 | System.out.println(arr[3]);
P1812 | System.out.println(arr[4]);*/
P1814 | // 3.使用循环，遍历数组
P1815 | /* for (int i = 0; i <= 4; i++) {
P1816 |     System.out.println(arr[i]);
P1817 | }*/
P1819 | // 获取数组的长度
P1820 | // length 获取数组的长度
P1821 | // System.out.println(arr.length);
P1823 | // 5：0 ~ arr.length - 1
P1824 | /* for (int i = 0; i <= arr.length - 1; i++) {
P1825 |     System.out.println(arr[i]);
P1826 | }*/
P1828 | for (int i = 0; i < arr.length; i++) { // 0 - 4
P1829 |     System.out.println(arr[i]);
P1830 | }
P1832 | 数组的动态初始化
P1833 | 动态初始化：创建数组时只指定长度，不直接赋值（数据后续确定）。格式：数据类型[] 数组名 = new 数据类型[长度];（如 int[] arr = new int[5];）。
P1834 | 图中定义辨析：图中“初始化：创建数组时直接给数组赋值”实际是对“初始化=定义+赋值同时执行”的统称。静态初始化（如 {10,20}）是显式赋值；动态初始化是隐式赋默认值（下图表格），同样属于初始化。
P1835 | 默认值表格（动态初始化核心）：
P1836 | 整型（int/long 等）：0
P1837 | 浮点数（float/double）：0.0
P1838 | 字符（char）：\u0000（空字符）
P1839 | 布尔（boolean）：false
P1840 | 引用类型（String/对象/数组）：null
P1844 | package wjj.test;
P1846 | import java.util.Scanner;
P1848 | public class Demo21 {
P1849 |     public static void main(String[] args) {
P1850 |         /* 需求：键盘录入5个整数，存入数组并遍历 */
P1852 |         // 1. 动态初始化：长度5，元素默认全为 0
P1853 |         int[] arr = new int[5];
P1855 |         // 2. 键盘录入 + 边录边存
P1856 |         Scanner sc = new Scanner(System.in);
P1857 |         for (int i = 0; i < arr.length; i++) {
P1858 |             System.out.println("请输入一个整数:");
P1859 |             int num = sc.nextInt(); // 接收输入
P1860 |              arr[i] = num; // 原注释：把数据赋值给数组（覆盖默认值0）
P1861 |         }
P1863 |         // 3. 遍历输出（获取元素）
P1864 |         for (int i = 0; i < arr.length; i++) {
P1865 |             System.out.println(arr[i]);
P1866 |         }
P1867 |     }
P1868 | }
P1871 | 数组的常见问题
P1872 | 最大的问题:数组的索引越界
```

## 后续自由记录

本人可在此继续补充；AI 默认保留此文件不改写。
