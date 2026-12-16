package com.itheima.test2;

public class Dog extends Animal {
    // 故意和父类的字段同名，演示字段隐藏。两个 name 都存在。
    String name = "小黑";
    String breed = "拉布拉多";

    @Override
    public void eat() {
        System.out.println("小狗在吃狗粮");
    }

    public void bark() {
        System.out.println("汪汪！");
    }
}
