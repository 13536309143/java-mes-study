package com.itheima.test1;

public class Test {
    public static void main(String[] args) {
        // 1. 向上转型。左边是父类引用，右边创建的是不同的子类对象。
        Person student = new Student("张三", "zhangsan", "demo1");
        Person teacher = new Teacher("李四", "lisi", "demo2");
        Person admin = new Admin("王五", "wangwu", "demo3");

        // 2. 先猜一猜，同一个 register 方法里的 person.work() 会输出什么？
        StudentManager manager = new StudentManager();
        manager.register(student);
        manager.register(teacher);
        manager.register(admin);

        // 3. 从集合中逐个取出 Person，再调用一次各自的 work()。
        manager.showAllUsers();

        // 4. 进阶练习。把下面的 student 换成 teacher，观察输出的变化。
        System.out.println("\n向下转型练习");
        Person person = student;
        // person.submitHomework(); // 编译报错，Person 没有声明这个方法
        if (person instanceof Student) {
            Student s = (Student) person;
            s.submitHomework();
        } else {
            System.out.println(person.getName() + "不是学生，无需提交作业。");
        }
    }
}
