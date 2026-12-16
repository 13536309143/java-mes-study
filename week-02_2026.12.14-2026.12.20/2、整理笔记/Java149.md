# Java 文字格斗游戏 · 149 集源码对照

[离线检索版](逐例讲义.html) · [课程目录](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=1) · [运行说明](../4、完整代码/README.md)

> 2026-12-16　原表的源码链接已对应本周项目。原启动脚本和离线网页未随源码提供，链接改指本地运行脚本和逐例讲义。表中关于旧脚本的行号、路径和查找顺序仅供溯源。

想快速读懂游戏，先看第 135 集，再顺着下面的路线追踪一次登录和战斗。每行的集数可打开对应视频。点文件名查看当前项目源码，在 IDEA 里按 Ctrl+G 输入行号。

| 学习路线 | 读代码时要回答的问题 | 相关集数 |
|---|---|---|
| 入口与主菜单 | 先找 main，再看输入 1、2、3 后分别执行哪个方法。 | [7](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=7)、[20](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=20)、[41](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=41)、[49](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=49)、[69](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=69)、[135](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=135) |
| 注册与登录 | 跟踪一次注册，解释为什么验证码错误不会扣密码机会。 | [88](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=88)、[91](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=91)、[127](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=127)、[129](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=129)、[133](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=133)、[134](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=134)、[136](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=136)、[137](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=137) |
| 角色与血条 | 手算 10 / 5 / 5 加点，比较玩家与对手的构造方法。 | [14](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=14)、[37](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=37)、[95](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=95)、[102](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=102)、[104](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=104)、[109](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=109)、[117](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=117)、[138](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=138)、[139](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=139)、[140](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=140) |
| 一回合的伤害 | 从玩家选择 2 跟到敌人扣血，再回到敌方行动条件。 | [23](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=23)、[33](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=33)、[46](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=46)、[50](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=50)、[108](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=108)、[114](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=114)、[115](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=115)、[141](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=141)、[142](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=142)、[146](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=146) |
| 胜负与下一场 | 追踪 wins 和 round 的作用域，解释为什么第 3 胜会升级。 | [15](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=15)、[29](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=29)、[48](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=48)、[76](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=76)、[143](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=143)、[144](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=144) |
| 课后与补充 | 区分还没做的扩展，以及工具类在游戏里的具体用法。 | [145](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=145)、[146](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=146)、[147](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=147)、[148](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=148)、[149](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=149) |

**怎么读这份表**　直接（85 集）表示本集至少有一个主要知识点在代码中出现。迁移（39 集）表示同样的解题思路能用到游戏，原题和实现可能不同。未用（16 集）表示当前没有对应功能。环境（9 集）涵盖导学、配置和运行原理。每集只选一个主要分类。

依据 B 站 149 集分集标题、部分视频的课件与代码画面，以及本地 7 个 Java 文件和启动脚本整理。没有逐集完整观看。源码位置按 2026-12-16 的本地版本标注，修改文件后行号可能变化。

## 导学（1）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [1 · 阿玮寄语](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=1) | 课程导学与学习目标 | 环境 · 启动 | 先跑通一局，再按“输入、状态变化、输出”复述发生了什么。导学没有单独的业务代码。 | — |

## 第 1 章 · 入门与开发环境（2–11）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [2 · 初始Java](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=2) | Java 程序和运行入口 | 环境 · 启动 | 先找到 App 类。运行 main 后，程序会创建输入对象，进入登录菜单。 | [App.java](../4、完整代码/src/com/itheima/App.java) 8–12 |
| [3 · JDK的下载和安装](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=3) | JDK、编译器和运行时 | 环境 · 启动 | JDK 提供 javac 和 java。脚本先检查电脑上能否找到编译器。 | [启动游戏.cmd](../4、完整代码/run.cmd) 5–9 |
| [4 · 环境变量](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=4) | 命令搜索路径 PATH | 环境 · 启动 | 理解为什么在项目目录里也能执行 javac。脚本临时把 JDK 的 bin 目录放到 PATH 前面。 | [启动游戏.cmd](../4、完整代码/run.cmd) 5–8 |
| [5 · JDK配置到环境变量](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=5) | 配置并验证 JAVA_HOME | 环境 · 启动 | 先找这台电脑上 IDEA 安装的 JDK，再尝试 JAVA_HOME 和原有 PATH。换电脑时先检查这几行。 | [启动游戏.cmd](../4、完整代码/run.cmd) 5–11 |
| [6 · IDEA的下载和安装](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=6) | IDEA、项目与 SDK | 环境 · 启动 | 打开 test 项目，确认项目 SDK，运行 App.main 或选择“文字格斗游戏”配置。 | [App.java](../4、完整代码/src/com/itheima/App.java) 8–12 |
| [7 · HelloWorld](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=7) | main 入口与控制台输出 | 直接 · 启动 | 从打印一行扩展到打印主菜单。println 换行，print 让光标留在输入提示后面。 | [App.java](../4、完整代码/src/com/itheima/App.java) 8–15<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 19–27 |
| [8 · IDEA的基本设置和AI插件安装](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=8) | IDE 设置、编码与辅助工具 | 环境 · 启动 | 中文和血条依赖正确的字符编码。脚本指定 UTF-8，启动游戏不依赖 AI 插件。 | [启动游戏.cmd](../4、完整代码/run.cmd) 4–11 |
| [9 · 注释](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=9) | 注释解释规则和意图 | 直接 · 回合 | 读伤害公式前的注释，理解为何要保留 1 点伤害。再看防御状态何时清除。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 51–56<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 47–50 |
| [10 · 解释HelloWorld-关键字](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=10) | 类声明、关键字、main 方法签名 | 直接 · 启动 | 在入口辨认 public、class、static、void。main 可以由 JVM 调用，无需先创建 App 对象。 | [App.java](../4、完整代码/src/com/itheima/App.java) 8–12 |
| [11 · AI时代下正确的学习方法](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=11) | 借助 AI 学习和验证程序 | 环境 · 启动 | 练习时先预测“生命恰好为 10 能否用技能”，再读代码验证。这里是学习建议。 | — |

## 第 2 章 · 变量与运算符（12–35）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [12 · 字面量](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=12) | 整数字面量、字符串字面量 | 直接 · 角色 | 20 是可分配点数，10 是技能消耗。加点不合法时的提示文字也是字面量。 | [HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 4–10 |
| [13 · 变量](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=13) | 变量声明、初始化与更新 | 直接 · 结算 | wins 从 0 开始，每赢一场加 1。它定义在场次循环外，所以换对手时仍保留。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 17–21<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 31–35 |
| [14 · 变量练习-街头霸王](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=14) | 用变量计算攻击、防御与剩余生命 | 迁移 · 角色 | 把两个角色各自的变量放进对象。先用攻击、倍率和对手防御算伤害，再从对手生命中扣除。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 4–9<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–56<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 35–37 |
| [15 · 变量的注意事项](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=15) | 变量作用域和生命周期 | 直接 · 回合 | 比较 wins 和 round。胜场属于本局，回合数在每次进入 fight 时重新从 1 计起。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 17–21<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 75–78 |
| [16 · 计算机的存储规则](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=16) | 数据表示、字符与编码 | 迁移 · 启动 | 可结合血条字符理解源码如何编码和显示。游戏没有手动实现二进制编码转换。 | [启动游戏.cmd](../4、完整代码/run.cmd) 4–11<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 67–70 |
| [17 · 数据类型](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=17) | 基本类型和引用类型 | 直接 · 角色 | hp 用 int，defending 用 boolean，名字用 String。敌人类型 type 是指向枚举值的引用。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 4–9<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 25–26 |
| [18 · 数据类型练习-计算BMI](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=18) | 根据公式选择数值类型 | 迁移 · 角色 | BMI 练习要考虑小数，游戏的初始生命和攻击用整数公式计算。比较两者何时能接受取整。 | [HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 7–10 |
| [19 · 标识符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=19) | 标识符与命名习惯 | 直接 · 角色 | 对比类名 HeroCharacter、方法名 healthBar、常量名 SKILL_COST。名称能提示它们各自的用途。 | [HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 3–8<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 67–70 |
| [20 · 键盘录入](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=20) | Scanner 与键盘录入 | 直接 · 启动 | main 只创建一个 Scanner，传进登录模块。菜单通过 nextLine 读取整行。 | [App.java](../4、完整代码/src/com/itheima/App.java) 9–11<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 25–29 |
| [21 · 键盘录入练习-两数之和](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=21) | 多次输入与计算 | 迁移 · 角色 | 把“读两个数再相加”迁移到加点。读取生命和攻击后，从总点数中依次扣掉它们。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 48–53 |
| [22 · 键盘录入练习-BMI](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=22) | 输入、公式计算与结果验证 | 迁移 · 角色 | 对照 BMI 的处理过程。输入 10、5、5，按属性公式应得到 200 生命、20 攻击、5 防御。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 44–53<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 7–9 |
| [23 · 算数运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=23) | 加减乘除、取余与整数除法 | 直接 · 回合 | 伤害按攻击乘倍率再除以 100。wins % 3 等于 0 时触发成长，两个地方的除法用途不同。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–56<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 31–35 |
| [24 · 运算符练习-数值拆分](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=24) | 整除和取余拆分数值 | 迁移 · 结算 | 数位拆分常用 % 10。游戏用 % 3 判断是否满三胜，没有拆出数字的各位。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 31–35 |
| [25 · 运算符练习-时间转换](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=25) | 时间单位换算与余数 | 未用 · 结算 | 当前只统计胜场，没有计时。可加一项练习，把总秒数按除以 60 的商和余数显示成分、秒。 | — |
| [26 · 类型转换](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=26) | 自动类型提升和强制转换 | 迁移 · 回合 | 伤害公式中各项都是 int，结果会截去小数。parseInt 是解析文本，与数值类型的强制转换不同。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–54<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 59–64 |
| [27 · 字符运算](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=27) | char 与数值运算 | 迁移 · 登录 | 验证码从字符串按下标取字符，随后追加到构建器。没有使用字符编码加减来生成字母。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 98–105 |
| [28 · 字符串拼接操作](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=28) | 加号拼接字符串与对象 | 直接 · 角色 | 打印“我方”加角色时会取得角色的字符串表示。观察数字如何和中文属性名拼成一行。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 73–76<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 22–24 |
| [29 · 自增自减运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=29) | 前后缀自增与自减 | 直接 · 结算 | wins++ 记录胜利，attemptsLeft-- 记录输错密码。打印 round++ 时本次先显示旧值再递增。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 31–34<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 75–78<br>[User.java](../4、完整代码/src/com/itheima/bean/User.java) 35–40 |
| [30 · 赋值运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=30) | 简单赋值和复合赋值 | 直接 · 角色 | 升级用 += 增加三项属性，加点用 -= 扣掉已分配的攻击点。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 45–49<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 48–52 |
| [31 · 关系运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=31) | 关系运算与布尔结果 | 直接 · 回合 | 存活只要求 hp 大于 0，技能要求生命大于 10。因此剩 10 点仍能普攻，但不能放技能。 | [HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 14–16<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 31–33 |
| [32 · 逻辑运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=32) | 与、或、非组合条件 | 直接 · 回合 | 选择 2 或 3，同时生命不足，才要求重选。选择 1 不受技能门槛影响。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 98–104 |
| [33 · 短路逻辑运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=33) | 短路求值与条件顺序 | 直接 · 回合 | 我方已倒下时，循环条件不再检查敌方。普攻时也不会求值右侧的技能资格判断。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 77–82<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 100–103 |
| [34 · 三元运算符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=34) | 三元表达式按条件取值 | 直接 · 回合 | 防御中返回减半后的伤害，否则返回原伤害。另一个例子是按 useSkill 选择行动名称。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 42–45<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 84–87 |
| [35 · 运算符的优先级](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=35) | 运算顺序和括号 | 直接 · 回合 | 攻击 20、倍率 180、防御 8 时伤害为 28。把 180 / 100 提前算会因整数除法得到错误结果。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–54<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 100–103 |

## 第 3 章 · 判断、选择与循环（36–55）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [36 · if的第一种格式](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=36) | 单分支 if | 直接 · 结算 | 胜场能被 3 整除才调用 levelUp。赢第 2 场时，程序直接跳过升级代码。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 31–37 |
| [37 · 练习：游戏血条计算](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=37) | 扣血、回血和生命上下限 | 直接 · 角色 | 课堂用 if 把生命限制在 0 到 200。本版用 Math.max 和 Math.min 把生命限制在 0 到 maxHp，再把比例换成 20 格血条。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 35–42<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 67–70 |
| [38 · if语句的细节](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=38) | if 控制的语句范围 | 直接 · 回合 | 敌人倒下就立即 break。后面的敌方行动只有在敌人存活时才会执行。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 81–85 |
| [39 · if的第二种格式和练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=39) | if / else 二选一 | 直接 · 回合 | 伤害为 0 时提示对手进入防御姿态，否则打印行动和伤害。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 84–91 |
| [40 · if的第三种格式和多个经典案例](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=40) | if / else if / else 与分支顺序 | 直接 · 注册 | 先验证用户名格式，再查重，两项通过才跳出输入循环。顺序决定先看到哪条提示。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 65–76 |
| [41 · switch语句](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=41) | switch 按选项分发 | 直接 · 启动 | 输入 1 登录、2 注册、3 返回并退出。其他输入走 default，重新显示菜单。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 25–41 |
| [42 · switch的其他知识点](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=42) | 箭头分支和 switch 表达式 | 直接 · 回合 | 对比菜单执行动作和敌方返回伤害。刺客分支要执行多条语句，用 yield 交回结果。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 51–62<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 28–40 |
| [43 · for循环](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=43) | for 的初值、条件、更新 | 直接 · 登录 | 从 i = 0 开始，只要 i 小于 4 就追加一个字母。循环结束再插入数字。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 98–105 |
| [44 · for的4道基本练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=44) | 确定循环边界、累加与计数 | 迁移 · 登录 | 把固定次数练习用到验证码。若想改为 5 个字母加 1 个数字，要同时把插入位置的上界从 5 改到 6。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 99–104 |
| [45 · for的3道算法题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=45) | 区间条件统计、数列递推 | 迁移 · 结算 | 对照循环里更新状态的思路。游戏只累计胜场并按余数触发升级，没有计算斐波那契数列。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 31–38 |
| [46 · while循环](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=46) | 条件控制的 while 循环 | 直接 · 回合 | 回合次数事先未知。双方都活着才进入下一轮，玩家先行动。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 75–85 |
| [47 · while的3道算法题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=47) | 按条件反复更新数值、控制终止 | 迁移 · 回合 | 将练习中“每轮改变一个量”的思路迁移到剩余生命。确认每次受击后是否仍能继续。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 75–92<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 35–37 |
| [48 · dowhile循环](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=48) | do-while 先执行再判断 | 直接 · 结算 | 登录后至少打一次。赢了才询问是否继续，输了直接 break 进入总胜场结算。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 17–28<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 31–41 |
| [49 · 无限循环](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=49) | 无限循环的出口 | 直接 · 启动 | while (true) 反复显示菜单。选择 3 时 return 结束 start，主程序随之结束。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 25–42 |
| [50 · break关键字和综合练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=50) | break 退出最近一层循环 | 直接 · 回合 | 击败对手时退出回合循环，我方失败时退出场次循环。两个 break 退出的范围不同。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 77–85<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 26–29 |
| [51 · continue关键字和综合练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=51) | continue 跳过本轮余下步骤 | 直接 · 回合 | 生命不足或选项非法时回到输入提示，不让对手白白获得一次行动。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 98–115 |
| [52 · 练习：猜数字小游戏](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=52) | 随机目标、输入反馈与重试 | 迁移 · 登录 | 猜数和验证码都要生成随机值再比较。验证码输错后会重新生成，用户不需要猜大小关系。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 98–105<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 123–130 |
| [53 · 循环嵌套](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=53) | 双层循环与内外层退出条件 | 直接 · 登录 | 外层控制密码机会，内层重试验证码。内层 break 只代表验证码通过，还要校验密码。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 118–135 |
| [54 · 练习：打印多个复杂图形](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=54) | 按位置重复输出字符 | 迁移 · 角色 | 图形题按行列组织输出。这里把血条看作一行图形，用 repeat 拼出填充区与空白区。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 67–71 |
| [55 · 练习：打印九九乘法表](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=55) | 嵌套循环、三角形边界和格式化 | 未用 · 回合 | 游戏只按回合逐行输出，没有九九乘法表。可练习打印一张攻击与防御组合的伤害表。 | — |

## 第 4 章 · 数组（56–68）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [56 · 什么是数组？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=56) | 数组存放同类元素 | 直接 · 角色 | Type.values() 返回 Type 数组。它列出的是敌人种类，每场再按选中类型创建一个敌人对象。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [57 · 数组的学习内容](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=57) | 数组类型、长度与下标 | 直接 · 角色 | 分清 types、types.length、types[i]，分别表示整组类型、种类数量和选中的一个类型。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [58 · 数组的静态初始化](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=58) | 静态初始化和固定元素 | 迁移 · 角色 | 四种敌人写在枚举声明中。数组由 values() 返回，源码没有手写数组初始化列表。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 6–10<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–35 |
| [59 · 数组中元素的访问](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=59) | 用下标访问数组元素 | 直接 · 角色 | nextInt(types.length) 返回合法下标。四种类型对应下标 0 到 3。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [60 · 数组的遍历](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=60) | 按顺序访问每个元素 | 迁移 · 登录 | 查用户时遍历的是 ArrayList。敌人类型数组只随机取一个元素，没有逐个遍历。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 45–51<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–35 |
| [61 · 数组的动态初始化](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=61) | 按长度创建数组及元素默认值 | 未用 · 结算 | 游戏没有用 new int[n] 存每场成绩。可练习用固定长度数组记录最近五场的回合数。 | — |
| [62 · 数组的常见问题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=62) | 数组下标越界与有效范围 | 直接 · 角色 | 数组长度本身不能作为下标。用长度作 nextInt 的排他上界，可以避免抽到下标 4。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [63 · 练习1：查找数据](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=63) | 线性查找和未找到的返回值 | 迁移 · 登录 | 将数组查找迁移到用户列表。找到就返回 User，找完仍没有就返回 null。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 45–52 |
| [64 · 练习2：数组中的最大值](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=64) | 维护当前最大值 | 未用 · 结算 | 没有一组历史胜场供遍历。maxHp 是生命上限，不是遍历数组找出的最高分。 | — |
| [65 · 练习3：打乱数组中的数据](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=65) | 随机下标与交换元素 | 迁移 · 角色 | 当前只抽一个敌人，不改动数组顺序。若希望四种敌人轮流出场且一轮内不重复，才需要洗牌。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [66 · 练习4：去除重复元素](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=66) | 重复检测与去重 | 迁移 · 注册 | 注册前阻止同名账号，生成编号时避开已有 ID。这里是新增前检查，没有清洗已有数组。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 69–74<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 54–59 |
| [67 · 练习5：快慢指针](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=67) | 快慢指针与原地压缩 | 未用 · 注册 | 当前用户列表不删除元素，也不用两个指针压缩数据。可以单独用一组重复编号练习去重。 | — |
| [68 · 数组的作业（作业要交哦）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=68) | 两数之和、有序数组合并、查找插入位置 | 未用 · 结算 | 这三道作业没有对应功能。如果增加两个有序排行榜的合并，可以练习第二题。 | — |

## 第 5 章 · 方法（69–73）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [69 · 什么是方法？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=69) | 方法封装一项行为 | 直接 · 回合 | isAlive 返回能否行动，takeDamage 改变生命，heal 返回实际恢复值。对比每个方法的职责。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 31–42 |
| [70 · 三道方法练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=70) | 用方法封装判断、遍历与输出 | 迁移 · 回合 | 对照练习中的方法设计。canUseSkill 返回布尔值，healthBar 返回字符串，界面决定如何显示。 | [HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 14–21<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 67–70 |
| [71 · 定义方法的小诀窍（重要）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=71) | 按输入和结果设计参数、返回值 | 直接 · 角色 | readPoints 接收属性名、上下界、默认值，返回一个合法整数。三个属性共用一个方法。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 48–53<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 56–64 |
| [72 · 方法的重载和总结](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=72) | 同名不同参数的重载 | 直接 · 登录 | append 和 insert 在 JDK 中各有多种参数版本。观察这里如何根据 char 和 int 选中各自的重载。子类覆盖 reduceDamage 则属于重写。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 99–105<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 42–45 |
| [73 · 方法的作业（作业要交哦）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=73) | 评分、班级统计、运费计算中的方法拆分 | 迁移 · 结算 | 沿用把一项业务拆成小方法的思路，把回血、升级、询问是否继续分开。当前没有计算平均成绩或运费。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 31–42<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 30–36 |

## 第 6 章 · 运行机制与内存（74–78）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [74 · Java的运行机制](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=74) | 源码编译、字节码与 JVM | 环境 · 启动 | 脚本用 javac 编译到 out/text-game，再用 java 按类名运行 com.itheima.App。 | [启动游戏.cmd](../4、完整代码/run.cmd) 8–12<br>[App.java](../4、完整代码/src/com/itheima/App.java) 8–12 |
| [75 · 内存和内存地址](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=75) | 引用、对象身份与空引用 | 迁移 · 登录 | findUser 返回找到的对象引用。返回 null 时要先处理，不能直接调用 isLocked。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 45–51<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 112–118 |
| [76 · 变量和方法的内存分配](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=76) | 方法调用、局部变量与栈帧 | 迁移 · 结算 | start 调用 fight，fight 又调用 playerTurn。每次 fight 返回后，本场的 round 不再保留。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 17–25<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 75–82 |
| [77 · 数组的内存分配](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=77) | 数组引用与数组中的元素 | 迁移 · 角色 | types 指向一个数组，数组元素指向枚举常量。new EnemyCharacter 创建的是本场对手。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–36 |
| [78 · 数组在方法中传递](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=78) | 引用类型参数按值传递 | 迁移 · 回合 | 本版传递的是角色对象。方法接收引用的副本，修改目标对象的生命后，调用方能观察到变化。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 75–82<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–56 |

## 第 7 章 · 算法训练（79–84）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [79 · 删除数据](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=79) | 删除指定数据、保留有效元素 | 未用 · 注册 | 当前账号只能添加和查询。输错三次会锁定，用户对象仍在集合里，不会被删除。 | — |
| [80 · 红包问题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=80) | 红包分配中的总额和剩余量 | 迁移 · 角色 | 分配 20 点属性也要维护剩余总量，最后一项用完余额。这里由玩家分配，并不随机发红包。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 48–53 |
| [81 · 二路归并找中位数](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=81) | 两个有序数组归并、奇偶长度与中位数 | 未用 · 结算 | 游戏没有保存两组有序战绩。若将来比较两轮挑战的回合数，可练习合并后找中位数。 | — |
| [82 · 多数据统计](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=82) | 用下标分类计数、统计票数 | 迁移 · 结算 | 当前只用 wins 统计总胜场。可将投票统计思路迁移为按四种敌人分别统计获胜次数。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 19–21<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 31–34 |
| [83 · 接雨水](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=83) | 用左右边界计算各位置的积水量 | 未用 · 回合 | 当前血量限制只需比较当前值和上下限，不需要找一组高度的左右边界。 | — |
| [84 · 大乐透](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=84) | 随机选数、不重复约束和结果核对 | 迁移 · 角色 | 游戏也随机抽取，但两场可以遇到相同对手。若要同一轮不重复，抽取后就需记录选过的类型。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–36 |

## 第 8 章 · 面向对象基础（85–93）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [85 · 什么是面向对象？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=85) | 按对象划分状态与行为 | 直接 · 角色 | User 管账号和登录机会，Character 管生命与伤害。登录名可作为角色名，密码无需传入战斗。 | [User.java](../4、完整代码/src/com/itheima/bean/User.java) 3–12<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 4–16 |
| [86 · 类和对象](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=86) | 类是模板，对象是一次创建的实例 | 直接 · 角色 | 每局创建一名玩家，每场创建一个对手。胜利后玩家保留当前生命，对手换成新对象。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 17–25<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 44–53 |
| [87 · 面向对象中的小细节](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=87) | 成员变量与局部变量、对象方法 | 直接 · 角色 | hp 属于角色，before 只在 heal 内使用。保存旧值才能算出实际恢复量。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 5–16<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 39–43 |
| [88 · 面向对象中数据安全的问题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=88) | 封装字段，通过行为维护状态 | 直接 · 登录 | attemptsLeft 是私有字段。界面只调用 checkPassword，扣次数和成功重置由 User 完成。 | [User.java](../4、完整代码/src/com/itheima/bean/User.java) 3–7<br>[User.java](../4、完整代码/src/com/itheima/bean/User.java) 27–41 |
| [89 · 数据安全的练习：学生](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=89) | 用私有属性和受控方法保护数据 | 迁移 · 角色 | 像保护学生属性一样限制生命的修改。外部可读取 hp，变更则通过扣血或治疗方法。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 19–25<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 35–43 |
| [90 · 就近原则和this关键字](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=90) | 同名参数与 this | 直接 · 注册 | this.username 表示当前对象的字段，等号右边的 username 是调用构造方法时传入的值。 | [User.java](../4、完整代码/src/com/itheima/bean/User.java) 9–13 |
| [91 · 构造方法](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=91) | 构造方法初始化新对象 | 直接 · 注册 | 注册时把新编号、用户名和密码交给 User 构造方法，初始化完成后才加入列表。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 91–93<br>[User.java](../4、完整代码/src/com/itheima/bean/User.java) 9–13 |
| [92 · 构造方法的注意事项](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=92) | 有参构造、默认构造和参数要求 | 直接 · 角色 | HeroCharacter 已声明有参构造。不能直接 new HeroCharacter()，需要提供名字和三项点数。 | [HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 7–12<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 48–53 |
| [93 · 面向对象小结](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=93) | 从建模到创建对象、调用方法 | 直接 · 角色 | 跟踪一局中创建玩家、创建对手、进入 fight 的顺序。技能资格判断留在玩家类中。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 17–25<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 14–21 |

## 第 9 章 · 对象与内存（94–96）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [94 · Java中对象的内存分配](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=94) | 对象分配与引用的生命周期 | 迁移 · 角色 | hero 在场次循环外创建，enemy 在循环内重新创建。用这两行画图解释为什么换敌人不会重置玩家。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 17–25<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 28–35 |
| [95 · 对象在方法中进行传递](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=95) | 对象引用按值传递，方法可修改对象 | 直接 · 回合 | 同一个敌人先后传给 fight、strongHit 和 strike。最后调用 takeDamage，外层读到的生命也随之变化。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 75–82<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 18–22<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–56 |
| [96 · this关键字的本质](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=96) | this 指向正在初始化或调用方法的对象 | 直接 · 角色 | 创建两个用户时，同一段 this.id 赋值会分别作用于两个对象。角色的生命也各自独立。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 11–16<br>[User.java](../4、完整代码/src/com/itheima/bean/User.java) 9–13 |

## 第 10 章 · static、final 与枚举（97–103）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [97 · static修饰成员变量](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=97) | static 类字段与实例字段 | 直接 · 角色 | POINTS 和 SKILL_COST 由类提供，所有玩家共用规则。每个角色的 hp 则独立变化。 | [HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 3–8<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 48–49 |
| [98 · static静态变量的内存图](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=98) | 静态数据与对象数据的归属 | 迁移 · 角色 | 画两名玩家时，各画一份生命值，点数规则只需标一份。静态常量不属于某一局的玩家。 | [HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 3–5<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 5–9 |
| [99 · static修饰成员方法（工具类）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=99) | 静态方法与类名调用 | 直接 · 角色 | 无需预先拥有敌人对象，就能调用 EnemyCharacter.randomOpponent 创建对手。这是静态工厂方法。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–36<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 19–22 |
| [100 · static关键字的注意事项](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=100) | 静态上下文与实例上下文 | 直接 · 角色 | 生成对手要传入随机数生成器和胜场。getSkill 读取当前敌人的 type，必须有具体对象。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–39 |
| [101 · final关键字](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=101) | final 限制重新赋值 | 直接 · 登录 | users 的引用不能改指向另一张表，仍然可以 add 新用户。技能消耗则是不可重新赋值的整数常量。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 9–16<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 91–93<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 4–5 |
| [102 · 枚举](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=102) | 枚举描述有限的备选项 | 直接 · 角色 | 把战士、刺客、坦克、法师列成 Type，每一项附带初始生命、攻击、防御和技能名。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 5–14 |
| [103 · 枚举的注意事项](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=103) | 枚举字段、构造、values 与分支 | 直接 · 角色 | values 获取候选类型，switch 按枚举分派技能。要新增一种敌人，除了填属性还要补全行动分支。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 12–22<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 33–36<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 51–62 |

## 第 11 章 · 继承、多态与抽象（104–124）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [104 · 什么是继承？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=104) | extends 继承与代码复用 | 直接 · 角色 | 玩家和敌人都属于 Character，因此不必分别实现生命、攻击、防御和血条。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 4–11<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 3–8<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 5–10 |
| [105 · 如何设计一个复杂的继承结构](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=105) | 提取共同父类、分配子类职责 | 直接 · 角色 | 共同的扣血和回复放在父类。玩家技能消耗和敌人随机行动规则在各自子类中实现。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 31–43<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 14–21<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 47–53 |
| [106 · 继承的特点](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=106) | 单继承与同级子类 | 直接 · 角色 | 两个子类都只直接继承 Character。敌人可以使用父类普攻，但不会因此获得玩家的强力一击。 | [HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 3–8<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 5–10<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 4–9 |
| [107 · 继承中成员变量的特点](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=107) | 继承层次中的字段访问 | 直接 · 角色 | hp 在父类中私有，子类用 getHp 取值。子类不再声明一份同名生命值。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 4–9<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 23–25<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 14–16 |
| [108 · 继承中成员方法的特点](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=108) | 继承已有方法与重写特定行为 | 直接 · 回合 | 双方复用 normalAttack。只有敌人根据防御姿态重写 reduceDamage，父类默认返回原伤害。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–64<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 42–45 |
| [109 · 继承中构造方法的特点](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=109) | super 调用父类构造方法 | 直接 · 角色 | 玩家把加点换算为属性，敌人把胜场换算为难度。两者都让父类完成基础字段赋值。 | [HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 7–12<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 28–31<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 11–17 |
| [110 · 带有继承结构的标准javabean类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=110) | 继承结构中的构造器和访问方法 | 迁移 · 角色 | 可对照课程中的 JavaBean 写法。本版通过有参构造和行为方法维护规则，没有为每个字段开放 setter。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 11–29<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 7–12 |
| [111 · 继承的作业](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=111) | 继承作业中的通用规则和差异化计算 | 迁移 · 回合 | 运费题让不同运输方式调整基础费用。在游戏中可对照坦克对基础伤害的特殊处理。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 42–45<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 59–61 |
| [112 · 子类到底能继承父类的哪些内容？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=112) | 构造器、私有字段和可访问的方法 | 直接 · 角色 | 子类通过 super 调用父类构造器，不能继承构造器。它可调用 takeDamage，但不能直接写父类私有 hp。 | [HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 7–21<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 11–16<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 35–37 |
| [113 · Java中的权限修饰符](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=113) | public、protected、包访问、private | 直接 · 角色 | 界面可以调用公开的 levelUp。它内部调用受保护的 grow，ui 包里的界面不能直接改父类私有字段。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 5–11<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 35–45<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 30–35 |
| [114 · 什么是多态？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=114) | 父类形参接收子类对象、动态分派 | 直接 · 回合 | target 声明为 Character。传入敌人时，target.reduceDamage 会执行 EnemyCharacter 的重写版本。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–56<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 42–45 |
| [115 · 多态调用成员的特点和弊端以及解决方案](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=115) | 编译时能调用什么、运行时执行哪个实现 | 直接 · 回合 | 父类形参能调用 reduceDamage，不能直接调用玩家独有的 strongHit。本版通过具体类型参数调用专属技能，没有向下转型。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–60<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 42–45<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 18–22 |
| [116 · 多态的综合练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=116) | 用父类形参统一处理不同子类 | 迁移 · 回合 | 课程用不同交通工具练习多态。游戏让普攻接收 Character，玩家和敌人都能作为目标。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 63–65<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 47–52 |
| [117 · 抽象类和抽象方法](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=117) | 抽象类与抽象方法的区别 | 直接 · 角色 | Character 声明为 abstract，不能直接实例化。它的现有方法都有实现，抽象类可以不声明抽象方法。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 4–11<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 59–65 |
| [118 · 接口和接口中的成员？](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=118) | 接口定义一组行为约定 | 未用 · 角色 | 游戏没有自定义技能接口。可尝试把各技能的调用约定抽成接口，比较和当前 switch 的差别。 | — |
| [119 · 接口和抽象类的综合案例](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=119) | 运动员与教练案例中的共性和额外能力 | 迁移 · 角色 | 角色的共性已经抽到 Character。现有敌方技能用枚举分支管理，没有把跨类型能力组合成接口。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 4–11<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 47–62 |
| [120 · 接口在JDK8和9的新特性](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=120) | 接口默认方法、静态方法和私有方法 | 未用 · 角色 | 项目没有自定义接口。randomOpponent 是类的静态方法，不能拿它当作接口静态方法的例子。 | — |
| [121 · 内部类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=121) | 类的嵌套与作用范围 | 迁移 · 角色 | Type 写在 EnemyCharacter 内，适合观察嵌套类型。成员枚举隐式为静态，不需要先创建一个敌人实例。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 5–14 |
| [122 · 成员内部类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=122) | 非静态成员内部类与外围实例 | 未用 · 角色 | 本版没有依附某个外部实例的成员内部类。嵌套的 Type 枚举与这种内部类不同。 | — |
| [123 · 静态内部类和匿名内部类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=123) | 静态嵌套类型、匿名内部类 | 迁移 · 角色 | Type 可通过外部类名访问，性质接近静态嵌套类。代码没有手写静态嵌套普通类或匿名内部类。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 5–22 |
| [124 · 匿名内部类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=124) | 匿名内部类的一次性实现 | 未用 · 登录 | 编号查重中的 user -> ... 是 Lambda 表达式。当前没有使用 new 接口名(){...} 这种匿名内部类写法。 | — |

## 第 12 章 · 字符串与集合（125–134）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [125 · API和API帮助文档](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=125) | 查 API 的参数、返回值和边界 | 迁移 · 登录 | 以 nextInt(bound) 为例，查清上界不包含在结果内，就能解释为何四个字母需要五个数字插入位置。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 98–105 |
| [126 · 字符串的概述](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=126) | String 保存文本、不可变字符串 | 直接 · 注册 | 账号和密码用 String 表示。trim 返回处理后的字符串，读取密码时保留原始输入。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 64–72<br>[User.java](../4、完整代码/src/com/itheima/bean/User.java) 4–7 |
| [127 · 字符串的比较、遍历和两个小练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=127) | 字符串相等、按下标取字符、登录校验 | 直接 · 登录 | 用户名用 equals 精确比较，验证码用 equalsIgnoreCase 忽略大小写。charAt 取候选字母。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 45–49<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 98–105<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 123–131 |
| [128 · 字符串的截取、替换和其他常见方法](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=128) | 字符串处理、判空与格式校验 | 直接 · 注册 | 本版直接用 trim、isEmpty 和 matches 检查输入。没有用 substring 或 replace 来截取、替换用户名。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 66–74<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 78–84 |
| [129 · StringBuilder](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=129) | StringBuilder 的追加、插入与转为字符串 | 直接 · 登录 | 先 append 四个随机字母，再把一个数字 insert 到五个位置之一，最后 toString 得到五位验证码。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 98–106 |
| [130 · 字符串的四个算法小练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=130) | 反转、字符扫描、截取和随机打乱 | 迁移 · 登录 | 验证码也涉及字符下标和随机位置。这里插入数字，没有像打乱字符串练习那样交换已有字符。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 98–105 |
| [131 · 算法练习-字符串计算（难）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=131) | 长整数字符串逐位相加与进位 | 未用 · 角色 | 加点输入只需转成范围很小的 int。超长数字会被判为非法输入，不用模拟大整数加法。 | — |
| [132 · 字符串的作业](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=132) | 字符串作业中的单词长度、字符处理与转换 | 迁移 · 注册 | 可借逐个判断字符的思路重写用户名校验。当前通过正则约束字母、数字和长度，没有实现单词统计。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 69–72<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 81–87 |
| [133 · ArrayList集合](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=133) | ArrayList 的泛型、创建与添加 | 直接 · 注册 | 用 ArrayList<User> 保存对象。启动时加入演示用户，注册通过后再 add 一个用户，关闭程序后数据清空。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 9–16<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 91–94 |
| [134 · ArrayList练习](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=134) | 遍历对象集合、按字段查找 | 直接 · 登录 | 课堂按编号找学生，本版按用户名找 User。找到后直接返回对象，未找到则返回 null。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 45–51<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 112–116 |

## 第 13 章 · 文字格斗项目（135–145）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [135 · 项目介绍和主页面搭建](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=135) | 项目入口、循环菜单和功能分发 | 直接 · 启动 | 从 main 进入 Login.start。登录成功才启动战斗，选择注册完成后会回到菜单。 | [App.java](../4、完整代码/src/com/itheima/App.java) 8–12<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 19–42 |
| [136 · 用户类和注册的业务](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=136) | 用户建模、校验、查重、保存 | 直接 · 注册 | 用户名 3～16 位且不能纯数字，密码 3～8 位且兼有字母和数字。两次输入一致才生成编号并保存。 | [User.java](../4、完整代码/src/com/itheima/bean/User.java) 3–13<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 54–61<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 63–95 |
| [137 · 验证码和登录业务的完整实现](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=137) | 随机验证码、身份校验、失败锁定 | 直接 · 登录 | 验证码错误只刷新验证码。通过验证后才检查密码，连续输错三次锁定该账号，成功后重置机会。 | [Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 98–106<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 118–138<br>[User.java](../4、完整代码/src/com/itheima/bean/User.java) 27–41 |
| [138 · 准备工作（编写游戏角色的继承结构）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=138) | 父类共性与两种子类的初始化 | 直接 · 角色 | 先看角色共有的名字、生命和攻防，再比较玩家按点数构造、敌人按类型与胜场构造。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 4–17<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 3–12<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 25–31 |
| [139 · 准备工作（创建敌我双方的角色）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=139) | 创建玩家和对手、管理对象生命周期 | 直接 · 角色 | 本局只调用一次 createHero。每场根据随机类型和已有胜场重新创建对手，避免沿用上一场的残血。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 17–25<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 44–54<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 28–36 |
| [140 · 战斗前（增强属性，选择敌人，打印血条）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=140) | 难度成长、随机选敌与血条展示 | 直接 · 角色 | 第 4 场已有 3 胜，敌人比基础值多 30 生命、9 攻击、6 防御。每回合按当前生命比例打印 20 格血条。 | [EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 28–36<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 67–71<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 75–81 |
| [141 · 战斗中（我方回合）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=141) | 玩家行动、技能消耗与伤害结算 | 直接 · 回合 | 先判断技能能否使用。强力一击扣 10 HP 后按 180% 攻击计算。生命吸取扣 10 HP 后随机恢复 0～20 HP。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 95–116<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 14–28<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–56 |
| [142 · 战斗中（敌方回合）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=142) | 敌方行动、枚举技能和临时状态 | 直接 · 回合 | 敌人存活才行动，随机选择普攻或技能。战士猛击，刺客连击，坦克防御，法师放火球。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 81–91<br>[EnemyCharacter.java](../4、完整代码/src/com/itheima/bean/EnemyCharacter.java) 42–62<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–56 |
| [143 · 战斗结算（恢复血量，增加属性，是否继续）](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=143) | 胜场累计、回血、每三胜成长、继续挑战 | 直接 · 结算 | 胜利随机回复 20～40 点且不超过上限。每三胜增加生命上限 30、攻击 5、防御 3，提高上限不等于回满。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 26–39<br>[HeroCharacter.java](../4、完整代码/src/com/itheima/bean/HeroCharacter.java) 30–36<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 119–127 |
| [144 · 游戏最终结算](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=144) | 战败与主动结束汇合、输出总胜场 | 直接 · 结算 | 战败用 break，主动结束让 continueGame 返回 false。两条路径共用胜场输出，本版结算后回到主菜单。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 25–29<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 38–42<br>[Login.java](../4、完整代码/src/com/itheima/ui/Login.java) 28–36 |
| [145 · 阶段项目的作业](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=145) | 忘记密码、蓝条、战败嘲讽、道具系统 | 未用 · 扩展 | 四项都是课后扩展，本版未实现。可从 User 的账号信息、玩家技能消耗、战败分支和行动菜单四处分别入手。 | — |

## 第 14 章 · 常用工具类（146–149）

| 分集与主题 | 知识点 | 对照 | 游戏里的用法或区别 | 源码与行号 |
|---|---|---|---|---|
| [146 · Math类和两道算法题](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=146) | Math 取整、极值、开方、幂和算法题 | 直接 · 回合 | 游戏用 max 防止负血、保证最低伤害，用 min 限制回血。判断质数和自幂数两道题未用于战斗。 | [Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 35–42<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 52–54 |
| [147 · System类和Object类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=147) | System、Object、toString 与 equals | 直接 · 角色 | System.in/out 负责交互，打印角色会调用重写的 toString。账号比较用 String.equals，角色类未重写 equals。 | [App.java](../4、完整代码/src/com/itheima/App.java) 9–14<br>[Character.java](../4、完整代码/src/com/itheima/bean/Character.java) 73–76<br>[FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 21–24 |
| [148 · 包装类](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=148) | 包装类、装箱拆箱、缓存与字符串转整数 | 直接 · 角色 | readPoints 用 Integer.parseInt 解析输入，非整数或超范围时捕获异常。这里返回 int，不依赖 Integer 缓存。 | [FightingGame.java](../4、完整代码/src/com/itheima/ui/FightingGame.java) 56–66 |
| [149 · BigInteger和BigDecimal](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=149) | BigInteger 大整数、BigDecimal 精确十进制与舍入 | 未用 · 扩展 | 目前生命、攻击和胜场都是 int。若增加按元标价的道具商店，可练习 BigDecimal。超大累计数值可考虑 BigInteger。 | — |
