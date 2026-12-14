# 第 14 周 · 幂等、超时、重试与消息基础

[全部周次](../README.md) · [总进度](../docs/progress.md) · [上一周](../week-13/README.md) · [下一周](../week-15/README.md)

正确处理“调用者不知道是否成功，所以又发了一次”的情况。

[周计划](plan.md) · [从第一章开始记录](notes/01-idempotency/raw.md) · [本周代码](code/README.md) · [周复盘](review.md)

**本周练习方向**　重复请求与安全重试。以下章节已建好，等待记录。先写原文，再整理到同章的 `note.md`。完成整周整理后，在这里加入 Markdown 和 Word 总结入口。

## 章节目录

<!-- chapters:start -->
| 编号 | 章节 | 原始记录 | 规范笔记 |
|---|---|---|---|
| W14-C01 | 幂等、重复请求与超时 | [写原始笔记](notes/01-idempotency/raw.md) | [看整理笔记](notes/01-idempotency/note.md) |
| W14-C02 | 幂等键、参数摘要与请求记录 | [写原始笔记](notes/02-request-record/raw.md) | [看整理笔记](notes/02-request-record/note.md) |
| W14-C03 | 消息确认、重复、乱序与恢复 | [写原始笔记](notes/03-messaging/raw.md) | [看整理笔记](notes/03-messaging/note.md) |
| W14-C04 | 幂等记录与业务效果同事务 | [写原始笔记](notes/04-idempotent-track-in/raw.md) | [看整理笔记](notes/04-idempotent-track-in/note.md) |
| W14-C05 | 重放、并发重试与响应丢失验证 | [写原始笔记](notes/05-retry-verification/raw.md) | [看整理笔记](notes/05-retry-verification/note.md) |
<!-- chapters:end -->
