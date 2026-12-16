package com.b;

import com.a.Animal;
import com.a.SamePackageTest;

public class AccessDemo {
    // 在 IDEA 中运行这个 main 方法。想看编译错误时，试着取消一行打印语句的注释。
    public static void main(String[] args) {
        System.out.println("Animal 的字段权限 | a 私有 | b 默认 | c 受保护 | d 公开");
        Animal animal = new Animal();
        animal.showInAnimal();
        SamePackageTest.show();

        // 两个包各有一个 Dog，用完整类名区分，方便对照。
        com.a.Dog samePackageDog = new com.a.Dog();
        samePackageDog.show();
        com.b.Dog otherPackageDog = new com.b.Dog();
        otherPackageDog.show();

        System.out.println("\n5. 跨包普通类 AccessDemo");
        // System.out.println("a = " + animal.a); // private 不可访问
        // System.out.println("b = " + animal.b); // 不在同一个包
        // System.out.println("c = " + animal.c); // 不同包，AccessDemo 也不是 Animal 的子类
        System.out.println("d = " + animal.d);

        otherPackageDog.compareReferences();
    }
}
