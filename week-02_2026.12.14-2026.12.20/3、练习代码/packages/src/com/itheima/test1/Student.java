package com.itheima.test1;

public class Student extends Person {
    public Student() {
    }

    public Student(String name, String username, String password) {
        // 调用父类构造方法，给父类中的三个私有属性赋值。
        super(name, username, password);
    }

    @Override
    public void work() {
        System.out.println("学生的工作是学习。");
    }

    // 只有 Student 声明了这个方法，用它练习向下转型。
    public void submitHomework() {
        System.out.println(getName() + "提交了作业。");
    }
}
