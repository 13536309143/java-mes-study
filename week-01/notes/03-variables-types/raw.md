---
id: W01-C02-RAW
title: "变量、作用域与八种基本数据类型：Word 原文摘录"
status: 已有记录
---

# 变量、作用域与八种基本数据类型：Word 原文摘录

来源：[12.7.docx](../12.7.docx)，文档段落 P0081～P0362。
段落号由 OOXML 正文中的段落顺序计算，不是 Word 页码；空段落会计入编号。
本文件是原有材料的顺序摘录，保留正文原句，不表示其中解释或生成代码已核实，也不据此认定本人已掌握。
Word 中已有教程或工具补充语句的，也作为来源材料保留，不冒充本人独立结论。

## 原文文字（按原顺序）

```text
P0081 | 变量的定义格式
P0082 | 基本语法：
P0083 | 数据类型 变量名 = 数据值;
P0084 | 代码示例与解析（以 int a = 10; 为例）：
P0085 | • int：数据类型（为空间中存储的数据加入类型【限制】，区分整数、小数等）。
P0086 | • a：变量名（为小空间起的名字）。
P0087 | • 10：数据值（实际存在空间里面的数值）。
P0088 | • 右侧示意图表明：a 指向内存空间，内部存储数值 10。
P0089 | 常见数据类型（关键字）：
P0090 | 类型分类 关键字
P0091 | 整型 int
P0092 | 浮点数 double
P0096 | package wjj.test;
P0098 | public class Demo2 {
P0099 |     public static void main(String[] args) {
P0100 |     /* 微信余额：0元
P0101 |     支付宝余额：10元
P0102 |     银行卡余额：20元
P0103 |     问题一：请问现在一共有多少钱？
P0104 |      */
P0106 |         // 1. 定义一个变量记录微信的余额
P0107 |         double a = 0;
P0109 |         // 2. 定义一个变量记录支付宝的余额
P0110 |         double b = 10;
P0112 |         // 3. 定义一个变量记录银行卡的余额
P0113 |         double c = 20;
P0115 |         // 4. 输出现在总共有多少钱？
P0116 |         System.out.println(a + b + c);
P0117 |     }
P0118 | }
P0120 | 
[原文此处含图片：image3.png]
P0121 | package wjj.test;
P0123 | public class Demo2 {
P0124 |     public static void main(String[] args) {
P0125 |     /* 微信余额：0元
P0126 |     支付宝余额：10元
P0127 |     银行卡余额：20元
P0128 |     问题一：请问现在一共有多少钱？
P0129 |     // 问题二：微信收了10元红包，又发了2元红包，余额多少？ */
P0131 |     // 1. 定义一个变量记录微信的余额
P0132 |         double a = 100;
P0134 |     // 2. 定义一个变量记录支付宝的余额
P0135 |         double b = 10;
P0137 |     // 3. 定义一个变量记录银行卡的余额
P0138 |         double c = 20;
P0140 |     // 4. 输出现在总共有多少钱？
P0141 |         System.out.println(a + b + c);
P0143 |     // 5. 微信收了10元红包
P0144 |     // 原来的余额 + 10元红包 = 新的余额
P0145 |     // 让变量a记录新的余额
P0147 |     // 执行过程：
P0148 |     // 1. 计算 a + 10，此时变量a里面记录的是100，100 + 10，得到结果110
P0149 |     // 2. 再把110赋值给变量a，此时变量a原本记录的值，就被覆盖了
P0150 |         a = a + 10;
P0151 |         a = a - 2;
P0152 |         System.out.println(a);
P0153 |     }
P0154 | }
P0157 | package wjj.test;
P0159 | public class Demo3 {
P0160 |     public static void main(String[] args) {
P0161 |     /*
P0162 |     我方：义子          对方：长手
P0163 |     攻击：220           攻击：210
P0164 |     防御：85            防御：80
P0165 |     血量：1012.5        血量：1223.3
P0166 |     技能加成：1.2       技能加成：1.3
P0168 |     技能造成伤害的公式：攻击力 * 技能加成 - 对方防御力
P0169 |     普攻造成伤害的公式：攻击力 - 对方防御力
P0171 |     计算：
P0172 |     我方第一次进行普通攻击，造成多少伤害，对方还剩余多少血量？
P0173 |     我方第二次进行技能攻击，造成多少伤害，对方还剩余多少血量？
P0175 |     规则：经常发生改变的数据，用变量记录
P0176 |     */
P0178 |         // 1. 定义变量记录我方的攻击力
P0179 |         int attack1 = 220;
P0181 |         // 2. 定义变量记录我方的防御力
P0182 |         int defense1 = 85;
P0184 |         // 3. 定义变量记录我方的血量
P0185 |         double blood1 = 1012.5;
P0187 |         // 4. 定义变量记录我方技能加成
P0188 |         double skill1 = 1.2;
P0190 |         // 5. 定义变量记录对方的攻击力
P0191 |         int attack2 = 210;
P0193 |         // 6. 定义变量记录对方的防御力
P0194 |         int defense2 = 80;
P0196 |         // 7. 定义变量记录对方的血量
P0197 |         double blood2 = 1223.3;
P0199 |         // 8. 定义变量记录对方的技能加成
P0200 |         double skill2 = 1.3;
P0202 |         // 9. 我方第一次进行普通攻击，造成多少伤害，对方还剩余多少血量？
P0203 |         // 普攻造成伤害的公式：攻击力 - 对方防御力
P0204 |         double damage1 = attack1 - defense2;
P0205 |         blood2 = blood2 - damage1;
P0206 |         System.out.println(blood2);// 1083.3
P0208 |         // 10. 我方第二次进行技能攻击，造成多少伤害，对方还剩余多少血量？
P0209 |         // 技能造成伤害的公式：攻击力 * 技能加成 - 对方防御力
P0210 |         double damage2 = attack1 * skill1 - defense2;
P0211 |         blood2 = blood2 - damage2;
P0212 |         System.out.println(blood2);
P0213 |     }
P0214 | }
P0216 | 
[原文此处含图片：image4.png]
P0219 | 变量的注意事项
P0220 | 只能存一个值
P0221 | 变量名不允许重复定义
P0222 | 变量在使用之前一定要进行赋值
P0223 | 一条语句可以定义多个变量，也可以连续赋值
P0225 | package wjj.test;
P0227 | public class Demo4 {
P0228 |     public static void main(String[] args) {
P0229 |         /*
P0230 |     变量的注意事项：
P0231 |         1. 只能存一个值
P0232 |         2. 变量名不允许重复定义
P0233 |         3. 变量在使用之前一定要进行赋值
P0234 |         4. 一条语句可以定义多个变量，也可以连续赋值
P0235 |         */
P0237 | // 变量在使用之前一定要进行赋值
P0238 | /*int a;
P0239 | a = 10;
P0240 | System.out.println(a);*/
P0242 |         int a, b, c, d;
P0243 |         /*  a = 10;
P0244 |         b = 20;
P0245 |         c = 30;
P0246 |         d = 40;*/
P0248 |         a = b = c = d = 10;
P0250 |         System.out.println(a);
P0251 |         System.out.println(b);
P0252 |         System.out.println(c);
P0253 |         System.out.println(d);
P0254 |     }
P0255 | }
P0258 | 数据类型取值范围内存占用
P0259 | byte​-128 ~ 1271 字节
P0260 | short​-32768 ~ 327672 字节
P0261 | int​-2147483648 ~ 2147483647（10位数）4 字节
P0262 | long​-9223372036854775808 ~ 9223372036854775807（19位数）8 字节
P0264 | 数据类型取值范围内存占用
P0265 | float​-3.402×10³⁸ ~ 3.402×10³⁸4 字节
P0266 | double​-1.797×10³⁰⁸ ~ 1.797×10³⁰⁸8 字节
P0269 | 分类数据类型内存占用示例 / 取值
P0270 | 字符​char2 个字节'好'、'a'
P0271 | 布尔​boolean1 个字节true / false
P0278 | package wjj.test;
P0280 | public class Demo5 {
P0281 |     public static void main(String[] args) {
P0282 |     /*
P0283 |     定义8种数据类型的变量。
P0285 |     整数类型：byte、short、int、long
P0286 |     浮点类型：float、double
P0287 |     字符类型：char
P0288 |     布尔类型：boolean
P0290 |     变量的定义格式：
P0291 |     数据类型 变量名 = 数据值;
P0292 |     */
P0294 |         // 1. define byte类型的变量
P0295 |         byte b = 127;
P0296 |         System.out.println(b);
P0298 |         // 2. define short类型的变量
P0299 |         short s = 32767;
P0300 |         System.out.println(s);
P0302 |         // 3. define int类型的变量
P0303 |         int i = 2147483647;
P0304 |         System.out.println(i);
P0306 |         // 4. define long类型的变量
P0307 |         long l = 9223372036854775807L;
P0308 |         System.out.println(l);
P0310 |         // 5. define float类型的变量
P0311 |         float f = 3.14f;
P0312 |         System.out.println(f);
P0314 |         // 6. define double类型的变量
P0315 |         double d = 2.71828;
P0316 |         System.out.println(d);
P0318 |         // 7. define char类型的变量
P0319 |         char c = 'A';
P0320 |         System.out.println(c);
P0322 |         // 8. define boolean类型的变量
P0323 |         boolean flag = true;
P0324 |         System.out.println(flag);
P0325 |     }
P0326 | }
P0328 | 
[原文此处含图片：image5.png]
P0330 | package wjj.test;
P0332 | public class Demo6 {
P0333 |     public static void main(String[] args) {
P0335 |         // BMI = 体重 / 身高的平方
P0337 |         // 1. 定义变量记录我的体重 68.9KG
P0338 |         double weight = 88.9;
P0340 |         // 2. 定义变量记录我的身高
P0341 |         double height = 1.78;
P0343 |         // 3. 计算BMI
P0344 |         double bmi = weight / (height * height);
P0345 |         System.out.println(bmi);
P0346 |     }
P0347 | }
P0350 | 知识点模块内容说明
P0351 | 数据类型分类​分为 基本数据类型​ 与 引用数据类型（如 String、数组等）。
P0352 | 四类八种​整数：byte/short/int/long
P0353 | 小数：float/double
P0354 | 字符：char
P0355 | 布尔：boolean
P0356 | 取值范围大小​double > float > long > int > short > byte
P0357 | （小数类型范围整体大于整数，double 范围最大）
P0358 | 字面量后缀​long 需加 L（如 long l = 100L;）
P0359 | float 需加 F（如 float f = 3.14F;）
```

## 原文插图

P0120：

![原文插图 image3.png](../source-assets/image3.png)

P0216：

![原文插图 image4.png](../source-assets/image4.png)

P0328：

![原文插图 image5.png](../source-assets/image5.png)


## 后续自由记录

本人可在此继续补充；AI 默认保留此文件不改写。
