---
id: W02-C07-RAW
title: "this、构造方法与对象引用"
status: 已有记录
---

# this、构造方法与对象引用 · 原文

[12.14.docx](../12.14.docx)　P0144～P0314 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch02)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P0144 | 关键字——this
P0146 | 不加 this 会怎样
P0147 | 图中 setAge(int age) 的形参名和成员变量同名了，这正是关键场景：
P0148 | public void setAge(int age) {
P0149 |     age = age;   // ✘ 错误写法：两个 age 都是形参自己
P0150 | }
P0151 | 由于就近原则，Java 在方法体内找 age 时，先在最近的作用域（即方法形参）里找到了，于是不再往外找成员变量。结果是：形参给自己赋值，成员变量 this.age 始终是默认值 0，赋值完全失效，而且编译器不报错——这类 bug 最难排查。
P0152 | 二、this 的本质
P0153 | this 代表当前调用该方法的对象的地址引用。谁调用，this 就指向谁：
P0154 | Student s1 = new Student();  s1.setAge(18);  // 此时 this 就是 s1
P0155 | Student s2 = new Student();  s2.setAge(20);  // 此时 this 就是 s2
P0156 | 所以 this.age 的语义是："当前这个对象的那个成员变量 age"，用它就把"形参 age"和"成员变量 age"明确区分开了。
P0157 | 三、图中的正确写法（补全 getAge）
P0158 | public class Student {
P0159 |     private int age;
P0161 |     // set (赋值)
P0162 |     public void setAge(int age) {
P0163 |         this.age = age;                 // this.age 是成员变量，age 是形参
P0164 |         System.out.println(this.age);   // 验证：打印的是成员变量的值
P0165 |     }
P0167 |     // get (获取)
P0168 |     public int getAge() {
P0169 |         return age;                     // 此处无同名局部变量，可省略 this
P0170 |     }
P0171 | }
P0172 | 两句代码对比记忆：
P0173 | 代码
P0175 | 含义
P0178 | this.age = age;
P0180 | 必须加：形参同名，不加就变成形参自己赋值给自己
P0183 | return age;
P0185 | 可省略：方法内没有同名变量，就近原则找到的正是成员变量，加不加效果相同（加 return this.age; 也对，只是多余）
P0186 | 一句话口诀：有同名冲突，this 不能省；没有冲突，this 可加可不加。
P0187 | 四、this 的三种用法
P0188 | 区分同名变量（本图场景，最高频）：this.name = name;
P0189 | 调用本类其他方法/构造器：this() 或 this(参数)，必须写在构造器的第一行
P0190 | 在方法中返回当前对象，支持链式调用：
P0191 | public Student setAge(int age) {
P0192 |     this.age = age;
P0193 |     return this;              // 可写 s.setName("张三").setAge(18);
P0194 | }
P0195 | 五、什么时候必须写 this
P0196 | 场景
P0198 | 是否必须
P0201 | set 方法中形参与成员变量同名
P0203 | 必须​
P0206 | 构造器中参数与成员变量同名
P0208 | 必须​
P0211 | get 方法、普通方法中无同名变量
P0213 | 可不写（IDEA 自动生成时不写）
P0216 | 静态方法 static 中
P0218 | 根本不能用，静态成员属于类，不存在"当前对象"
P0220 | // Student.java
P0221 | public class Student {
P0222 |     private int age;          // 成员变量，未赋值 → 默认值 0
P0224 |     public void setAge() {
P0225 |         int age = 10;                   // 局部变量，与成员变量同名
P0226 |         System.out.println(age);        // 10  —— 就近原则
P0227 |         System.out.println(this.age);   // 0   —— 强制访问成员变量
P0228 |     }
P0229 | }
P0230 | // Test.java
P0231 | public class Test {
P0232 |     public static void main(String[] args) {
P0233 |         Student s = new Student();
P0234 |         s.setAge();
P0235 |     }
P0236 | }
P0237 | 控制台结果：
P0238 | 10
P0239 | 0
P0240 | 二、为什么是 10 和 0
P0241 | 输出语句
P0242 | 访问的是谁
P0243 | 结果
P0244 | 原因
P0245 | System.out.println(age);
P0246 | 方法内的局部变量​ int age = 10
P0247 | 10​
P0248 | 就近原则：先在最近的作用域（方法体）找到 age，就不再往外找成员变量
P0249 | System.out.println(this.age);
P0250 | 成员变量​ private int age
P0251 | 0​
P0252 | this. 前缀明确指向当前对象的成员变量，它从未被赋值，取 int 的默认值 0
P0253 | 关键认知：变量遮蔽（shadowing）不是报错，而是 Java 的合法规则。编译器不会提醒你"你本来想改的是成员变量吗"，所以这类赋值失效的 bug 只能靠理解 this 来预先规避。
P0254 | 构造方法（Constructor）
P0255 | 修饰符  类名(参数) {
P0256 |     方法体;
P0257 | }
P0260 | public Student() { } —— 空参构造方法
P0261 | public Student(String name, int age) { } —— 带参构造方法
P0262 | 构造方法唯一的职责：在 new 对象的那一刻，完成成员变量的初始化。
P0263 | Student s = new Student("张三", 18);
P0265 | public class Student {
P0266 |     private String name;
P0267 |     private int age;
P0269 |     // 空参构造方法
P0270 |     public Student() {
P0271 |         System.out.println("空参构造被调用了");
P0272 |     }
P0274 |     // 带参构造方法
P0275 |     public Student(String name, int age) {
P0276 |         this.name = name;   // 形参同名，this 不能省（上一张图的知识点在此复用）
P0277 |         this.age = age;
P0278 |     }
P0280 |     // get/set
P0281 |     public String getName() { return name; }
P0282 |     public void setName(String name) { this.name = name; }
P0283 |     public int getAge() { return age; }
P0284 |     public void setAge(int age) { this.age = age; }
P0285 | }
P0288 | public class Test {
P0289 |     public static void main(String[] args) {
P0290 |         Student s1 = new Student();                  // 走空参构造
P0291 |         Student s2 = new Student("张三", 18);        // 走带参构造
P0292 |         System.out.println(s2.getName() + ", " + s2.getAge());  // 张三, 18
P0293 |     }
P0294 | }
P0296 | 特点:
P0297 | 1.方法名与类名相同，大小写也要一致2.没有返回值类型，连void都没有3.没有具体的返回值(不能由retrun带回结果数据)
P0298 | 执行时机:
P0299 | 1.创建对象的时候由虚拟机调用，不能手动调用构造方法2.每创建一次对象，就会调用一次构造方法
P0301 | 构造方法 vs set 方法
P0302 | 对比项构造方法set 方法
P0303 | 调用时机new 对象时，仅一次对象创建后，可反复调用
P0304 | 用途初始化（创建对象时就必须有值）修改（运行期改变属性）
P0305 | 写法无返回值类型，名字同类名有 void，名字为 setXxx
P0306 | 校验内部同样应加合法性判断内部应加合法性判断
P0309 | 空参构造和完整构造
P0310 | E:\java-mes-study\week-02\learn\src\test2\Student.java
P0311 | E:\java-mes-study\week-02\learn\src\test2\Test.java
P0313 | 无论是否使用，都手动书写无参数构造方法，和带全部参数的构造方法
```
