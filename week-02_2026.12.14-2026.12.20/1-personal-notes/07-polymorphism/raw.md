---
id: W02-C12-RAW
title: "多态、字段隐藏与安全转型"
status: 已有记录
---

# 多态、字段隐藏与安全转型 · 原文

[12.14.docx](../12.14.docx)　P1131～P1570 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch07)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P1131 | 快速回答
P1132 | 这页是整条线的"收网"：前面讲的继承、虚方法表、权限，全都是为了撑起多态
P1133 | 构造方法负责"怎么造对象"，虚方法表解释"方法怎么找"，权限修饰符划定"谁能看"——而这页的多态，是这三者的最终应用场景。
P1135 | 一、三个核心点（图里原文拆解）
P1136 | ① 什么是多态
P1137 | 多态：事物的多种形态。
P1138 | 同一个对象，换个身份看，就是不同的东西。一只猫，站在"猫"的角度是猫，站在"动物"的角度是动物。
P1139 | ② 表现形式（唯一语法）
P1140 | 父类类型 对象名称 = 子类对象;
P1141 | ③ 三个前提（缺一不可）
P1142 | 有继承/实现关系
P1143 | 有父类引用指向子类对象
P1144 | 有方法重写
P1146 | 二、一段最小可运行示例
P1147 | class Animal {
P1148 |     public void eat(){
P1149 |         System.out.println("动物在吃东西");
P1150 |     }
P1151 | }
P1152 | class Cat extends Animal {          // 前提1：继承
P1153 |     @Override
P1154 |     public void eat(){              // 前提3：重写
P1155 |         System.out.println("猫吃鱼");
P1156 |     }
P1157 |     public void catchMouse(){
P1158 |         System.out.println("猫抓老鼠");
P1159 |     }
P1160 | }
P1161 | // 测试Animal a = new Cat();   // 前提2：父类引用指向子类对象
P1162 | a.eat();                // 输出：猫吃鱼
P1163 | 三行代码，三个前提全齐了。
P1165 | 三、为什么输出"猫吃鱼"？——接上上一页的虚方法表
P1166 | 编译期：看引用类型 Animal → 检查 Animal 有 eat() 吗？有，通过
P1167 | 运行期：看实际对象 Cat   → 查 Cat 的虚方法表 → eat 槽位已被改写
P1168 |        → 跳到 Cat 的 eat 地址
P1169 | 这就是动态绑定。如果 Cat 没重写 eat，虚方法表里就是 Animal 的地址，输出"动物在吃东西"。
P1170 | 所以"三个前提"不是死规矩：前提3（重写）决定了多态有没有意义——不重写，调出来还是父类的实现，那这个"多态"就是空壳。
P1172 | 四、多态里最容易考砸的一点：成员访问规则
表5 | 成员类型 | 编译看谁 | 运行看谁 | 结果
表5 | 成员方法​ | 父类 | 子类（重写版） | 动态绑定 ✅
表5 | 成员变量​ | 父类 | 父类​ | 无多态 ❌
表5 | 静态方法​ | 父类 | 父类​ | 无多态 ❌
P1173 | class Fu {
P1174 |     int num = 10;
P1175 |     public void show(){ System.out.println("Fu show"); }
P1176 |     public static void staticShow(){ System.out.println("Fu static"); }
P1177 | }class Zi extends Fu {
P1178 |     int num = 20;
P1179 |     @Override
P1180 |     public void show(){ System.out.println("Zi show"); }
P1181 |     public static void staticShow(){ System.out.println("Zi static"); }
P1182 | }
P1183 | Fu f = new Zi();
P1184 | f.show();        // Zi show      ← 方法：看子类
P1185 | System.out.println(f.num);  // 10   ← 变量：看父类
P1186 | f.staticShow();  // Fu static   ← 静态：看父类
P1187 | 口诀：
P1188 | 变量静态看左边，实例方法看右边。
P1189 | 原因也很清楚：变量和静态方法不进虚方法表，没有动态绑定的机制，编译期就定死了。
P1191 | 五、多态的"代价"：无法直接调子类特有方法
P1192 | Animal a = new Cat();
P1193 | a.eat();            // ✓
P1194 | a.catchMouse();     // ❌ 编译报错！Animal 里没有这方法
P1195 | 解决办法：向下转型
P1196 | if (a instanceof Cat) {      // 先判断，防 ClassCastException
P1197 |     Cat c = (Cat) a;
P1198 |     c.catchMouse();          // ✓
P1199 | }
表6 | 转型方向 | 写法 | 安全性
表6 | 向上转型 | Animal a = new Cat(); | 自动，绝对安全
表6 | 向下转型 | Cat c = (Cat) a; | 强制，可能抛异常
P1200 | JDK 14+ 的简化写法：if (a instanceof Cat c) { c.catchMouse(); } —— 判断+转型一步到位。
P1202 | 六、多态到底有什么用？（新手最大的疑问）
P1203 | 反面：不用多态
P1204 | public void feed(Cat c){ c.eat(); }public void feed(Dog d){ d.eat(); }public void feed(Pig p){ p.eat(); }   // 动物一多，方法爆炸
P1205 | 正面：用多态
P1206 | public void feed(Animal a){
P1207 |     a.eat();     // 传什么吃什么，永远不用改
P1208 | }
P1209 | Animal[] zoo = {new Cat(), new Dog(), new Pig()};for (Animal a : zoo) {
P1210 |     a.eat();     // 各自吃各自的，循环体一行搞定
P1211 | }
P1212 | 核心价值：把"变化的部分"（具体是哪种动物）和"不变的部分"（喂食的流程）解耦。新增一个 Tiger 类，不用动任何已有代码——这就是设计原则里的开闭原则。
P1214 | 七、考题速答三连
P1215 | Q：三个前提里，哪个决定了多态"有意义"？
P1216 | A：方法重写。没重写，查虚方法表拿到的还是父类地址，多态形同虚设。
P1217 | Q：private、final、static 方法能多态吗？
P1218 | A：都不能。它们不进虚方法表，编译期绑定（静态绑定）。
P1219 | Q：构造方法能多态吗？
P1220 | A：不能。构造方法不被继承，且创建时类型必须是明确的具体类。
P1224 | E:\java-mes-study\week-02\com\itheima\test1
P1228 | 代码已按包结构整理好并打包。说明一点：沙盒环境只有 JRE（没有 javac，且无权限安装、网络也拉不到 JDK），所以我没能实际跑一遍，但代码是按 Java 11 语法逐行核对的，贴进 IDEA 即可运行。
P1229 | 学生管理系统多态案例.zip
P1231 | 完整代码（共 6 个类，包名 com.itheima.test1）
P1232 | ① Person.java —— 父类（抽取共性）
P1233 | package com.itheima.test1;
P1235 | /**
P1236 |  * 父类：人（抽取学生、老师、管理员三者的共性）
P1237 |  * 属性：姓名、账号、密码
P1238 |  * 行为：work（工作）
P1239 |  */
P1240 | public abstract class Person {
P1242 |     private String name;      // 名字
P1243 |     private String username;  // 账号
P1244 |     private String password;  // 密码
P1246 |     // ===== 构造方法 =====
P1247 |     public Person() {
P1248 |     }
P1250 |     public Person(String name, String username, String password) {
P1251 |         this.name = name;
P1252 |         this.username = username;
P1253 |         this.password = password;
P1254 |     }
P1256 |     // ===== getter / setter =====
P1257 |     public String getName() { return name; }
P1258 |     public void setName(String name) { this.name = name; }
P1260 |     public String getUsername() { return username; }
P1261 |     public void setUsername(String username) { this.username = username; }
P1263 |     public String getPassword() { return password; }
P1264 |     public void setPassword(String password) { this.password = password; }
P1266 |     // ===== 行为 =====
P1267 |     /** 工作方法：交给各子类各自实现（多态的关键） */
P1268 |     public abstract void work();
P1269 | }
P1270 | ② Student.java
P1271 | package com.itheima.test1;
P1273 | public class Student extends Person {
P1275 |     public Student() {
P1276 |     }
P1278 |     public Student(String name, String username, String password) {
P1279 |         super(name, username, password);   // 父类属性交给父类赋
P1280 |     }
P1282 |     @Override
P1283 |     public void work() {
P1284 |         System.out.println("学生的工作是学习~");
P1285 |     }
P1286 | }
P1287 | ③ Teacher.java
P1288 | package com.itheima.test1;
P1290 | public class Teacher extends Person {
P1292 |     public Teacher() {
P1293 |     }
P1295 |     public Teacher(String name, String username, String password) {
P1296 |         super(name, username, password);
P1297 |     }
P1299 |     @Override
P1300 |     public void work() {
P1301 |         System.out.println("老师的工作是教书~");
P1302 |     }
P1303 | }
P1304 | ④ Admin.java
P1305 | package com.itheima.test1;
P1307 | public class Admin extends Person {
P1309 |     public Admin() {
P1310 |     }
P1312 |     public Admin(String name, String username, String password) {
P1313 |         super(name, username, password);
P1314 |     }
P1316 |     @Override
P1317 |     public void work() {
P1318 |         System.out.println("管理员的工作是管理网站~");
P1319 |     }
P1320 | }
P1321 | ⑤ StudentManager.java —— 多态入口
P1322 | package com.itheima.test1;
P1324 | import java.util.ArrayList;
P1326 | public class StudentManager {
P1328 |     private ArrayList<Person> users = new ArrayList<>();
P1330 |     /**
P1331 |      * 参数是父类型 Person，所以能接收 Person 及其所有子类对象
P1332 |      */
P1333 |     public void register(Person person) {
P1334 |         if (person == null) {
P1335 |             System.out.println("注册失败：用户信息为空");
P1336 |             return;
P1337 |         }
P1339 |         System.out.println("姓名为" + person.getName()
P1340 |                 + "的账户注册成功，账号" + person.getUsername()
P1341 |                 + "，密码" + person.getPassword());
P1343 |         person.work();          // 动态绑定：传谁调谁
P1344 |         users.add(person);
P1345 |     }
P1347 |     public void showAllUsers() {
P1348 |         System.out.println("---------- 当前已注册 " + users.size() + " 人 ----------");
P1349 |         for (Person p : users) {
P1350 |             System.out.print("【" + p.getName() + "】");
P1351 |             p.work();
P1352 |         }
P1353 |         System.out.println("--------------------------------------");
P1354 |     }
P1356 |     public ArrayList<Person> getUsers() {
P1357 |         return users;
P1358 |     }
P1359 | }
P1360 | ⑥ Test.java —— 测试类
P1361 | package com.itheima.test1;
P1363 | public class Test {
P1364 |     public static void main(String[] args) {
P1366 |         // 1. 创建学生对象
P1367 |         Student stu = new Student("张三", "zhangsan", "123456");
P1369 |         // 2. 创建管理系统对象
P1370 |         StudentManager sm = new StudentManager();
P1372 |         // 3. 把 stu 注册进系统
P1373 |         sm.register(stu);
P1375 |         // 4. 老师、管理员同样注册（同一个方法，通吃所有角色）
P1376 |         sm.register(new Teacher("李四", "lisi", "12345678"));
P1377 |         sm.register(new Admin("王五", "wangwu", "admin888"));
P1379 |         // 5. 展示所有已注册角色
P1380 |         sm.showAllUsers();
P1382 |         // 6. 向下转型演示
P1383 |         Person p = new Student("赵六", "zhaoliu", "666888");
P1384 |         p.work();                        // 多态：调 Student 的 work
P1385 |         if (p instanceof Student) {      // 先判断，防 ClassCastException
P1386 |             Student s2 = (Student) p;
P1387 |             System.out.println("向下转型成功，取到账号：" + s2.getUsername());
P1388 |         }
P1389 |     }
P1390 | }
P1392 | 预期输出
P1393 | 姓名为张三的账户注册成功，账号zhangsan，密码123456
P1394 | 学生的工作是学习~
P1395 | 姓名为李四的账户注册成功，账号lisi，密码12345678
P1396 | 老师的工作是教书~
P1397 | 姓名为王五的账户注册成功，账号wangwu，密码admin888
P1398 | 管理员的工作是管理网站~
P1399 | ---------- 当前已注册 3 人 ----------
P1400 | 【张三】学生的工作是学习~
P1401 | 【李四】老师的工作是教书~
P1402 | 【王五】管理员的工作是管理网站~
P1403 | --------------------------------------
P1404 | 学生的工作是学习~
P1405 | 向下转型成功，取到账号：zhaoliu
P1409 | 1.什么是多态?
P1410 | 事物的多种形态
P1411 | 2.多态的表现形式?
P1412 | Fu f= new Zi ();
P1413 | 3.多态的前提?
P1414 | 有继承/实现关系有父类引用指向子类对象有方法的重写
P1415 | 4.多态的好处?
P1416 | 好处二:如果进行方法重写，利用多态调用方法，可以调用不同子类中重写的方法
P1417 | 好处一:方法中使用父类型作为参数，可接收父类对象+所有子类对象
P1421 | 成员变量编译运行看左边，成员方法编译看左边、运行看右边
P1423 | 一、代码还原
P1424 | Fu.java（父类）
P1425 | package com.itheima.test2;
P1426 | public class Fu {
P1427 |     String name = "Fu";
P1429 |     public void fuShow(){
P1430 |         System.out.println("父类的fuShow方法被调用了~");
P1431 |     }
P1433 |     public void show(){
P1434 |         System.out.println("父类的show方法被调用了~");
P1435 |     }
P1436 | }
P1437 | Zi.java（子类）
P1438 | package com.itheima.test2;
P1439 | public class Zi extends Fu {
P1440 |     String name = "Zi";
P1442 |     // 子类独有的方法（父类没有）
P1443 |     public void ziShow(){
P1444 |         System.out.println("子类的ziShow方法被调用了~");
P1445 |     }
P1447 |     // 子类重写父类的方法
P1448 |     @Override
P1449 |     public void show(){
P1450 |         System.out.println("子类重写的show方法被调用了~");
P1451 |     }
P1452 | }
P1453 | Test.java
P1454 | Fu f = new Zi();    // 多态：左边 Fu，右边 Zi
P1455 | f.show();
P1457 | 二、核心口诀（图里注释原文）
表7 | 调用类型 | 编译 | 运行 | 口诀
表7 | 成员变量​ | 看左边（Fu） | 看左边（Fu） | 两边都看左​
表7 | 成员方法​ | 看左边（Fu） | 看右边（Zi） | 编译左，运行右​
P1458 | 图中注释写得很直白：
P1459 | 变量调用 → "编译看左边，运行也看左边"
P1460 | 方法调用 → "编译看左边，运行看右边"
P1463 | 一、问题一：为什么调用 fuShow() 程序没有报错？
P1464 | Fu f = new Zi();
P1465 | f.fuShow();     // ✅ 不报错
P1466 | 因为 fuShow() 是父类自己定义的方法。
P1467 | 回顾"编译看左边"：编译期只检查引用类型 Fu​ 里有没有这个方法。
P1468 | Fu 里有 fuShow() → 编译通过。
P1469 | 那运行呢？运行时去查 Zi 的虚方法表：
P1470 | Zi 的虚方法表
P1471 | ┌────────────────────────┐
P1472 | │ fuShow  → 0x0022       │  ← Fu 的地址（Zi 没重写）
P1473 | │ show    → 0x0100       │  ← Zi 自己的地址（重写了）
P1474 | └────────────────────────┘
P1475 | 子类没重写 fuShow，表里这一格沿用的还是父类的地址，所以跳过去执行的仍然是父类那份代码。
P1476 | 一句话：没重写的方法，编译能过（父类有），运行走父类（表里是父类地址）。
P1478 | 二、问题二：程序运行的结果是什么？
P1479 | 代码顺序：
P1480 | f.show();       // ①
P1481 | f.fuShow();     // ②
P1482 | 控制台输出：
P1483 | 子类重写的show方法被调用了~
P1484 | 父类的fuShow方法被调用了~
P1485 | 对照看就很清楚：
表8 | 调用 | 编译看左（Fu 有吗） | 运行看右（Zi 重写了吗） | 实际执行
表8 | f.show() | ✅ 有 | ✅ 重写了 | Zi 的 show​
表8 | f.fuShow() | ✅ 有 | ❌ 没重写 | Fu 的 fuShow​
P1486 | 这正是上一页那句注释的实证："如果子类没有重写父类里面的方法，使用的还是父类的"。
P1488 | 三、问题三：为什么调用 ziShow() 报错？
P1489 | f.ziShow();     // ❌ 编译报错：找不到符号
P1490 | 因为编译时看的是左边（Fu），而 Fu 里根本没有 ziShow()。
P1491 | 注意这个错误的性质：它是编译期错误，不是运行期错误。
P1492 | 也就是说这段代码根本编译不过、压根跑不起来——跟堆里那个对象是不是 Zi 一点关系都没有。
P1493 | 编译期：Fu 有 ziShow 吗？ → 没有 → 直接红叉，停止
P1494 |         （不会走到运行期那一步）
P1495 | 弊端总结（图里原话）：多态下无法调用子类的特有方法。
P1496 | 这是多态唯一的代价：换来通用性的同时，牺牲了对子类独有功能的直接访问。
P1498 | 四、解决多态的弊端：向下转型
P1499 | Zi z = (Zi) f;      // 把父类引用"转回"子类类型
P1500 | z.ziShow();         // ✅ 现在可以调了
P1501 | 原理：f 指向的本来就是一个 Zi 对象（只是穿了爸爸的衣服），把衣服脱掉、还原成 Zi 类型，自然就能用 Zi 的全部功能。
P1502 | 但这里有个大坑，图里没写，开发必须写：
P1503 | // ⚠️ 危险写法Zi z = (Zi) f;
P1504 | // ✅ 安全写法if (f instanceof Zi) {
P1505 |     Zi z = (Zi) f;
P1506 |     z.ziShow();
P1507 | }
P1508 | 如果不判断就强转，对象类型不匹配会直接抛 ClassCastException（类型转换异常），程序崩溃。
P1509 | JDK 14+ 简化写法：if (f instanceof Zi z) { z.ziShow(); } —— 判断 + 转型 + 声明变量，一行搞定。
P1511 | 五、注意点：转型的铁律（图里最后两行）
P1512 | 爷爷 → 爸爸 → 儿子
P1513 | // 创建了爸爸的对象，赋值给了爷爷类型Ye ye = new Ba();
P1514 | // 强制类型转换时：只能转到爸爸类型，不能转成儿子类型Ba b  = (Ba) ye;      // ✅ 可以（还原成本来的类型）Son s = (Son) ye;     // ⚠️ 编译能过，运行必抛 ClassCastException
P1515 | 为什么？
表9 |  | 说明
表9 | 堆里的真实对象 | 创建时是什么，一辈子就是什么（new Ba() 就是 Ba）
表9 | 向上转型 | 自动，永远安全（爸爸当然是爷爷）
表9 | 向下转型 | 强制，只能还原回它本来的真实类型​
P1516 | 核心原则：转型不改变对象的真实类型，改变的只是"你透过什么类型的眼镜看它"。
P1517 | 一个 Ba 对象，无论你怎么转，它永远变不成 Son —— 所以转 Son 必然失败。
P1519 | 六、完整验证代码（可直接跑）
P1520 | package com.itheima.test2;
P1521 | public class Test {
P1522 |     public static void main(String[] args) {
P1524 |         Fu f = new Zi();          // 多态：儿子穿爸爸的衣服
P1526 |         // ① 成员变量：两边看左
P1527 |         System.out.println(f.name);   // Fu
P1529 |         // ② 成员方法：编译看左，运行看右
P1530 |         f.show();                     // 子类重写的show方法被调用了~
P1531 |         f.fuShow();                   // 父类的fuShow方法被调用了~
P1533 |         // ③ 子类特有方法：编译期直接报错
P1534 |         // f.ziShow();                // ❌ 找不到符号
P1536 |         // ④ 解决：向下转型
P1537 |         if (f instanceof Zi) {
P1538 |             Zi z = (Zi) f;
P1539 |             z.ziShow();               // ✅ 子类的ziShow方法被调用了~
P1540 |         }
P1542 |         // ⑤ 转型铁律演示
P1543 |         Fu f2 = new Fu();
P1544 |         // Zi bad = (Zi) f2;          // ⚠️ 编译过，运行抛 ClassCastException
P1545 |     }
P1546 | }
P1547 | 输出：
P1548 | Fu
P1549 | 子类重写的show方法被调用了~
P1550 | 父类的fuShow方法被调用了~
P1551 | 子类的ziShow方法被调用了~
P1552 | 把最后那行注释放开，会看到：
P1553 | Exception in thread "main" java.lang.ClassCastException:
P1554 | class com.itheima.test2.Fu cannot be cast to class com.itheima.test2.Zi
P1556 | // 在进行强制类型转换的时候，只能转到爸爸类型，不能转成儿子类型
P1557 | Ye y = new Fu();          // 爷爷类型引用 ← 爸爸对象（向上转型）
P1559 | // 判断一下，y 是不是父类类型
P1560 | if (y instanceof Fu) {
P1561 |     Fu ff = (Fu) y;       // ✅ 确认无误，安全向下转型
P1562 |     ff.fuShow();          // 父类的 fuShow
P1563 |     ff.show();            // ⚠️ 关键题眼，见下文
P1564 | } else {
P1565 |     System.out.println("请确定好类型，再进行转换");
P1566 | }
P1569 | E:\java-mes-study\week-02\com\itheima\test2
```
