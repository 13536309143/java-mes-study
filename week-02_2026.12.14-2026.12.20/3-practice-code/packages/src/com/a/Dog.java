package com.a;

public class Dog extends Animal {
    public void show() {
        System.out.println("\n3. 同包子类 com.a.Dog");

        // System.out.println("a = " + a); // 子类也不能直接访问父类的 private 字段
        System.out.println("b = " + b);    // 和 Animal 在同一个包，可以访问 b
        System.out.println("c = " + c);
        System.out.println("d = " + d);
    }
}
