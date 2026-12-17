---
id: W02-C19-RAW
title: "ArrayList、泛型和删除重载"
status: 已有记录
---

# ArrayList、泛型和删除重载 · 原文

[12.14.docx](../12.14.docx)　P2790～P2928 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch14)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P2790 | 集合Arraylist
P2791 | 数组:是一种容器，可以用来存储同种数据类型的多个值
P2792 | ArrayList()创建一个长度为0的集合
P2794 | ArrayList 的增删改查（CRUD）核心 8 法
P2796 | 分类方法返回值说明
P2797 | 增​boolean add(E e)永远 true​尾部追加
P2798 | void add(int index, E e)无在指定下标插入，后面的元素集体后移
P2799 | 删​boolean remove(Object o)是否删成功按内容删，只删第一个匹配项
P2800 | E remove(int index)被删的元素按下标删，后面的元素集体前移
P2801 | 改​E set(int index, E e)被替换的旧值​原地替换，不改变长度
P2802 | 查​E get(int index)元素按下标取
P2803 | int size()元素个数⚠️ 不是容量
P2804 | 必考坑点（表格里完全没体现）
P2805 | ⚠️ 坑 1：remove 的两个重载 —— 这是 ArrayList 第一大坑
P2806 | boolean remove(Object o)   // 按内容删
P2807 | E       remove(int index)  // 按下标删
P2808 | 在 ArrayList<Integer> 上会打架，实测：
P2809 | ArrayList<Integer> nums = new ArrayList<>();   // [1, 2, 3]
P2810 | nums.add(1); nums.add(2); nums.add(3);
P2812 | nums.remove(1);                       // 返回 2 → 剩下 [1, 3]  ← 当成下标！
P2813 | nums.remove(Integer.valueOf(1));      // 返回 true → 剩下 [3] ← 才算按内容
P2814 | 👉 Java 优先匹配 remove(int)，因为不需要自动装箱。想按内容删 Integer，必须自己装箱成 Integer.valueOf(x) 或 new Integer(x)。
P2815 | 这是笔试最爱出的陷阱题，没有之一。
P2816 | ⚠️ 坑 2：add(int index, E e) 的 index 不能越界
P2817 | list.add(0, "x");      // ✅ 下标 0 ~ size() 都合法（等于 size() 就是尾部追加）
P2818 | list.add(99, "x");     // ❌ IndexOutOfBoundsException
P2819 | 注意：加元素的 index 允许等于 size()（尾部插），但 get/set/remove(index) 只允许 0 ~ size()-1。
P2820 | ⚠️ 坑 3：越界一律抛 IndexOutOfBoundsException
P2821 | empty.get(0);        // ❌ IndexOutOfBoundsException（空集合必炸）
P2822 | empty.remove(0);     // ❌ 同上
P2823 | 👉 删之前先判断​ !list.isEmpty() 或 list.size() > 0。
P2824 | ⚠️ 坑 4：remove(Object) 删不存在的元素 = 返回 false，不报错
P2825 | list.remove("不存在");   // false，集合原封不动
P2826 | 和 get 越界直接崩相比，这个很"温柔"，别搞混。
P2827 | ⚠️ 坑 5：size() ≠ 容量
P2828 | new ArrayList<>().size();        // 0 ← 元素个数，不是容量
P2830 | size()
P2832 | capacity（内部）
P2835 | 含义
P2837 | 实际元素个数​
P2839 | 底层 Object[] 长度
P2842 | 能否直接拿
P2844 | ✅ size()
P2846 | ❌ 无公开方法（反射才行）
P2849 | 默认初始
P2851 | 0
P2853 | 10（JDK8+ 懒加载，首次 add 才建数组）
P2856 | 扩容
P2858 | —
P2860 | 旧容量 × 1.5（oldCap + (oldCap>>1)）
P2861 | 对比 StringBuilder 是 ×2+2，ArrayList 是 ×1.5 —— 两个扩容公式别记混。
P2864 | list.isEmpty();              // 判断是否为空（比 size()==0 语义更清晰）
P2865 | list.contains("a");          // 是否包含，内部走 equals()
P2866 | list.indexOf("a");           // 第一次出现的下标，没有返回 -1
P2867 | list.lastIndexOf("a");       // 最后一次的下标
P2868 | list.clear();                // ⭐ 清空所有元素（size 变 0，但容量不释放）
P2869 | list.toArray();              // → Object[]  （想拿 String[] 用 toArray(new String[0])）
P2870 | list.addAll(otherList);      // 把另一个集合全加进来
P2871 | list.subList(0, 2);          // ⚠️ 包左不包右，且返回的是【视图】，改它会影响原 list
P2872 | list.sort(Comparator...);    // JDK8+ 排序
P2873 | list.forEach(System.out::println);   // JDK8+ 遍历
P2874 | list.trimToSize();           // 把容量压到 size，省内存
P2877 | 数组 int[]ArrayList​LinkedList
P2878 | 长度固定可变（自动扩容）可变
P2879 | 下标访问O(1)O(1)​O(n)
P2880 | 中间插入/删除不支持O(n)（要搬移）O(1)（改指针）
P2881 | 存储类型只能一种只能引用类型（泛型）引用类型
P2882 | 线程安全—❌❌
P2884 | 用「无泛型的 ArrayList」证明：集合可以装任意类型的对象。
P2885 | // 1.创建一个长度为0的ArrayList集合
P2886 | ArrayList list = new ArrayList();     // ← 没写 <泛型>，叫"裸类型"
P2887 | list.add("abc");                      // String
P2888 | list.add(new Student("张三", 18));     // 自定义类
P2889 | list.add(new Teacher("李四", 19));
P2890 | list.add(new Cat("小猫", "白色"));
P2891 | list.add(new Dog("小狗", "黑色"));
P2892 | System.out.println(list);
P2893 | 实际输出（toString 已重写时）：
P2894 | [abc, Student{name='张三', age=18}, Teacher{name='李四', age=19}, Cat{name='小猫', color='白色'}, Dog{name='小狗', color='黑色'}]
P2895 | 💡 为什么能打印出对象内容而不是 Cat@15db9742？​ 因为 IDEA 自动生成的 record/lombok/@Data 或手写的 toString() 生效了。图中 Cat( name = "小猫", color = "白色") 这种显示，是 IDEA 调试视图的渲染，真实 toString() 一般是 Cat{name='小猫', color='白色'}。
P2896 | 如果没重写 toString()，打印出来就是一堆哈希码：
P2897 | [abc, com.itheima.Student@15db9742, com.itheima.Teacher@6d06d69c, ...]
P2899 | 注释里的那个问题，就是本节考点
P2900 | 问题：能判断集合中能存储什么类型的元素吗？
P2901 | 答案：不能。
P2902 | ArrayList list = new ArrayList();   // 没写 <E>
P2903 | 情况
P2905 | 能判断类型吗
P2907 | 后果
P2910 | 不写泛型（裸类型）
P2912 | ❌ 不能，默认当成 Object
P2914 | 任意对象都能塞进去，取出来得强转，容易 ClassCastException
P2917 | 写了泛型​ ArrayList<Student>
P2919 | ✅ 能，编译期就限死​
P2921 | 塞错类型直接编译报错，取出来不用强转
P2922 | // ✅ 推荐：限定类型
P2923 | ArrayList<Student> list = new ArrayList<>();
P2924 | list.add(new Student("张三", 18));
P2925 | list.add("abc");          // ❌ 编译报错！编译期就拦住了
P2926 | Student s = list.get(0);  // ✅ 不用强转
P2927 | 📌 注释里那句「如果没有进行限定，此时集合里可以存储任意数据类型的数据」——完全正确，这就是泛型存在的意义。
```
