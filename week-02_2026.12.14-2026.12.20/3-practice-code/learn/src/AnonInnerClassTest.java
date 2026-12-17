import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

/**
 * 匿名内部类 完整测试代码（单文件，直接编译运行）
 * 编译：javac AnonInnerClassTest.java
 * 运行：java AnonInnerClassTest
 *
 * 覆盖考点：
 *  1. 继承抽象类
 *  2. 实现接口
 *  3. 继承普通类 + 传构造参数
 *  4. 没有构造方法 → 用构造代码块代替
 *  5. 新增的方法调不到（编译看左边）
 *  6. this / Outer.this 的指向
 *  7. 局部变量捕获（实际上最终）
 *  8. 多抽象方法接口 → Lambda 用不了
 *  9. 作为方法参数（排序 / 线程 / 回调）
 * 10. 编译产物 Outer$1.class 编号规则
 */
public class AnonInnerClassTest {

    private String name = "外部类的name";  // 外部类实例字段
    private static int staticField = 100;  // 外部类静态字段

    public static void main(String[] args) {
        AnonInnerClassTest outer = new AnonInnerClassTest();
        outer.runAll();
    }

    public void runAll() {
        test1_抽象类的匿名子类();
        test2_接口的匿名实现类();
        test3_继承普通类并传参();
        test4_构造代码块代替构造();
        test5_新增方法调不到();
        test6_this指向();
        test7_局部变量捕获();
        test8_多方法接口Lambda出局();
        test9_作为方法参数();
        test10_编译产物编号();
        test11_与Lambda对照();
    }

    // ========== 1. 继承抽象类 ==========
    static abstract class Animal {
        private String type = "Animal";

        abstract void eat();

        void drink() {
            System.out.println("  [父类普通方法] 喝水");
        }

        String getType() {
            return type;
        }
    }

    private void test1_抽象类的匿名子类() {
        line("1. 继承抽象类");

        Animal cat = new Animal() {  // new 的不是 Animal，是它的匿名子类
            @Override
            void eat() {
                System.out.println("  [重写] 猫吃鱼");
            }
        };

        cat.eat();
        cat.drink();  // 没重写 → 走父类
        System.out.println("  [继承字段] type = " + cat.getType());
    }

    // ========== 2. 实现接口 ==========
    interface Fly {
        void fly();
    }

    private void test2_接口的匿名实现类() {
        line("2. 实现接口");

        Fly bird = new Fly() {
            @Override
            public void fly() {
                System.out.println("  [实现] 鸟在飞");
            }
        };

        bird.fly();
    }

    // ========== 3. 继承普通类 + 传构造参数 ==========
    static class Person {
        String name;

        Person(String name) {
            this.name = name;
            System.out.println("  [父类构造] Person(" + name + ")");
        }

        void say() {
            System.out.println("  [父类] " + name + " 在说话");
        }
    }

    private void test3_继承普通类并传参() {
        line("3. 继承普通类并传构造参数");

        Person stu = new Person("张三") {  // "张三" 传给父类构造
            @Override
            void say() {
                System.out.println("  [重写] " + name + " 说 Hello World");
            }
        };

        stu.say();
    }

    // ========== 4. 构造代码块代替构造方法 ==========
    private void test4_构造代码块代替构造() {
        line("4. 构造代码块代替构造方法");

        Animal dog = new Animal() {
            {  // 实例初始化块 = 匿名类的"构造"
                System.out.println("  [构造代码块] 匿名类初始化完成");
            }

            @Override
            void eat() {
                System.out.println("  [重写] 狗吃骨头");
            }
        };

        dog.eat();
    }

    // ========== 5. 新增的方法调不到 ==========
    private void test5_新增方法调不到() {
        line("5. 新增的方法调不到（编译看左边）");

        Animal rabbit = new Animal() {
            @Override
            void eat() {
                System.out.println("  [重写] 兔子吃胡萝卜");
            }

            void jump() {
                System.out.println("  [新增] 兔子蹦蹦跳");
            }
        };

        rabbit.eat();

        // rabbit.jump();     // ❌ 取消注释会编译报错：找不到符号
        System.out.println("  rabbit.jump() 已注释 —— 编译期按 Animal 查方法，Animal 里没有 jump()");

        // 唯一能调到的写法：定义完立刻调（没人这么写，仅作演示）
        new Animal() {
            @Override
            void eat() {}

            void jump() {
                System.out.println("  [新增方法] 立刻调用成功，但对象已无法复用");
            }
        }.jump();
    }

    // ========== 6. this 指向 ==========
    private void test6_this指向() {
        line("6. this 指向谁");

        Animal a = new Animal() {
            private String name = "匿名类自己的name";

            @Override
            void eat() {
                System.out.println("  name          -> " + name);
                System.out.println("  this.name     -> " + this.name + "     (this = 匿名类自己)");
                System.out.println(
                    "  Outer.this.name -> " + AnonInnerClassTest.this.name
                        + "   (加前缀才摸到外部类)");
                System.out.println("  外部类静态字段 -> " + staticField);
            }
        };

        a.eat();
    }

    // ========== 7. 局部变量捕获 ==========
    private void test7_局部变量捕获() {
        line("7. 局部变量捕获（必须实际上最终）");

        final String explicitFinal = "显式 final 的变量";  // 显式 final
        String effectiveFinal = "实际最终变量";  // 没写 final，但没改过
        String[] arr = {"数组元素可改"};

        // effectiveFinal = "改一下";   // ❌ 一旦赋值修改，下面匿名类里就用不了了

        Animal a = new Animal() {
            @Override
            void eat() {
                System.out.println("  外部类字段(可读写) : " + name);
                System.out.println("  静态字段  : " + staticField);
                System.out.println("  显式final : " + explicitFinal);
                System.out.println("  实际最终  : " + effectiveFinal);
                System.out.println("  数组内容  : " + arr[0]);
            }
        };

        a.eat();

        arr[0] = "引用没变，元素随便改";
        System.out.println("  改数组后 -> " + arr[0]);
    }

    // ========== 8. 多抽象方法接口 → Lambda 出局 ==========
    interface Callback {  // 两个抽象方法 → 不是函数式接口
        void onSuccess(String msg);

        void onFail(Exception e);
    }

    private void test8_多方法接口Lambda出局() {
        line("8. 多抽象方法接口：Lambda 用不了，只能匿名内部类");

        doCallback(new Callback() {
            @Override
            public void onSuccess(String msg) {
                System.out.println("  [成功] " + msg);
            }

            @Override
            public void onFail(Exception e) {
                System.out.println("  [失败] " + e.getMessage());
            }
        });

        // Callback c = (msg) -> {};   // ❌ 编译报错：不是函数式接口
        System.out.println("  Callback c = msg -> {}  —— 编译报错，接口有 2 个抽象方法");
    }

    private void doCallback(Callback cb) {
        cb.onSuccess("数据加载完成");
        cb.onFail(new Exception("模拟一次失败"));
    }

    // ========== 9. 作为方法参数 ==========
    private void test9_作为方法参数() {
        line("9. 作为方法参数（最真实的用法）");

        // 9.1 排序
        List<String> list = new ArrayList<>(Arrays.asList("apple", "pear", "banana", "kiwi"));
        list.sort(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.length() - o2.length();  // 按长度升序
            }
        });

        System.out.println("  按长度排序 : " + list);

        // 9.2 线程
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("  [子线程] 跑起来了");
            }
        });

        t.start();

        try {
            t.join();
        } catch (InterruptedException e) {
        }

        // 9.3 Consumer
        Consumer<String> printer = new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println("  [Consumer] " + s.toUpperCase());
            }
        };

        printer.accept("hello anonymous class");
    }

    // ========== 10. 编译产物编号 ==========
    private void test10_编译产物编号() {
        line("10. 编译产物编号（按出现顺序，与类型无关）");

        Runnable r1 = new Runnable() {
            public void run() {}
        };  // → AnonInnerClassTest$1.class

        Runnable r2 = new Runnable() {
            public void run() {}
        };  // → AnonInnerClassTest$2.class

        Fly f1 = new Fly() {
            public void fly() {}
        };  // → AnonInnerClassTest$3.class

        r1.run();
        r2.run();
        f1.fly();

        System.out.println("  本类里共 3 个匿名类，编译后生成：");
        System.out.println("    AnonInnerClassTest$1.class  (Runnable)");
        System.out.println("    AnonInnerClassTest$2.class  (Runnable)");
        System.out.println("    AnonInnerClassTest$3.class  (Fly)");
        System.out.println("  验证命令：javap -p 'AnonInnerClassTest$1'  → 能看到编译器合成的 this$0 字段");
    }

    // ========== 11. 与 Lambda 对照 ==========
    private void test11_与Lambda对照() {
        line("11. 匿名内部类 vs Lambda（同一件事三种写法）");

        List<String> list = new ArrayList<>(Arrays.asList("apple", "pear", "banana", "kiwi"));

        List<String> l1 = new ArrayList<>(list);
        l1.sort(new Comparator<String>() {  // ① 匿名内部类：啰嗦
            @Override
            public int compare(String a, String b) {
                return a.length() - b.length();
            }
        });

        List<String> l2 = new ArrayList<>(list);
        l2.sort((a, b) -> a.length() - b.length());  // ② Lambda：一行

        List<String> l3 = new ArrayList<>(list);
        l3.sort(String.CASE_INSENSITIVE_ORDER);  // ③ 方法引用：更短

        System.out.println("  匿名内部类 : " + l1);
        System.out.println("  Lambda     : " + l2);
        System.out.println("  方法引用   : " + l3);

        // this 的差异
        new Runnable() {
            @Override
            public void run() {
                System.out.println("  匿名内部类 this -> " + this.getClass().getName());
            }
        }.run();

        Runnable lr = () -> System.out.println(
            "  Lambda     this -> " + this.getClass().getName()
                + "   ← 是外部类，Lambda 不是类");
        lr.run();
    }

    private static void line(String title) {
        System.out.println();
        System.out.println("======== " + title + " ========");
    }
}
