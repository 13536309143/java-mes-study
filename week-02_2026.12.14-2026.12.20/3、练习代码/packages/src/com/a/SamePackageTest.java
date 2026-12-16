package com.a;

public class SamePackageTest {
    public static void show() {
        System.out.println("\n2. 同包普通类 SamePackageTest");
        Animal animal = new Animal();

        // System.out.println("a = " + animal.a); // private 只能在 Animal 内访问
        System.out.println("b = " + animal.b);
        System.out.println("c = " + animal.c); // 同包时，无需继承也能访问 protected
        System.out.println("d = " + animal.d);
    }
}
