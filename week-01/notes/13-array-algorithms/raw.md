---
id: W01-C15-RAW
title: "数组查找、极值、随机打乱与双指针去重：Word 原文摘录"
status: 已有记录
---

# 数组查找、极值、随机打乱与双指针去重：Word 原文摘录

来源：[12.7.docx](../12.7.docx)，文档段落 P1876～P2028。
段落号由 OOXML 正文中的段落顺序计算，不是 Word 页码；空段落会计入编号。
本文件是原有材料的顺序摘录，保留正文原句，不表示其中解释或生成代码已核实，也不据此认定本人已掌握。
Word 中已有教程或工具补充语句的，也作为来源材料保留，不冒充本人独立结论。

## 原文文字（按原顺序）

```text
P1876 | public static void main(String[] args) {
P1877 |     /* 需求：已知数组 [33,5,22,44,55,33]
P1878 |        键盘录入数据，查找是否存在，存在则打印首次索引并统计次数，不存在提示 */
P1879 |     
P1880 |     // 1. 静态初始化（历史：已知元素显式赋值）
P1881 |     int[] arr = {33,5,22,44,55,33};
P1882 |     
P1883 |     // 2. 键盘录入（历史：Scanner 动态获取）
P1884 |     Scanner sc = new Scanner(System.in);
P1885 |     System.out.println("请输入一个整数:");
P1886 |     int number = sc.nextInt();
P1887 |     
P1888 |     // 3. 标记与统计变量（核心技巧）
P1889 |     // boolean flag = false; // 标记是否存在（图中注释，可用 count 替代判断）
P1890 |     int count = 0;          // 统计出现次数
P1891 |     
P1892 |     // 4. 遍历查找（历史：i < arr.length 防越界，索引 0~5）
P1893 |     for (int i = 0; i < arr.length; i++) {
P1894 |         if(number == arr[i]){
P1895 |             count++;        // 统计次数
P1896 |             // 首次出现索引：可记录 int firstIndex = i; 或如图直接打印
P1897 |             // System.out.println(i); // 图中注释：打印首次索引后 break
P1898 |             // flag = true; 
P1899 |             // break;       // 若只需首次索引，找到即终止（优化性能）
P1900 |         }
P1901 |     }
P1902 |     
P1903 |     // 5. 结果判断（边界处理）
P1904 |     /* if(flag){ ... } */   // 原注释：用 flag 判断
P1905 |     if(count == 0){
P1906 |         System.out.println("该数据不存在");
P1907 |     } else {
P1908 |         // 存在时：可输出首次索引（需额外变量记录）及次数
P1909 |         System.out.println("出现次数: " + count);
P1910 |     }
P1911 | }
P1913 | public static void main(String[] args) {
P1914 |     /*
P1915 |     需求：已知数组元素为 (33,5,22,44,55)
P1916 |     请找出数组中的最大值并打印在控制台
P1917 |     */
P1919 |     // 1. 创建数组
P1920 |     int[] arr = {33, 5, 22, 44, 55};
P1922 |     // 2. 定义一个变量(擂台)，默认记录第一个值
P1923 |     int max = arr[0];
P1925 |     // 3. 让后面的人依次跟擂台的人比较一下
P1926 |     for (int i = 1; i < arr.length; i++) {
P1927 |         // 判断
P1928 |         if (max < arr[i]) {
P1929 |             max = arr[i];
P1930 |         }
P1931 |     }
P1933 |     // 4. 输出max
P1934 |     System.out.println(max); // 输出：55
P1935 | }
P1938 | public static void main(String[] args) {
P1939 |     /*
P1940 |     思路：
P1941 |     第一步：0索引上的数据，跟随机位置上的数据交换
P1942 |     第二步：从第二步开始，重复上面的过程
P1943 |     */
P1945 |     // 1. 定义数组
P1946 |     int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
P1947 |     Random r = new Random();
P1949 |     // 2. 遍历数组（每个位置都重新随机交换）
P1950 |     for (int i = 0; i < arr.length; i++) {
P1951 |         // i : 索引 -> arr[i]:元素
P1952 |         // 获取一个随机的索引
P1953 |         int randomIndex = r.nextInt(arr.length); 
P1954 |         
P1955 |         // 拿着i上的元素，跟随机索引上的数据进行交换
P1956 |         int temp = arr[i];
P1957 |         arr[i] = arr[randomIndex];
P1958 |         arr[randomIndex] = temp;
P1959 |     }
P1961 |     // 3. 遍历数组，输出结果
P1962 |     for (int i = 0; i < arr.length; i++) {
P1963 |         System.out.println(arr[i]);
P1964 |     }
P1965 | }
P1967 | 这是一道经典的力扣算法题（对应力扣 26. 删除有序数组中的重复项），核心解法是双指针（快慢指针）。结合你之前学习的数组遍历、交换、极值等一维数组知识，以下是详细解析与代码落地：
P1968 | 核心逻辑与图示解析
P1969 | 前提：数组是递增有序的，这意味着相同的元素必然相邻，只需向后比对即可。
P1970 | 慢指针（slow）：指向“有效不重复序列”的下一个存入位置（初始在索引 0）。
P1971 | 快指针（fast）：负责向前探测，寻找不重复的新数据（初始在索引 1）。
P1972 | 判断逻辑：
P1973 | 相等（arr[slow] == arr[fast]）：快指针遇到重复值，慢指针不动，快指针继续往后找（舍弃重复数据）。
P1974 | 不等（真实逻辑）：快指针找到了新值，慢指针前进一步（slow++），并将快指针的值赋给慢指针位置（arr[slow] = arr[fast]），完成有效存入。
P1975 | 最终长度：慢指针索引 +1 即为去重后的新长度（图中 1, 2, 3 占据前 3 位，长度为 3）。
P1977 | public static void main(String[] args) {
P1978 |     // 1. 定义数组（递增有序，含重复）
P1979 |     int[] arr = {1, 1, 2, 2, 2, 2, 3, 3, 3, 3};
P1980 |     
P1981 |     // 2. 定义双指针
P1982 |     int slow = 0; // 慢指针：记录不重复元素的有效存入位置
P1983 |     int fast = 1; // 快指针：从第二个元素开始探测
P1984 |     
P1985 |     // 3. 利用循环移动快慢指针
P1986 |     while (fast < arr.length) {
P1987 |         // 判断两个指针指向的数据是否相同
P1988 |         if (arr[slow] == arr[fast]) {
P1989 |             // 相等：fast 是重复值，舍弃，仅 fast 前进
P1990 |             fast++;
P1991 |         } else {
P1992 |             // 不等：找到新不重复值，slow 前进并赋值存入
P1993 |             slow++;
P1994 |             arr[slow] = arr[fast];
P1995 |             fast++;
P1996 |         }
P1997 |     }
P1998 |     
P1999 |     // 4. 输出结果（有效长度为 slow + 1）
P2000 |     for (int i = 0; i <= slow; i++) {
P2001 |         System.out.print(arr[i] + " "); // 输出：1 2 3
P2002 |     }
P2003 | }
P2005 | 核心流程：fast 负责扫描，slow 负责保留唯一值。相等时 fast 独走（跳过重复），不等时 slow 前移并接收 fast 的值。最终有效区间为 [0, slow]，长度 slow + 1。
P2007 | // 1. 定义指针（同历史：slow存有效位，fast探测）
P2008 | int slow = 0;
P2009 | int fast = 1;
P2011 | // 2. 循环移动（边界 fast < arr.length 防越界，同历史心法）
P2012 | while (fast < arr.length) {
P2013 |     // 判断：这里用了 != （不等）
P2014 |     if (arr[slow] != arr[fast]) {
P2015 |         slow++;                  // 不等：慢指针前进，腾出位置
P2016 |         arr[slow] = arr[fast];   // 不等：快指针新值存入（正确去重核心）
P2017 |     }
P2018 |     fast++; // 无论等不等，fast都前进（相等时仅fast走，舍弃重复；不等时已赋值）
P2019 | }
P2021 | // 3. 输出（有效索引 0~slow，长度 slow+1，同历史 i <= slow）
P2022 | for (int i = 0; i <= slow; i++) {
P2023 |     System.out.print(arr[i] + " ");
P2024 | }
P2025 | // 最终输出：1 2 3 （成功去重）
```

## 后续自由记录

本人可在此继续补充；AI 默认保留此文件不改写。
