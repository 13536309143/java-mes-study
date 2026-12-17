---
id: W02-C08-RAW
title: "静态字段、工具类与状态共享"
status: 已有记录
---

# 静态字段、工具类与状态共享 · 原文

[12.14.docx](../12.14.docx)　P0315～P0509 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch03)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P0315 | 面向对象进阶
P0316 | static 关键字
P0317 | static:表示静态，是Java的修饰符，用来修饰(成员变量/成员方法)
P0318 | static关键字修饰成员变量
P0319 | 特点:叫做静态变量，被该类所有对象共享
P0321 | 维度实例变量（无 static）静态变量（有 static）
P0322 | 归属属于对象，每个对象一份属于类，全类只有一份
P0323 | 内存位置堆内存的对象里方法区（JDK8+ 元空间旁的静态区）
P0324 | 创建时机new 对象时才诞生类加载时就诞生
P0325 | 访问方式只能靠对象 stu1.name推荐用类名 Student.teacherName
P0326 | 生命周期对象被回收就消失程序结束才消失
P0328 | 堆内存                          方法区/静态区
P0329 | ┌──────────────┐
P0330 | │ stu1         │
P0331 | │  name=小诗诗  │
P0332 | │  age=19      │        ┌────────────────────┐
P0333 | └──────────────┘        │ Student.teacherName│
P0334 |                         │    = "小变老师"     │
P0335 | ┌──────────────┐        └────────────────────┘
P0336 | │ stu2         │                 ↑
P0337 | │  name=小丹丹  │─────────────────┘
P0338 | │  age=20      │      两个对象都指向同一份数据
P0339 | └──────────────┘
P0340 | public class Student {
P0341 |     String name; // 姓名
P0342 |     int age; // 年龄
P0344 |     // 一个的学生共享一个老师
P0345 |     static String teacherName; // 老师的名字
P0346 | }
P0348 | public class StaticVariableTest {
P0349 |     public static void main(String[] args) {
P0351 |         // 创建第一个学生对象
P0352 |         Student stu1 = new Student();
P0353 |         stu1.name = "小诗诗";
P0354 |         stu1.age = 19;
P0355 |         stu1.teacherName = "小变老师";
P0357 |         // 创建第二个学生对象
P0358 |         Student stu2 = new Student();
P0359 |         stu2.name = "小丹丹";
P0360 |         stu2.age = 20;
P0362 |         // 输出打印
P0363 |         System.out.println(stu1.name + "，" + stu1.age + "，" + stu1.teacherName);
P0364 |         System.out.println(stu2.name + "，" + stu2.age + "，" + stu2.teacherName);
P0365 |     }
P0366 | }
P0368 | 小诗诗，19，小变老师
P0369 | 小丹丹，20，小变老师
P0372 | 只要有一个对象修改了静态变量，其他对象再次访问的时候就是修改之后的结果
P0373 | // 最初都是小雯老师上课
P0374 | Student.teacherName = "小雯老师";
P0376 | Student stu1 = new Student();
P0377 | stu1.name = "小诗诗";
P0378 | stu1.age = 19;
P0380 | Student stu2 = new Student();
P0381 | stu2.name = "小丹丹";
P0382 | stu2.age = 20;
P0383 | stu2.teacherName = "阿伟老师";   // ← 关键：通过 stu2 改了共享数据
P0385 | 小诗诗，19，阿伟老师
P0386 | 小丹丹，20，阿伟老师
P0388 | 堆内存                          静态区（只有一份）
P0389 |   ┌────────────┐
P0390 |   │   stu1     │
P0391 |   │ name=小诗诗 │ ──────┐
P0392 |   │ age=19     │       │
P0393 |   └────────────┘       │     ┌────────────────────┐
P0394 |                        ├────→│ teacherName        │
P0395 |   ┌────────────┐       │     │ "小雯" → "阿伟"     │
P0396 |   │   stu2     │       │     └────────────────────┘
P0397 |   │ name=小丹丹 │ ──────┘              ↑
P0398 |   │ age=20     │────────────────────────┘
P0399 |   └────────────┘     stu2 改的就是这块公共区域
P0402 | stu2.teacherName = "阿伟老师";    // 能跑，但语义误导：看着像只改了 stu2
P0403 | Student.teacherName = "阿伟老师"; // ✅ 正解，一眼看出"这是改全班的"
P0405 | ✅ 好处：想让所有对象同步变化时，一次赋值全员生效（老师换人、配置切换、全局计数器）。
P0406 | ❌ 风险：如果这数据本该是每个对象独有的，用 static 就会互相串数据，且 bug 极难排查——因为改它的地方可能藏在任何一个对象的方法里。
P0409 | static静态变量小结
P0410 | 特点:
P0411 | 该变量叫做静态变量，被这个类所有对象共享
P0412 | 不属于对象，属于类
P0413 | 随着类的加载而加载，优先于对象而存在
P0414 | 调用方式:
P0415 | 方式一:类名调用(推荐)
P0416 | 方式二:对象名调用
P0417 | 特点:
P0418 | static修饰的方法叫做静态方法
P0419 | 该方法多用在测试类和工具类中
P0420 | Javabean类中很少会用
P0421 | static 的一个重要应用：工具类
P0422 | 普通类（如 Student）工具类（如 ArrayUtil）
P0423 | 描述一类事物，有属性不描述事物，没有成员变量​
P0424 | 需要 new 出对象才能用方法全是 static，类名直接调​
P0425 | 有 main 方法做测试没有 main 方法，被别人调用
P0426 | stu1.getName()ArrayUtil.getMax(arr)
P0428 | 工具类：ArrayUtil.java
P0429 | public class ArrayUtil {
P0431 |     // 1. 构造方法私有化：禁止外界创建对象
P0432 |     private ArrayUtil() {
P0433 |     }
P0435 |     // 2. 遍历数组
P0436 |     public static void printArray(int[] arr) {
P0437 |         if (arr == null) {
P0438 |             System.out.println("[]");
P0439 |             return;
P0440 |         }
P0441 |         System.out.print("[");
P0442 |         for (int i = 0; i < arr.length; i++) {
P0443 |             System.out.print(i == arr.length - 1 ? arr[i] : arr[i] + ", ");
P0444 |         }
P0445 |         System.out.println("]");
P0446 |     }
P0448 |     // 3. 求最大值
P0449 |     public static int getMax(int[] arr) {
P0450 |         int max = arr[0];               // 先假设第 1 个元素最大
P0451 |         for (int i = 1; i < arr.length; i++) {
P0452 |             if (arr[i] > max) {
P0453 |                 max = arr[i];           // 遇到更大的就替换
P0454 |             }
P0455 |         }
P0456 |         return max;
P0457 |     }
P0459 |     // 4. 求最小值
P0460 |     public static int getMin(int[] arr) {
P0461 |         int min = arr[0];
P0462 |         for (int i = 1; i < arr.length; i++) {
P0463 |             if (arr[i] < min) {
P0464 |                 min = arr[i];
P0465 |             }
P0466 |         }
P0467 |         return min;
P0468 |     }
P0469 | }
P0470 | 测试类：UtilTest.java
P0471 | public class UtilTest {
P0472 |     public static void main(String[] args) {
P0473 |         int[] arr = {1, 2, 3, 4, 5};
P0475 |         // 直接用【类名.方法名】调用，不用 new
P0476 |         ArrayUtil.printArray(arr);
P0477 |         System.out.println("最大值：" + ArrayUtil.getMax(arr));
P0478 |         System.out.println("最小值：" + ArrayUtil.getMin(arr));
P0479 |     }
P0480 | }
P0482 | [1, 2, 3, 4, 5]
P0483 | 最大值：5
P0484 | 最小值：1
P0487 | /** 求平均值，保留两位小数 */
P0488 |     public static double getAverage(int[] arr) {
P0489 |         if (arr == null || arr.length == 0) {
P0490 |             return 0.0;
P0491 |         }
P0492 |         double sum = 0;                       // 用 double 接，避免溢出和整数除法
P0493 |         for (int i = 0; i < arr.length; i++) {
P0494 |             sum = sum + arr[i];
P0495 |         }
P0496 |         return Double.parseDouble(String.format("%.2f", sum / arr.length));
P0499 |         // 创建一个数组
P0500 |         int[] arr2 = {1, 2, 3, 4, 7};
P0501 |         // ctrl + alt + v 自动生成左边的接收变量
P0502 |         double avg = ArrayUtil.getAverage(arr2);
P0503 |         System.out.println(avg);
P0505 | 静态只能调用静态，非静态可以调用所有，静态方法无 this。
```
