package com.a;

public class Animal {
    private int a = 10;    // 私有
    int b = 20;            // 默认权限，修饰符留空
    protected int c = 30;  // 受保护
    public int d = 40;     // 公开

    public void showInAnimal() {
        System.out.println("1. 本类 Animal");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("d = " + d);
    }
}
