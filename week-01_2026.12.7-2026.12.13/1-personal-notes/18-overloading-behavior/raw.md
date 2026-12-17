---
id: W01-C20-RAW
title: "方法重载与对象行为调用：Word 原文摘录"
status: 已有记录
---

# 方法重载与对象行为调用：Word 原文摘录

来源：[12.7.docx](../12.7.docx)，文档段落 P2221～P2324。
段落号由 OOXML 正文中的段落顺序计算，不是 Word 页码；空段落会计入编号。
本文件是原有材料的顺序摘录，保留正文原句，不表示其中解释或生成代码已核实，也不据此认定本人已掌握。
Word 中已有教程或工具补充语句的，也作为来源材料保留，不冒充本人独立结论。

## 原文文字（按原顺序）

```text
P2221 | 方法重载
P2222 | 同一个类中，定义了多个同名的方法，这些方法具有类似的功能
P2223 | 每个方法具有不同的参数类型和参数个数，这些同名的方法，就构成了重载关系
P2224 | 简单理解:同一个类，方法名相同，参数不同的方法，无需看返回值。
P2225 | 个数不同类型不同
P2226 | 方法一:int/方法二:intint方法一:int/方法二:double
P2227 | 顺序不同
P2228 | 方法一:int double/方法二:double int
P2230 | 方法重载（Overloading）
P2231 | 前提条件：必须在同一个类中。
P2232 | 命名要求：方法名相同，且功能类似。
P2233 | 区分关键（参数不同）：参数类型、参数个数或参数顺序必须不同（图中强调的“参数类型和参数个数”）。
P2234 | 与返回值无关：判断重载无需看返回值（即使返回值类型不同，只要参数列表相同，依然会报错）。
P2237 | public class MethodOverloadDemo {
P2238 |     public static void main(String[] args) {
P2239 |         int[] intArr = {1, 2, 3, 4, 5};
P2240 |         String[] strArr = {"Java", "Python", "C++"};
P2242 |         // 调用时方法名相同，编译器会自动匹配对应的重载方法
P2243 |         printArr(intArr);  
P2244 |         printArr(strArr); 
P2245 |     }
P2247 |     // 重载方法 1：处理 int 数组（延续你上轮的代码）
P2248 |     public static void printArr(int[] arr) {
P2249 |         System.out.print("int数组: [");
P2250 |         for (int i = 0; i < arr.length; i++) {
P2251 |             System.out.print(i == arr.length - 1 ? arr[i] : arr[i] + ", ");
P2252 |         }
P2253 |         System.out.println("]");
P2254 |     }
P2256 |     // 重载方法 2：处理 String 数组（参数类型不同）
P2257 |     public static void printArr(String[] arr) {
P2258 |         System.out.print("String数组: [");
P2259 |         for (int i = 0; i < arr.length; i++) {
P2260 |             System.out.print(i == arr.length - 1 ? arr[i] : arr[i] + ", ");
P2261 |         }
P2262 |         System.out.println("]");
P2263 |     }
P2264 |     
P2265 |     // 重载方法 3：只打印前 n 个元素（参数个数不同）
P2266 |     public static void printArr(int[] arr, int n) {
P2267 |         System.out.print("前" + n + "个元素: [");
P2268 |         for (int i = 0; i < n && i < arr.length; i++) {
P2269 |             System.out.print(i == n - 1 ? arr[i] : arr[i] + ", ");
P2270 |         }
P2271 |         System.out.println("]");
P2272 |     }
P2273 | }
P2276 | package test1;
P2278 | public class test {
P2279 |     public static void main(String[] args) {
P2280 |         // 创建老师的对象
P2281 |         teacher t = new teacher();
P2283 |         // 赋值
P2284 |         t.name = "阿玮";
P2285 |         t.age = 18;
P2287 |         // 获取老师的信息并打印在控制台上
P2288 |         System.out.println(t.name);
P2289 |         System.out.println(t.age);
P2291 |         // 相当于让老师去干活
P2292 |         t.teach();
P2293 |         t.eat();
P2294 |         t.sleep();
P2295 |         // 注：图片底部截断，此处原图可能还有调用 t.teach() 等方法的代码
P2296 |     }
P2297 | }
P2300 | package test1;
P2302 | public class teacher {
P2304 |         // 属性
P2305 |         String name;
P2306 |         int age;
P2308 |         // 行为
P2309 |         // 能干什么？方法的形式进行体现（不加static）
P2310 |         // 授课
P2311 |         public void teach() {
P2312 |             System.out.println("老师在授课");
P2313 |         }
P2315 |         // 吃饭
P2316 |         public void eat() {
P2317 |             System.out.println("老师在吃饭");
P2318 |         }
P2320 |         // 睡觉
P2321 |         public void sleep() {
P2322 |             System.out.println("老师在睡觉");
P2323 |         }
P2324 |     }
```

## 后续自由记录

本人可在此继续补充；AI 默认保留此文件不改写。
