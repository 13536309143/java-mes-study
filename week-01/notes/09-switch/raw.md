---
id: W01-C12-RAW
title: "switch 语句、表达式与 yield：Word 原文摘录"
status: 已有记录
---

# switch 语句、表达式与 yield：Word 原文摘录

来源：[12.7.docx](../12.7.docx)，文档段落 P1243～P1455。
段落号由 OOXML 正文中的段落顺序计算，不是 Word 页码；空段落会计入编号。
本文件是原有材料的顺序摘录，保留正文原句，不表示其中解释或生成代码已核实，也不据此认定本人已掌握。
Word 中已有教程或工具补充语句的，也作为来源材料保留，不冒充本人独立结论。

## 原文文字（按原顺序）

```text
P1243 | 选择语句 / switch语句
P1244 | switch(week ){
P1245 |     case 1:
P1246 |         跑步;
P1247 |         break;
P1248 |     case 2:
P1249 |         慢走;
P1250 |         break;
P1251 |     ...
P1252 |     default:
P1253 |         没有这个星期;
P1254 |         break;
P1255 | }
P1258 | package wjj.test;
P1260 | import java.util.Scanner;
P1262 | public class Demo17 {
P1263 |     public static void main(String[] args) {
P1264 |         /* 
P1265 |         需求：键盘录入星期数，显示今天的减肥活动。
P1266 |         周一，跑步
P1267 |         周二，游泳
P1268 |         周三，慢走
P1269 |         周四，动感单车
P1270 |         周五，拳击
P1271 |         周六，爬山
P1272 |         周日，好好吃一顿
P1273 |         */
P1275 |         // 1. 键盘录入星期数
P1276 |         Scanner sc = new Scanner(System.in);
P1277 |         System.out.println("请输入星期数：");
P1278 |         int week = sc.nextInt();
P1280 |         // 2. 利用switch语句完成减肥小案例
P1281 |         switch (week) {
P1282 |             case 1:
P1283 |                 System.out.println("跑步");
P1284 |                 break;
P1285 |             case 2:
P1286 |                 System.out.println("游泳");
P1287 |                 break;
P1288 |             case 3:
P1289 |                 System.out.println("慢走");
P1290 |                 break;
P1291 |             case 4:
P1292 |                 System.out.println("动感单车");
P1293 |                 break;
P1294 |             case 5:
P1295 |                 System.out.println("拳击");
P1296 |                 break;
P1297 |             case 6:
P1298 |                 System.out.println("爬山");
P1299 |                 break;
P1300 |             case 7:
P1301 |                 System.out.println("好好吃一顿");
P1302 |                 break;
P1303 |             default:
P1304 |                 System.out.println("没有这个星期");
P1305 |                 break;
P1306 |         }
P1308 |         sc.close(); // 建议释放资源
P1309 |     }
P1310 | }
P1311 | 代码逻辑解析
P1312 | 输入接收：通过 Scanner 类接收用户从键盘输入的星期数（整数），存入变量 week。
P1313 | 分支匹配：switch (week) 计算表达式的值，依次与 case 1 到 case 7 进行匹配。
P1314 | 活动输出：匹配成功则输出对应活动（如“跑步”、“游泳”等），执行后遇到 break 结束 switch 语句，防止穿透。
P1315 | 默认处理：若输入非 1-7 的数字，default 分支会捕获并提示“没有这个星期”。
P1316 | 选择语句的细节
P1318 | I. 表达式类型
P1319 | switch 括号内的表达式结果支持以下类型：
P1320 | 字符（char）
P1321 | 整数（byte、short、int）
P1322 | 枚举（JDK5 引入支持）
P1323 | 字符串 String（JDK7 引入支持，图中红字高亮标注）
P1324 | II. case 匹配值
P1325 | case 后面跟随的是被匹配的值，只能是真实的数据（常量），不能是变量或表达式。
P1326 | III. case 值唯一性
P1327 | 所有 case 后面的值不允许重复，必须互不相同。
P1328 | IV. break 作用
P1329 | break 表示中断、结束的意思，用于结束当前的 switch 语句（防止 case 穿透）。
P1330 | V. default 作用
P1331 | 当所有 case 情况都不匹配时，执行 default 处的内容（类似 if-else 的最后兜底）。
P1334 | switch其他语法
P1335 | 核心知识点模块
P1336 | default的位置和省略
P1337 | 探讨 default 分支在 switch 语句中的位置灵活性（可放在任意位置，但习惯放最后），以及何时可以省略。
P1338 | case穿透
P1339 | 对应前序细节说明中“漏写 break”的现象，即匹配成功后继续执行后续 case，直至遇到 break 或结束。
P1340 | switch新特性
P1341 | 指代 Java 新版本（如 JDK 12+）中引入的 switch 表达式、箭头语法（->）及返回值等新写法。
P1342 | switch和if第三种格式各自的使用场景
P1343 | 对比 switch（适合固定常量匹配，如星期、枚举）与 if-else if-else（适合区间判断、复杂逻辑条件）的选型。
P1346 | public class SwitchDemo4 {
P1347 |     public static void main(String[] args) {
P1348 |         /*
P1349 |          2. case穿透
P1350 |          在我们写代码的时候，如果break没有写，此时就会触发case穿透现象。
P1351 |          执行流程：
P1352 |          1. 拿着小括号中表达式的值跟下面的case进行匹配
P1353 |          2. 如果匹配上了，就会执行case里面的语句体，遇到break结束整个的switch（正常情况）
P1354 |          3. 如果在执行语句体的时候没有看到break，那么程序会继续执行下一个case的语句体，直到遇到break或者运行完整个switch为止
P1355 |         */
P1357 |         int number = 3;
P1358 |         switch (number) {
P1359 |             case 1:
P1360 |                 System.out.println("一");
P1361 |             case 2:
P1362 |                 System.out.println("二");
P1363 |             case 3:
P1364 |                 System.out.println("三");
P1365 |             default:
P1366 |                 System.out.println("没有这个星期");
P1367 |         }
P1368 |     }
P1369 | }
P1371 | 实际输出结果：
P1372 | 三
P1373 | 没有这个星期
P1377 | 合理利用 case 穿透来实现季节判断
P1378 | // 1. 键盘录入月份
P1379 | Scanner sc = new Scanner(System.in);
P1380 | System.out.println("请输入月份：");
P1381 | int month = sc.nextInt();
P1383 | // 2. 利用switch对month进行匹配
P1384 | switch (month) {
P1385 |     case 1:
P1386 |     case 2:
P1387 |     case 12:
P1388 |         System.out.println("冬季");
P1389 |         break;
P1390 |     case 3:
P1391 |     case 4:
P1392 |     case 5:
P1393 |         System.out.println("春季");
P1394 |         break;
P1395 |     case 6:
P1396 |     case 7:
P1397 |     case 8:
P1398 |         System.out.println("夏季");
P1399 |         break;
P1400 |     case 9:
P1401 |     case 10:
P1402 |     case 11:
P1403 |         System.out.println("秋季");
P1404 |         break;
P1405 |     default:
P1406 |         System.out.println("没有这个季节");
P1407 |         break;
P1408 | }
P1411 | JDK 12/14 引入的 switch 新特性（箭头语法）
P1412 | public class Main {
P1413 |     public static void main(String[] args) {
P1414 |         /*
P1415 |          3. switch新特性：JDK12预览版 JDK14正式版
P1416 |          一、箭头标签
P1417 |          二、case后面可以写多个值
P1418 |          三、switch可以有运行结果
P1419 |          四、yield关键字
P1420 |         */
P1422 |         int number = 3;
P1423 |         switch (number) {
P1424 |             case 1 -> System.out.println("一");
P1425 |             case 2 -> System.out.println("二");
P1426 |             case 3 -> System.out.println("三");
P1427 |             default -> System.out.println("没有这个星期");
P1428 |         }
P1429 |     }
P1430 | }
P1433 | switch 新特性中的“case 多值匹配”​ 写法
P1434 | int number = 3;
P1435 | switch (number) {
P1436 |     case 1, 2, 3, 4, 5 -> System.out.println("一");
P1437 |     case 6, 7, 8 -> System.out.println("二");
P1438 |     case 9, 10, 11 -> System.out.println("三");
P1439 |     default -> System.out.println("没有这个星期");
P1440 | }
P1443 | int a = 10;
P1444 | int b = 20;
P1445 | String operator = "+";
P1446 | String result = switch (operator) {
P1447 |     case "+" -> a + b;
P1448 |     case "-" -> a - b;
P1449 |     case "*" -> a * b;
P1450 |     case "/" -> a / b;
P1451 |     default -> 0;
P1452 | };
P1453 | System.out.println(result);
```

## 后续自由记录

本人可在此继续补充；AI 默认保留此文件不改写。
