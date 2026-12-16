---
id: W01-C07
title: "Scanner 键盘录入与输入校验"
status: 待本人复核
mastery: 待验证
updated: 2026-12-14
source: ../../1、自己笔记/04-scanner-input/raw.md
---

# Scanner 键盘录入与输入校验

> 顺序依据：[12.7.docx](../../1、自己笔记/12.7.docx) P0363～P0496；[原文摘录](../../1、自己笔记/04-scanner-input/raw.md)。
> “原文整理”归纳来源材料，“AI 补充／校正”是本轮新增解释。示例运行属于 AI 核对，不代表本人已经独立掌握。

## 本章要解决的问题

把控制台文本变成程序数据，并在错误输入后继续接收下一次输入。

原文覆盖：原文以“找到 Scanner 并让它干活”说明录入整数、小数、字符串，随后练习求和与公式输入。

## 核心概念

### 原文整理：导入、创建、读取

```java
import java.util.Scanner;
// 以下语句写在方法体中
Scanner scanner = new Scanner(System.in);
int count = scanner.nextInt();
```

`import` 让源码可以使用简写类名，不是“安装 Scanner”。`System.in` 是标准输入；一个控制台练习通常复用一个 Scanner。

| 方法 | 读取含义 | 常见问题 |
|---|---|---|
| `nextInt()` | 下一个整数 token | `abc` 或超出 int 范围会失败 |
| `nextDouble()` | 下一个可解析为 double 的 token | 仍需检查业务范围和有限性 |
| `next()` | 下一个非空白 token | 不能读取带空格的完整一句话 |
| `nextLine()` | 当前行剩余文本 | 前一次 token 读取可能留下换行 |

### AI 补充：解析合法不等于业务合法

晶圆数量 `-3` 能解析为整数，但不符合“必须大于 0”的教学规则。
`hasNextInt()` 可先判断下个 token；判断失败后必须消费非法 token，否则循环会反复读同一份错误输入。
另外要区分“输入不合法”和“输入流已经结束”，EOF 后不应无限重试。

整行读取再 `trim()`、`Integer.parseInt()`，能统一处理空行、非数字和整数溢出。
补充示例用一小段 `try/catch` 处理解析错误；异常体系将在后续章节系统学习。

### AI 补充：关闭谁创建的输入源

关闭包装 `System.in` 的 Scanner 也会关闭底层输入。独立程序结束时可以关闭；共享工具方法不要随手关闭传入的 Scanner。
不要在一个程序里创建多个 Scanner 争用同一个 `System.in`。

## 示例与实践

原练习：[Demo7.java](../../3、练习代码/HelloWorld/src/wjj/test/Demo7.java)、[Demo8.java](../../3、练习代码/HelloWorld/src/wjj/test/Demo8.java)。
AI 运行 `Demo7`，输入 10、20，最后得到 30；输入 `abc` 时出现 `InputMismatchException`。
`Demo8` 输入正常数据可以计算，身高输入 0 时产生 `Infinity`，说明仍缺业务检查。

AI 补充：[InputValidationDemo.java](../../3、练习代码/supplements/src/study/week01/InputValidationDemo.java)。
该示例逐行读取，拒绝空行、非数字、超出 int 范围、0 与负数，接受后仍可继续输入，并支持 `q` 与 EOF 退出。
具体运行结果见[练习核对记录](../practice-review.md)。

## 常见误区与纠正

不能只把 `nextInt()` 包进无限循环，却不消费非法输入。
`nextInt()` 后立即 `nextLine()` 读到空文本，通常是剩余换行，不是 Scanner 随机失效。
`double` 可出现 `NaN` 与无穷大；若用于必须是有限正数的教学输入，可检查 `Double.isFinite(value) && value > 0`。

## 我的理解与未解决问题

本人可以在阅读与实践后补充自己的解释。以下是 AI 建议核对的问题，不代写本人学习经历：

- 为什么输入 -3 与 abc 应归为两种不同的错误？
- AI 建议：连续输入空行、abc、0、-1、25、q，说明每一步程序为什么能继续或退出。

## 自测与验证

- [ ] 能不看资料解释本章核心概念（待本人确认）。
- [ ] 能独立完成本章练习，并解释至少一种边界情况（待本人确认）。
- [ ] 已核对原文与 AI 纠正的差异（待本人确认）。

AI 执行的编译、样例与边界检查统一记录在[练习核对记录](../practice-review.md)。
本章未给出运行证据的片段按“解释性示例或待本人练习”理解，不计为已经执行。

## 来源与整理记录

- [原文摘录](../../1、自己笔记/04-scanner-input/raw.md)与原 Word，段落范围见本章开头；原 Word 保留不变。
- [Java 21 Scanner API：token、读取方法与 close](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Scanner.html)。适用 Java 21；核对日期：2026-12-11。
- 2026-12-11：按 Word 实际知识点顺序整理本章，补充概念、最小示例和边界说明；与本章相关的纠正见“核心概念”“常见误区与纠正”。
- 检查：本轮统一核对本地链接、元数据与章节编号；代码运行范围见练习核对记录。本人掌握程度仍待本人确认。
- 2026-12-14：按周调整导航与练习路径，保留原文与既有核对记录。

[本周目录](../README.md)
