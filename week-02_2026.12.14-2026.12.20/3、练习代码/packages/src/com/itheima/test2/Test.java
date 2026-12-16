package com.itheima.test2;

public class Test {
    public static void main(String[] args) {
        // 左边 Animal 是引用的声明类型，右边 new Dog() 创建了一个 Dog 对象。
        Animal a = new Dog();

        // 先猜一猜，下面两行分别会输出什么？
        System.out.println("a.name = " + a.name); // 按 Animal 选字段
        a.eat();                                  // 执行 Dog 重写的 eat()

        // 编译看左边。Animal 没有声明 breed 和 bark()，可以分别取消注释试试。
        // System.out.println(a.breed);
        // a.bark();

        // 上面明确创建的是 Dog，所以这里可以安全转型。a 和 d 指向同一只狗。
        Dog d = (Dog) a;
        System.out.println("d.name = " + d.name); // 按 Dog 选字段
        d.eat();                                  // 仍然执行 Dog 的 eat()

        // 现在编译器知道 d 是 Dog 类型，可以访问子类特有的成员。
        System.out.println("d.breed = " + d.breed);
        d.bark();
    }
}
