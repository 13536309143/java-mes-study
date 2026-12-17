---
id: W01-C11-RAW
title: "if 分支、嵌套判断与业务边界：Word 原文摘录"
status: 已有记录
---

# if 分支、嵌套判断与业务边界：Word 原文摘录

来源：[12.7.docx](../12.7.docx)，文档段落 P0960～P1242。
段落号由 OOXML 正文中的段落顺序计算，不是 Word 页码；空段落会计入编号。
本文件是原有材料的顺序摘录，保留正文原句，不表示其中解释或生成代码已核实，也不据此认定本人已掌握。
Word 中已有教程或工具补充语句的，也作为来源材料保留，不冒充本人独立结论。

## 原文文字（按原顺序）

```text
P0960 | 判断语句格式/if语句（while，if-else）
P0962 | public static void main(String[] args) {
P0963 |     /*
P0964 |         定义一个变量表示人的体温，对体温进行判断是否大于等于38度，如果超过打印语音警告
P0965 |     */
P0967 |     // 1. 定义一个变量表示人的体温
P0968 |     double bodyTemperature = 37.5;
P0970 |     // 2. 对体温进行判断
P0971 |     if (bodyTemperature >= 38) {
P0972 |         System.out.println("语音警告，当前体温已经超过了38度");
P0973 |     }
P0974 | }
P0977 | package wjj.test;
P0978 | import java.util.Scanner; // 需手动导入
P0980 | public class Demo16 {
P0981 |     public static void main(String[] args) {
P0982 |     /*
P0983 |         需求：初始最大生命200，受到X点伤害，技能恢复Y点血，X和Y由键盘录入而来
P0984 |         假设，游戏人物不会死亡，最少1点血
P0985 |         问：最终游戏人物血量是多少？
P0986 |     */
P0988 |         // 1. 定义变量记录游戏人物的生命值
P0989 |         int hp = 200;
P0991 |         // 2. 键盘录入一个值，表示当前人物受到的伤害
P0992 |         System.out.println("请输入当前人物受到的伤害：");
P0993 |         Scanner sc = new Scanner(System.in);
P0994 |         int hurt = sc.nextInt();
P0996 |         // 3. 计算当前的血量（受伤害）
P0997 |         hp = hp - hurt;
P0999 |         // 游戏人物不会死亡，最少1点血
P1000 |         if (hp <= 0) {
P1001 |             hp = 1;
P1002 |         }
P1004 |         // 4. 键盘录入一个值，表示技能回复的血量
P1005 |         System.out.println("请输入技能回复的血量：");
P1006 |         int add = sc.nextInt();
P1008 |         // 5. 计算当前游戏人物的血量（回血）
P1009 |         hp = hp + add;
P1011 |         // 血量上限为200（图6逻辑）
P1012 |         if (hp > 200) {
P1013 |             hp = 200;
P1014 |         }
P1016 |         System.out.println("当前游戏人物的血量是：" + hp);
P1017 |         sc.close(); // 建议关闭资源
P1018 |     }
P1020 | }
P1024 | 1. if-else 双分支
P1025 | if (关系表达式) {
P1026 |     语句体A; // 条件成立执行
P1027 | } else {
P1028 |     语句体B; // 条件不成立执行
P1029 | }
P1031 | 2. if-else if-...-else 多分支
P1032 | if (关系表达式A) {
P1033 |     语句体A;
P1034 | } else if (关系表达式B) {
P1035 |     语句体B;
P1036 | } else if (关系表达式C) {
P1037 |     语句体C;
P1038 | } 
P1039 | ...
P1040 | else {
P1041 |     语句体N; // 所有条件均不成立时执行（可省略）
P1042 | }
P1047 | public static void main(String[] args) {
P1048 |     /*
P1049 |         需求：定义一个小数表示考试成绩
P1050 |         判断学生的考试成绩，如果大于等于60分输出通过，否则不通过。
P1051 |     */
P1053 |     // 1. 定义一个小数表示考试成绩
P1054 |     double score = 80;
P1056 |     // 2. 判断学生的考试成绩，如果大于等于60分输出通过，否则不通过。
P1057 |     if (score >= 60) {
P1058 |         System.out.println("通过");
P1059 |     } else {
P1060 |         System.out.println("不通过");
P1061 |     }
P1062 | }
P1064 | If嵌套
P1066 | public static void main(String[] args) {
P1067 |     /*
P1068 |         需求：定义一个小数表示考试成绩
P1069 |         判断学生的考试成绩，如果大于等于60分输出通过，否则不通过。
P1070 |     */
P1072 |     // 1. 定义一个小数表示考试成绩
P1073 |     double score = 200;
P1075 |     // 2. 判断学生的考试成绩，如果大于等于60分输出通过，否则不通过。
P1076 |     // 先对成绩是否合理
P1077 |     if (score >= 0 && score <= 100) {
P1078 |         if (score >= 60) {
P1079 |             System.out.println("通过");
P1080 |         } else {
P1081 |             System.out.println("不通过");
P1082 |         }
P1083 |     } else {
P1084 |         System.out.println("不合理");
P1085 |     }
P1086 | }
P1089 |     /*
P1090 |         需求：小明买一顿烧烤50元，对比饿了么(9折)与美单(满30减10)
P1091 |         细节：变量只在所在的大括号中有效（作用域）
P1092 |         扩展：数据由键盘录入
P1093 |     */
P1095 | import java.util.Scanner; // 需手动导入
P1097 | public static void main(String[] args) {
P1098 |     // 1. 定义一个变量记录价格
P1099 |     Scanner sc = new Scanner(System.in);
P1100 |     System.out.println("请输入订单的价格：");
P1101 |     double price = sc.nextDouble();
P1103 |     // 2. 计算两个APP优惠之后的价格
P1104 |     double price1 = price * 0.9; // 饿了么App（全场9折）
P1105 |     System.out.println(price1);  // 打印饿了么折后价
P1107 |     double price2 = 0;
P1108 |     if (price >= 30) {
P1109 |         // 美单：满30减10元
P1110 |         price2 = price - 10;
P1111 |     } else {
P1112 |         // 原价
P1113 |         price2 = price;
P1114 |     }
P1115 |     System.out.println(price2);  // 打印美单实际价
P1117 |     // 3. 判断哪家更划算
P1118 |     if (price1 < price2) {
P1119 |         System.out.println("饿了么App最便宜");
P1120 |     } else {
P1121 |         System.out.println("美单App最便宜");
P1122 |     }
P1123 |     
P1124 |     sc.close(); // 建议关闭资源
P1125 | }
P1127 | 卡拉兹函数（Collatz function）是一个经典的数学猜想，也是编程入门中训练 if-else 分支 + 循环​ 的绝佳案例。结合你之前学习的成绩判断、外卖满减（奇偶/条件分支）以及 Scanner 交互，我们来拆解并实现它。
P1128 | 核心规则与历史知识点串联
P1129 | 偶数：f(n) = n / 2
P1130 | 奇数：f(n) = 3n + 1
P1131 | 分支逻辑：本质是多条件二选一（奇偶判断），完美呼应你上轮的“外卖对比/成绩二选一”（双分支 if-else），以及“成绩分级”（多分支）。这里用取模运算 n % 2 == 1 判断奇偶。
P1132 | 循环特性：卡拉兹猜想要求“重复上述规则，直到 n 变为 1 停止”，因此需要引入 while 循环（历史已覆盖单/双/多分支，此处自然延伸至循环+分支）。
P1133 | 基础实现（单次计算，契合图中示例）
P1134 | 图中示例为“输入一个数，输出一次变换后的结果”（输入1→4，输入2→1）。
P1135 | import java.util.Scanner;
P1137 | public class CollatzDemo {
P1138 |     public static void main(String[] args) {
P1139 |         Scanner sc = new Scanner(System.in);
P1140 |         System.out.println("请输入正整数 n：");
P1141 |         int n = sc.nextInt();
P1142 |         
P1143 |         // 数据合法性校验（呼应上轮成绩 0~100 校验 / 价格>0）
P1144 |         if (n > 0) {
P1145 |             int result;
P1146 |             // 奇偶判断：双分支 if-else（呼应外卖/成绩二选一）
P1147 |             if (n % 2 == 1) { 
P1148 |                 // 奇数：3n + 1
P1149 |                 result = 3 * n + 1;
P1150 |             } else {
P1151 |                 // 偶数：n / 2
P1152 |                 result = n / 2;
P1153 |             }
P1154 |             System.out.println("输出：" + result);
P1155 |         } else {
P1156 |             System.out.println("输入不合理，需为正整数");
P1157 |         }
P1158 |         sc.close();
P1159 |     }
P1160 | }
P1161 | 测试对照：
P1162 | 输入 1（奇数）→ 输出 4（契合示例1）
P1163 | 输入 2（偶数）→ 输出 1（契合示例2）
P1164 | 输入 3（奇数）→ 输出 10
P1165 | 进阶实现（完整卡拉兹猜想：循环打印过程）
P1166 | 真实算法题通常要求“不断变换，直到变为 1，并打印每一步”（如 3→10→5→16→8→4→2→1）。
P1167 | import java.util.Scanner;
P1169 | public class CollatzFull {
P1170 |     public static void main(String[] args) {
P1171 |         Scanner sc = new Scanner(System.in);
P1172 |         System.out.println("请输入正整数 n：");
P1173 |         int n = sc.nextInt();
P1174 |         
P1175 |         // 合法性校验（嵌套 if 呼应历史）
P1176 |         if (n > 0) {
P1177 |             // while 循环：只要 n 不为 1 就持续变换
P1178 |             while (n != 1) {
P1179 |                 // 奇偶分支（单步逻辑同上）
P1180 |                 if (n % 2 == 1) {
P1181 |                     n = 3 * n + 1;
P1182 |                 } else {
P1183 |                     n = n / 2;
P1184 |                 }
P1185 |                 System.out.print(n + " "); // 打印每一步结果
P1186 |             }
P1187 |             System.out.println("\n最终到达 1");
P1188 |         } else {
P1189 |             System.out.println("输入需为正整数");
P1190 |         }
P1191 |         sc.close();
P1192 |     }
P1193 | }
P1194 | 运行示例（输入 3）：
P1195 | 10 5 16 8 4 2 1（完整过程）
P1199 | // 1. 定义变量记录商品的价格
P1200 | double price = 20;
P1201 | // 2. 定义变量记录使用优惠券之后，可以少付的钱
P1202 | double discountPrice = 0;
P1204 | // 3. 计算使用优惠券之后，可以少付的钱
P1205 | if (price > 0) {
P1206 |     if (price >= 0 && price < 10) { // 注意：外层已保证>0，此处>=0略冗余
P1207 |         discountPrice = 0;
P1208 |     } else if (price >= 10 && price < 50) {
P1209 |         discountPrice = 8;
P1210 |     } else if (price >= 50 && price < 100) {
P1211 |         discountPrice = 30;
P1212 |     } else if (price >= 100 && price < 200) {
P1213 |         discountPrice = 50;
P1214 |     } else {
P1215 |         discountPrice = 90;
P1216 |     }
P1217 | } else {
P1218 |     System.out.println("商品价格有误");
P1219 | }
P1221 | System.out.println("使用优惠券之后，可以少付的钱：" + discountPrice);
P1224 | 扩展：完整满减+实付（整合历史 Scanner 交互）
P1225 | 结合你上轮外卖对比的键盘录入，动态输入价格：
P1226 | Scanner sc = new Scanner(System.in);
P1227 | System.out.println("输入商品价格：");
P1228 | double price = sc.nextDouble();
P1229 | double discountPrice = 0;
P1231 | if (price > 0) {
P1232 |     if (price < 10) discountPrice = 0;
P1233 |     else if (price < 50) discountPrice = 8;
P1234 |     else if (price < 100) discountPrice = 30;
P1235 |     else if (price < 200) discountPrice = 50;
P1236 |     else discountPrice = 90;
P1237 |     
P1238 |     System.out.println("原价：" + price + "，优惠：" + discountPrice + "，实付：" + (price - discountPrice));
P1239 | } else {
P1240 |     System.out.println("价格有误");
P1241 | }
P1242 | sc.close();
```

## 后续自由记录

本人可在此继续补充；AI 默认保留此文件不改写。
