package com.b;

import com.a.Animal;

public class Dog extends Animal {
    public void show() {
        System.out.println("\n4. 跨包子类 com.b.Dog");

        // System.out.println("a = " + a); // private 不可访问
        // System.out.println("b = " + b); // 离开 com.a 后，默认权限失效
        System.out.println("c = " + c);    // 子类可以访问继承来的 protected 字段
        System.out.println("d = " + d);
    }

    public void compareReferences() {
        System.out.println("\n6. 跨包访问 protected 时，看看引用的声明类型");
        Dog dog = new Dog();
        Animal animal = dog; // 两个引用指向同一个对象

        System.out.println("dog.c = " + dog.c);
        // System.out.println("animal.c = " + animal.c); // 声明类型是 Animal，编译不通过
        System.out.println("animal.d = " + animal.d);    // public 不受这个限制
    }
}
