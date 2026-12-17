---
id: W02-C16-RAW
title: "String 的创建、比较与遍历"
status: 已有记录
---

# String 的创建、比较与遍历 · 原文

[12.14.docx](../12.14.docx)　P2046～P2187 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch11)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P2046 | Java String 的四种构造方法
P2047 | 构造方法说明代码示例
P2048 | public String()创建空白字符串（不是 null，是 ""）String s = new String();
P2049 | public String(String original)根据传入字符串，新建一个对象​String s = new String("abc");
P2050 | public String(char[] chs)把字符数组转成字符串new String(new char[]{'a','b','c'}) → "abc"
P2051 | public String(byte[] chs)把字节数组按默认字符集解码成字符串new String(new byte[]{97,98,99}) → "abc"
P2055 | 直接赋值
P2056 | // 1. 直接赋值
P2057 | // 最简单、最常用
P2058 | String s = "abc";
P2059 | System.out.println(s);
P2062 | // 2. 通过构造方法创建
P2063 | String s2 = new String("abc");
P2064 | System.out.println(s2);
P2066 | // 1. 空字符串
P2067 | String s1 = new String();              // ""，长度 0，但对象存在
P2068 | System.out.println(s1.isEmpty());      // true
P2070 | // 2. 传入字符串
P2071 | String s2 = new String("abc");
P2073 | // 3. 字符数组
P2074 | char[] chs = {'H', 'e', 'l', 'l', 'o'};
P2075 | String s3 = new String(chs);           // "Hello"
P2077 | // 4. 字节数组（数字会按 ASCII 解码）
P2078 | byte[] bys = {97, 98, 99, 100};        // a b c d
P2079 | String s4 = new String(bys);          // "abcd"
P2081 | // 3. new + 有参构造（String 参数）
P2082 | String s2 = new String(s);
P2083 | System.out.println(s2);          // abc  ✅
P2085 | // 4. new + 有参构造（字符数组）
P2086 | char[] chs = {'a','b','c','d','e'};
P2087 | String s3 = new String(chs);
P2088 | System.out.println(s3);          // abcde  ✅
P2090 | // 5. new + 有参构造（字节数组）
P2091 | byte[] bytes = {97, 98, 99, 100, 101};
P2092 | String s4 = new String(bytes);
P2093 | System.out.println(s4);          // abcde  ✅
P2098 | String 比较​
P2099 | 代码段结果原因
P2100 | Test1："abc" vs "abc"✅ true两个字面量内容相同，常量池里只有一份，s1、s2 指向同一个对象
P2101 | Test2："aaa" vs "bbb"❌ false内容不同，常量池里是两个对象，地址自然不同
P2102 | Test3：new String("abc") vs "abc"❌ falsenew 强制在堆建新对象，s1 指向堆，s2 指向常量池，地址不同
P2104 | String s1 = new String("abc");
P2105 | String s2 = "abc";
P2107 | System.out.println(s1 == s2);          // false ← 地址不同
P2108 | System.out.println(s1.equals(s2));     // true  ← 内容相同 ✅
P2111 | 开发铁律：比较字符串内容，永远用 equals()，不要用 ==。
P2113 | 代码结果为什么
P2114 | "ab" + "c" == "abc"✅ true编译期常量折叠，直接合成 "abc" 进常量池
P2115 | String x="ab"; x+"c" == "abc"❌ false有变量参与，运行期用 StringBuilder 拼，结果在堆里​
P2116 | new String("abc") == new String("abc")❌ falsenew 两次 = 堆里两个对象
P2117 | new String("abc").intern() == "abc"✅ trueintern() 手动把内容登记到常量池并返回池引用
P2118 | s1.equals(s2)（Test3）✅ true内容确实一样
P2120 | ==号比较的是什么?
P2121 | 类型== 比什么图中示例
P2122 | 基本数据类型（int、double、char、boolean 等 8 种）数据值本身int a=10, b=20; → a==b 为 false
P2123 | 引用数据类型（类、接口、数组、String）地址值（是否指向同一个对象）new String("abc") 两次 → false
P2125 | // 基本类型：比值
P2126 | int a = 10;
P2127 | int b = 20;
P2128 | System.out.println(a == b);        // false ← 10 != 20
P2130 | int c = 10;
P2131 | System.out.println(a == c);        // true  ← 值相等
P2133 | // 引用类型：比地址
P2134 | String s1 = new String("abc");
P2135 | String s2 = new String("abc");
P2136 | System.out.println(s1 == s2);      // false ← 堆里两个独立对象
P2137 | System.out.println(s1.equals(s2)); // true  ← 内容一样
P2140 | equals(String s)
P2141 | 逐字符比较内容是否完全相同（区分大小写）
P2142 | "abc".equals("abc");      // true
P2143 | "abc".equals("Abc");      // false
P2144 | "abc".equals("abcd");     // false
P2146 | equalsIgnoreCase(String s)
P2147 | 忽略大小写比较内容
P2148 | "abc".equalsIgnoreCase("ABC");   // true
P2149 | "Hello".equalsIgnoreCase("hELLO"); // true
P2150 | "abc".equalsIgnoreCase("ab");     // false（长度不同）
P2153 | import java.util.Scanner;
P2155 | public class Test {
P2156 |     public static void main(String[] args) {
P2157 |         // 1. 正确的用户名和密码
P2158 |         String rightUsername = "zhangsan";
P2159 |         String rightPassword = "123456";
P2161 |         // 2. 键盘录入
P2162 |         Scanner sc = new Scanner(System.in);
P2164 |         // 3. 给 3 次机会
P2165 |         for (int i = 1; i <= 3; i++) {
P2166 |             System.out.print("请输入用户名：");
P2167 |             String username = sc.next();
P2168 |             System.out.print("请输入密码：");
P2169 |             String password = sc.next();
P2171 |             // 常量写前面，防止空指针
P2172 |             if (rightUsername.equals(username) && rightPassword.equals(password)) {
P2173 |                 System.out.println("登录成功");
P2174 |                 break;                      // 成功就结束循环
P2175 |             } else {
P2176 |                 if (i < 3) {
P2177 |                     System.out.println("登录失败，还剩 " + (3 - i) + " 次机会");
P2178 |                 } else {
P2179 |                     System.out.println("三次均失败，账号已锁定");
P2180 |                 }
P2181 |             }
P2182 |         }
P2183 |         sc.close();                         // 释放资源
P2184 |     }
P2185 | }
```
