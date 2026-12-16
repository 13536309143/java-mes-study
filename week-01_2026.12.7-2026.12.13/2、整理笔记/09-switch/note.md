---
id: W01-C12
title: "switch 语句、表达式与 yield"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/09-switch/raw.md
---

# switch 语句、表达式与 yield

> 顺序依据：[12.7.docx](../../1、自己笔记/12.7.docx) P1243～P1455；[原文摘录](../../1、自己笔记/09-switch/raw.md)。
> “原文整理”归纳来源材料，“AI 补充／校正”是本轮新增解释。示例运行属于 AI 核对，不代表本人已经独立掌握。

## 本章要解决的问题

按离散取值选择分支，区分执行动作的 switch 与产生值的 switch。

原文覆盖：原文按传统 switch、case 穿透、季节分组、箭头、多值、表达式返回结果介绍。

## 核心概念

### 原文整理：冒号写法与穿透

匹配 `case` 后从相应位置开始执行；冒号形式如果没有 break、return 等终止动作，可能继续执行后面的语句，直到退出。
`default` 是未匹配时的兜底，习惯放最后；传统非增强 switch 语句可以不写，但表达式必须穷尽可能情况。
输入月份时把多个空 case 汇集到同一段输出，是有意共享分支，不是所有穿透都算错误。

### AI 校正：case 可以是常量表达式

原文“不能是变量或表达式”说得过绝对。`case 1+2` 或 `final int READY=1; case READY` 可以成立，因为是适用的编译期常量。
普通可变变量不行；同一 switch 的常量 case 不能重复。
入门常用 int、String、enum 等离散值；Java 21 还支持引用类型模式匹配，不应把旧教程列表当成 Java 21 的全部能力。
本章不需要展开模式匹配，也不使用预览特性。

### 原文整理与补充：箭头和表达式

```java
int a = 10, b = 20;
String operator = "+";
int result = switch (operator) {
    case "+" -> a + b;
    case "-" -> a - b;
    default -> throw new IllegalArgumentException("不支持的操作符");
};
```

箭头分支不会像冒号分支那样向下一条规则穿透；`case 1,2,3 -> ...` 可共享规则。
箭头右侧是代码块且需要产生结果时，用 `yield value;`；`yield` 给出表达式结果，不能用 `return` 直接跳出 switch 表达式。
表达式赋值末尾有分号，因为整个赋值语句还要结束。

原 Word 用 `String result` 接收 int 分支结果，会编译失败；应改为 `int result`，或明确把所有分支转换成字符串。
字符串选择值为 null 时，单独的 default 不能兜底。Java 21 可先判空或写 case null。

## 示例与实践

原练习：[Demo17](../../3、练习代码/HelloWorld/src/wjj/test/Demo17.java)、[Demo18](../../3、练习代码/HelloWorld/src/wjj/test/Demo18.java)。
AI 运行 `Demo17`，输入 3 得到 `慢走`；输入 8 得到兜底提示。`Demo18` 的箭头写法固定输出 `三`。

AI 补充：[SwitchExpressionDemo.java](../../3、练习代码/supplements/src/study/week01/SwitchExpressionDemo.java)，包含多值季节、int 结果、yield、除零和不支持操作符检查。
原 Word 返回值类型错误在隔离目录中做了编译复现，不改原 Word。

## 常见误区与纠正

箭头是语法形式，不表示它一定是表达式；`Demo18` 使用的仍可以是只执行动作的语句。
不能用 `break 结果` 代替 Java 21 的 yield。
if 更适合区间和复杂条件，switch 更适合固定选项；不必为了语法新而改写所有 if。

## 我的理解与未解决问题

本人可以在阅读与实践后补充自己的解释。以下是 AI 建议核对的问题，不代写本人学习经历：

- 为什么 Word 中 String result 接收加减乘除结果会报错？
- AI 建议：说明 break、yield、return 各结束哪一层控制结构。

## 自测与验证

- [ ] 能不看资料解释本章核心概念（待本人确认）。
- [ ] 能独立完成本章练习，并解释至少一种边界情况（待本人确认）。
- [ ] 已核对原文与 AI 纠正的差异（待本人确认）。

AI 执行的编译、样例与边界检查统一记录在[练习核对记录](../practice-review.md)。
本章未给出运行证据的片段按“解释性示例或待本人练习”理解，不计为已经执行。

## 来源与整理记录

- [原文摘录](../../1、自己笔记/09-switch/raw.md)与原 Word，段落范围见本章开头；原 Word 保留不变。
- [JLS 21 §14.11 与 §14.21：switch 标签与 yield](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11)。适用 Java 21；核对日期：2026-12-11。
- [JLS 21 §15.28：switch 表达式](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.28)。适用 Java 21；核对日期：2026-12-11。
- 2026-12-11：按 Word 实际知识点顺序整理本章，补充概念、最小示例和边界说明；与本章相关的纠正见“核心概念”“常见误区与纠正”。
- 检查：本轮统一核对本地链接、元数据与章节编号；代码运行范围见练习核对记录。本人掌握程度仍待本人确认。
- 2026-12-14：按周调整导航与练习路径，保留原文与既有核对记录。

[本周目录](../README.md)
- 2026-12-16　与周总结同步复核术语或示例边界。[运行与纠错记录](../practice-review.md)，待本人复核。
