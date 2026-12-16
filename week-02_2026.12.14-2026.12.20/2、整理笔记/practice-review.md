# 第二周 · 练习与原稿勘误

[本周入口](README.md) · [逐例讲义](逐例讲义.md) · [完整代码](../4、完整代码/README.md)

2026-12-16 使用 JDK 21，编译参数为 `javac --release 21 -encoding UTF-8`。分开编译 learn、packages 和完整项目，产物在 build/week-02_2026.12.14-2026.12.20/review1216 下。以下为 AI 复测，待本人复核。

| 原稿或程序 | 观察与修正 |
|---|---|
| test1.Test | 张三从 18 岁、183 cm、60 kg 到 21 岁、185 cm、67 kg。没有输出校名，setAge 也没有判断负数。 |
| test2.Test | 空参加赋值和全参构造均运行。空参构造输出一次提示。P313 的两种构造是练习约定。 |
| test3.test、test4.test | 输出春天及四季描述，学生可吃饭、睡觉、学习。枚举项先于成员声明，父类构造器由 super 调用。 |
| com.b.AccessDemo | 同一实例可经 Dog 变量访问 c。P1116 的“只能通过 this/super”过窄。 |
| com.itheima.test1.Test | 依次执行三种 work 实现，学生可向下转型交作业。 |
| com.itheima.test2.Test | a.name 是动物，d.name 是小黑。两次 eat 都执行 Dog 实现。 |
| AnonInnerClassTest | 11 组输出。长度排序为 pear、kiwi、apple、banana；最后的 CASE_INSENSITIVE_ORDER 是比较器常量，排序结果为 apple、banana、kiwi、pear。 |
| test1 | 第三个数本次约 1.9793。P2039 应按实际参数解释为 [1.5, 2.7)。 |
| P1732、P1735 | 同一接口中两行 swim 只能择一。P2700 的 append(null) 会产生重载歧义。 |

## 独立验证

用 `javap -p -classpath build/week-02/review1216/learn 'AnonInnerClassTest$1'` 反汇编，看到带外部对象参数的构造器和 eat 方法，未见注释预测的 this$0 字段。不能靠字段名判断 Java 语义。

在隔离文件中分别编译子类读取父类私有字段、重写 final 方法、缺少父类无参构造调用和 append(null)，四次都按预期编译失败。原源码未被修改。另有 23 个独立例程逐个编译运行，实际输出在对应 output.txt。

## 完整项目

空输入正常退出，输入 0 后输入 3 可恢复并退出。试注册时分别输入纯数字、重复用户名和有效用户名，最后注册成功。尝试查询不存在的用户，得到未注册提示。

[Check.java](../4、完整代码/checks/Check.java) 用 -ea 实测数值、继承、引用、集合、字符串以及项目对象。10、5、5 加点后首击返回 26，双方剩 190 和 54。恢复至上限后升级为 200/230，生命恰好 10 时技能被拒，分配 19 点抛异常。没有穷举随机对局和交互式验证码。第 145 集四项扩展未见实现。

原稿的 9 张表、1 张图与正文见[来源表](../1、自己笔记/source-map.md)。本次按 Java149.md 和实际源码核对，未逐集观看视频。
