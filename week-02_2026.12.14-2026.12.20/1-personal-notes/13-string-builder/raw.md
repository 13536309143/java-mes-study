---
id: W02-C18-RAW
title: "StringBuilder 与字符算法"
status: 已有记录
---

# StringBuilder 与字符算法 · 原文

[12.14.docx](../12.14.docx)　P2559～P2789 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch13)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P2559 | StringBuilder是字符串的一个工具类，可以让我们拼接字符串的时候效率更高
P2562 | Test1（图1）Test2（图2）
P2563 | 拼接方式String s = ""; + s = s + "abc"StringBuilder sb = new StringBuilder(); + sb.append("abc")
P2564 | 循环次数1000000 次1000000 次
P2565 | 实测耗时16133 ms（约 16 秒）​通常 20~60 ms​
P2566 | 差距—快几百倍​
P2568 | 为什么 String 拼接这么慢？（核心原理）
P2569 | 关键：String 是不可变的
P2570 | String s = "";
P2571 | s = s + "abc";     // 看似"追加"，实际是"造新的"
P2572 | 每次 s = s + "abc" 背后，编译器实际干的是（JDK 8及以下）：
P2573 | s = new StringBuilder().append(s).append("abc").toString();
P2574 | 👉 每一次循环：
P2575 | new 一个 StringBuilder
P2576 | 把旧 s 的全部内容拷贝进去
P2577 | 追加 "abc"
P2578 | toString() 再 new 一个新 String
P2579 | 旧对象变成垃圾，等 GC 回收
P2580 | 复杂度是 O(n²) —— 这才是致命伤
P2581 | 循环次数
P2583 | 每次要拷贝的字符数
P2585 | 总拷贝量
P2588 | 第 1 次
P2590 | 0
P2592 | 0
P2595 | 第 2 次
P2597 | 3
P2599 | 3
P2602 | 第 3 次
P2604 | 6
P2606 | 6
P2609 | ...
P2611 | ...
P2613 | ...
P2616 | 第 1000000 次
P2618 | 3000000
P2620 | 300万
P2621 | 总拷贝量 ≈ 3 + 6 + 9 + ... + 300万 ≈ 1.5 × 10¹² 字符（万亿级）—— 所以 16 秒一点也不冤。
P2622 | StringBuilder 为什么快？
P2623 | 它内部就是一个可扩容的 char[]（JDK9后是 byte[]）：
P2624 | 初始 capacity = 16
P2625 | append("abc") → 往数组里写，不新建对象
P2626 | 数组满了 → 扩容：newCapacity = 旧容量*2 + 2
P2627 | 不重复拷贝已有内容（只在扩容时搬一次）
P2628 | 总拷贝量是 O(n)，约 300 万字符
P2629 | 对象只创建了 1 个
P2630 | 💡 复杂度对比：O(n²) vs O(n)，100 万次循环差距就是几百倍。
P2633 | StringStringBuilderStringBuffer
P2634 | 可变性❌ 不可变✅ 可变✅ 可变
P2635 | 线程安全（不可变，天然安全）❌ 不安全✅ 安全（方法加 synchronized）
P2636 | 性能拼接慢最快​略慢于 StringBuilder
P2637 | 出现版本1.01.5​1.0
P2638 | 使用场景常量、少量拼接单线程大量拼接多线程共享拼接
P2641 | StringBuilder sb = new StringBuilder();      // 默认容量16
P2642 | StringBuilder sb2 = new StringBuilder(100);  // 指定初始容量（已知长度时推荐）
P2643 | StringBuilder sb3 = new StringBuilder("abc");// 带初始内容
P2645 | sb.append("abc");          // 追加（任意类型：int/double/boolean/char[] 都行）
P2646 | sb.append(123).append(true);  // ✅ 支持链式调用（返回 this）
P2647 | sb.insert(0, "xyz");       // 在下标0插入
P2648 | sb.delete(0, 3);           // 删除 [0,3)
P2649 | sb.deleteCharAt(0);        // 删单个字符
P2650 | sb.replace(0, 3, "XXX");   // 替换 [0,3) 为 XXX
P2651 | sb.reverse();              // 反转 → 判断回文串神器
P2652 | sb.setCharAt(0, 'A');      // 改单个字符
P2653 | sb.length();               // 当前字符数
P2654 | sb.capacity();             // 当前数组容量（≥length）
P2655 | sb.toString();             // ⭐ 转回 String（最终一定要调）
P2660 | StringBuilder sb = new StringBuilder("abc");
P2662 | // ① append：添加数据（任意类型）
P2663 | sb.append(123).append(true).append('中');
P2664 | System.out.println(sb);        // abc123true中   length=11
P2666 | // ② reverse：反转内容
P2667 | System.out.println(sb.reverse());   // 中eurt321cba
P2669 | // ③ length：字符个数
P2670 | sb.reverse();                        // 转回来
P2671 | System.out.println(sb.length());     // 11
P2673 | // ④ toString：转回 String
P2674 | System.out.println(sb.toString());   // abc123true中
P2677 | StringBuilder 的四个核心方法
P2678 | 一、四个方法逐个拆解（已验证输出）
P2679 | StringBuilder sb = new StringBuilder("abc");
P2681 | // ① append：添加数据（任意类型）
P2682 | sb.append(123).append(true).append('中');
P2683 | System.out.println(sb);        // abc123true中   length=11
P2685 | // ② reverse：反转内容
P2686 | System.out.println(sb.reverse());   // 中eurt321cba
P2688 | // ③ length：字符个数
P2689 | sb.reverse();                        // 转回来
P2690 | System.out.println(sb.length());     // 11
P2692 | // ④ toString：转回 String
P2693 | System.out.println(sb.toString());   // abc123true中
P2694 | ① append(任意类型) —— 最核心
P2695 | 为什么能接"任意类型"？​ 因为它有 13 个重载，覆盖所有基本类型和对象：
P2696 | append(boolean)   append(char)     append(char[])
P2697 | append(double)    append(float)    append(int)
P2698 | append(long)      append(Object)   append(String)
P2699 | append(StringBuffer)  append(CharSequence) ...
P2700 | 👉 连 null 都能 append（变成字符串 "null"），不会报错。
P2701 | 链式调用：因为 append() 返回 this（就是自己），所以能一直点下去：
P2702 | sb.append("a").append(1).append(true);   // ✅ 推荐写法
P2703 | ② reverse() —— 反转容器内容
P2704 | 注意：它是改自己，不是返回新对象：
P2705 | StringBuilder s2 = new StringBuilder("abc");
P2706 | s2.reverse();
P2707 | System.out.println(s2 == s2.reverse());   // true ← 同一个对象
P2708 | 🔥 经典用途：判断回文串
P2709 | String s = "abcba";
P2710 | boolean ok = s.equals(new StringBuilder(s).reverse().toString());   // true
P2711 | ③ length() —— 字符个数
P2712 | new StringBuilder("abc").length();      // 3
P2713 | ⚠️ 别和 capacity() 搞混：
P2714 | new StringBuilder("abc").capacity();    // 19  ← 数组容量（16默认 + 3）
P2715 | new StringBuilder("abc").length();      // 3   ← 实际字符数
P2717 | length()
P2719 | capacity()
P2722 | 含义
P2724 | 实际字符个数
P2726 | 底层数组容量​
P2729 | 关系
P2731 | 永远 ≤ capacity
P2733 | 满了自动扩容（×2+2）
P2734 | ④ toString() —— 转回 String
P2735 | 最终一定要调，因为 StringBuilder 不能直接当 String 用：
P2736 | StringBuilder sb = new StringBuilder("abc");
P2737 | // someMethod(sb);        // ❌ 要 String 的地方传不了
P2738 | someMethod(sb.toString());  // ✅
P2739 | 二、表格没列、但同样重要的 5 个方法
P2740 | 方法
P2742 | 说明
P2744 | 示例
P2747 | insert(int offset, 任意类型)
P2749 | 在指定下标插入​
P2751 | new StringBuilder("abc").insert(1,"X") → aXbc
P2754 | delete(int start, int end)
P2756 | 删除 [start, end)，包左不包右​
P2758 | new StringBuilder("abcdef").delete(1,4) → aef
P2761 | deleteCharAt(int index)
P2763 | 删除单个字符
P2765 | new StringBuilder("abc").deleteCharAt(1) → ac
P2768 | replace(int start, int end, String s)
P2770 | 替换 [start,end)
P2772 | new StringBuilder("abcdef").replace(1,4,"X") → aXef
P2775 | setCharAt(int index, char c)
P2777 | 改单个字符
P2779 | sb.setCharAt(0,'A')
P2780 | 📌 规律：凡是带 start/end 的，全是"包左不包右"（和 substring 一致）。
P2781 | 完整链式示范：
P2782 | StringBuilder sb = new StringBuilder("Hello");
P2783 | sb.append(" World")        // "Hello World"
P2784 |   .insert(5, ",")          // "Hello, World"
P2785 |   .replace(6, 11, "Java")  // "Hello, Java"  (把"World"换成"Java")
P2786 |   .deleteCharAt(5)         // "Hello Java"
P2787 |   .reverse();              // "avaJ olleH"
P2788 | System.out.println(sb);
```
