---
id: W01-C01
title: "第一个 Java 程序、注释与关键字"
status: 待本人复核
mastery: 待验证
updated: 2026-12-14
source: ../../1、自己笔记/01-first-program/raw.md
---

# 第一个 Java 程序、注释与关键字

> 顺序依据：[12.7.docx](../../1、自己笔记/12.7.docx) P0001～P0048；[原文摘录](../../1、自己笔记/01-first-program/raw.md)。
> “原文整理”归纳来源材料，“AI 补充／校正”是本轮新增解释。示例运行属于 AI 核对，不代表本人已经独立掌握。

## 本章要解决的问题

看懂最小 Java 程序的结构，分清源文件、编译结果、程序入口和控制台输出。

原文覆盖：原文从 IDEA 运行 HelloWorld 开始，接着介绍注释，以及 package、class、main 和 println。

## 核心概念

### 原文整理：从外到内读程序

```java
package wjj.test;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```

- `package wjj.test;` 声明包名。原文中的包由 IDEA 创建，但它仍是 Java 源码的一部分，也能手写。
- `public class HelloWorld` 声明类。常规项目里，公共顶层类 `HelloWorld` 对应 `HelloWorld.java`。
- `main` 是本例入口；`String[] args` 接收启动参数。本周先掌握完整写法，不需要把每个修饰符展开到继承体系。
- `{}` 确定代码块范围；本例里的 `println` 语句按顺序执行。
- `System.out.println` 输出后换行，`System.out.print` 不自动换行。

### AI 补充：编译与运行是两步

`HelloWorld.java → javac 编译 → HelloWorld.class → java 启动 JVM 执行`。
JDK 提供编译器等开发工具和运行能力；JVM 执行字节码。IDEA 是编辑、构建和调试工具，不替代 JDK。
编译错误先改源码；运行时异常则结合异常类型、类名和行号检查。

### 原文整理与补充：注释和命名

`//` 到本行末尾是单行注释，`/* ... */` 是多行注释，`/** ... */` 常用于文档注释。
多行注释不能直接嵌套。注释用于解释意图，不能替代实际运行验证。
`class`、`public`、`static`、`void` 是关键字；`main`、`String`、`System` 并非关键字。
类名习惯用大驼峰，变量和方法名用小驼峰；命名规范与编译是否合法要分开理解。

## 示例与实践

原练习：[HelloWorld.java](../../3、练习代码/HelloWorld/src/wjj/test/HelloWorld.java)、[Demo.java](../../3、练习代码/HelloWorld/src/wjj/test/Demo.java)。
两者已由 AI 在 JDK 21 下编译运行，输出分别为 `Hello World` 和多行打印结果。

从仓库根目录执行以下命令，不写入原 IDEA 的 `out/`：

```powershell
New-Item -ItemType Directory -Force week-01_2026.12.7-2026.12.13/3、练习代码/build/week-01-manual | Out-Null
javac --release 21 -encoding UTF-8 -d week-01_2026.12.7-2026.12.13/3、练习代码/build/week-01-manual week-01_2026.12.7-2026.12.13/3、练习代码/HelloWorld/src/wjj/test/HelloWorld.java
java -cp week-01_2026.12.7-2026.12.13/3、练习代码/build/week-01-manual wjj.test.HelloWorld
```

`-d` 指定字节码输出目录；`-cp` 指定类路径；运行时用包含包名的类名，不加 `.java` 或 `.class`。
独立练习：自己更改一行输出，再分别用命令行和 IDE 运行，并在 IDE 观察断点处的变量。

## 常见误区与纠正

原文“所有代码都写在类的大括号里”只适合解释本例的类体；`package`、`import` 正在类体外。
`main` 的存在不把一个类变成 Java 语言中的特殊“测试类”；它只是这个练习的启动入口。

## 我的理解与未解决问题

本人可以在阅读与实践后补充自己的解释。以下是 AI 建议核对的问题，不代写本人学习经历：

- 不依赖 IDEA，能说明 `.java` 和 `.class` 分别是什么吗？
- AI 建议：故意把公共类名与文件名改成不一致，观察编译器指出的位置。

## 自测与验证

- [ ] 能不看资料解释本章核心概念（待本人确认）。
- [ ] 能独立完成本章练习，并解释至少一种边界情况（待本人确认）。
- [ ] 已核对原文与 AI 纠正的差异（待本人确认）。

AI 执行的编译、样例与边界检查统一记录在[练习核对记录](../practice-review.md)。
本章未给出运行证据的片段按“解释性示例或待本人练习”理解，不计为已经执行。

## 来源与整理记录

- [原文摘录](../../1、自己笔记/01-first-program/raw.md)与原 Word，段落范围见本章开头；原 Word 保留不变。
- [JLS 21 §3.7～3.9：注释、标识符与关键字](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.7)。适用 Java 21；核对日期：2026-12-11。
- 2026-12-11：按 Word 实际知识点顺序整理本章，补充概念、最小示例和边界说明；与本章相关的纠正见“核心概念”“常见误区与纠正”。
- 检查：本轮统一核对本地链接、元数据与章节编号；代码运行范围见练习核对记录。本人掌握程度仍待本人确认。
- 2026-12-14：按周调整导航与练习路径，保留原文与既有核对记录。

[本周目录](../README.md)
