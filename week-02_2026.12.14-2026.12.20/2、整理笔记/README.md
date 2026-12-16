# 第 02 周 · 面向对象、字符串、集合与项目

**第 02 周　2026.12.14-2026.12.20**

[总目录](../../README.md) · [上一周](../../week-01_2026.12.7-2026.12.13/2、整理笔记/README.md) · [下一周](../../week-03_2026.12.21-2026.12.27/2、整理笔记/README.md) · [学习进度](../../week-01_2026.12.7-2026.12.13/2、整理笔记/学习资料/progress.md)

[原始笔记](../1、自己笔记/README.md) · [周计划](plan.md) · [个人复盘](../1、自己笔记/review.md) · [练习代码](../3、练习代码/README.md) · [完整代码](../4、完整代码/README.md)

[逐例讲义](逐例讲义.html) · [Markdown 讲义](逐例讲义.md) · [分集对照](分集对照.md) · [源码核对与勘误](practice-review.md) · [周总结](周总结.md) · [周总结 Word](周总结.docx)

[11 章 Word 合订版](Java学习笔记.docx) · [完整讲义](Java学习笔记.md) · [两周回顾](java-two-weeks.md) · [课程总表](Java149.md)

从同一个学生的年龄和体重变化，读到三个角色共用的 work 方法，再追踪注册、加点与一轮结算。19 章原文及整理稿、23 个复现实例待本人复核。项目第 145 集扩展未见实现。原计划的制造知识与业务模型仍待验收。

## 章节目录

<!-- chapters:start -->
| 顺序 | 主题 | 原始材料 | 规范笔记 | 对照 |
|---|---|---|---|---|
| 01 | 封装与数据校验 | [原稿](../1、自己笔记/01-encapsulation/raw.md) | [整理稿](01-encapsulation/note.md) | [第 88–89 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=88) |
| 02 | this、构造方法与对象引用 | [原稿](../1、自己笔记/02-this-constructor/raw.md) | [整理稿](02-this-constructor/note.md) | [第 90–96 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=90) |
| 03 | 静态字段、工具类与状态共享 | [原稿](../1、自己笔记/03-static-tools/raw.md) | [整理稿](03-static-tools/note.md) | [第 97–100 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=97) |
| 04 | final 与枚举的使用边界 | [原稿](../1、自己笔记/04-final-enum/raw.md) | [整理稿](04-final-enum/note.md) | [第 101–103 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=101) |
| 05 | 继承、重写与构造顺序 | [原稿](../1、自己笔记/05-inheritance/raw.md) | [整理稿](05-inheritance/note.md) | [第 104–111 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=104) |
| 06 | 哪些成员能继承，哪些能访问 | [原稿](../1、自己笔记/06-access-control/raw.md) | [整理稿](06-access-control/note.md) | [第 112–113 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=112) |
| 07 | 多态、字段隐藏与安全转型 | [原稿](../1、自己笔记/07-polymorphism/raw.md) | [整理稿](07-polymorphism/note.md) | [第 114–116 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=114) |
| 08 | 抽象类与接口的分工 | [原稿](../1、自己笔记/08-abstract-interface/raw.md) | [整理稿](08-abstract-interface/note.md) | [第 117–120 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=117) |
| 09 | 嵌套类、匿名内部类与 Lambda | [原稿](../1、自己笔记/09-nested-classes/raw.md) | [整理稿](09-nested-classes/note.md) | [第 121–124 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=121) |
| 10 | 读 API、导包与随机数的范围 | [原稿](../1、自己笔记/10-api-random/raw.md) | [整理稿](10-api-random/note.md) | [第 125 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=125) |
| 11 | String 的创建、比较与遍历 | [原稿](../1、自己笔记/11-string-equality/raw.md) | [整理稿](11-string-equality/note.md) | [第 126–127 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=126) |
| 12 | 查找、截取、替换与清理文本 | [原稿](../1、自己笔记/12-string-operations/raw.md) | [整理稿](12-string-operations/note.md) | [第 128 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=128) |
| 13 | StringBuilder 与字符算法 | [原稿](../1、自己笔记/13-string-builder/raw.md) | [整理稿](13-string-builder/note.md) | [第 129–132 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=129) |
| 14 | ArrayList、泛型和删除重载 | [原稿](../1、自己笔记/14-array-list/raw.md) | [整理稿](14-array-list/note.md) | [第 133–134 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=133) |
| 15 | 综合项目：从主菜单到结算 | [原稿](../1、自己笔记/15-project/raw.md) | [整理稿](15-project/note.md) | [第 135–145 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=135) |
| 16 | Math、质数与自幂数 | [原稿](../1、自己笔记/16-math/raw.md) | [整理稿](16-math/note.md) | [第 146 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=146) |
| 17 | 数组复制、计时与对象相等 | [原稿](../1、自己笔记/17-system-object/raw.md) | [整理稿](17-system-object/note.md) | [第 147 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=147) |
| 18 | 包装类、拆箱与字符串解析 | [原稿](../1、自己笔记/18-wrappers/raw.md) | [整理稿](18-wrappers/note.md) | [第 148 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=148) |
| 19 | 大整数与十进制精确计算 | [原稿](../1、自己笔记/19-big-numbers/raw.md) | [整理稿](19-big-numbers/note.md) | [第 149 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=149) |
<!-- chapters:end -->
