package com.itheima.test1;

import java.util.ArrayList;

public class StudentManager {
    // 一个集合可以同时保存学生、老师和管理员。
    private final ArrayList<Person> users = new ArrayList<>();

    public void register(Person person) {
        if (person == null) {
            System.out.println("注册失败，用户信息为空。");
            return;
        }

        users.add(person);
        System.out.println(person.getName() + "注册成功，账号为 " + person.getUsername());

        // 在下一行打断点，三次进入时分别观察 person 的实际类型。
        person.work();
    }

    public void showAllUsers() {
        System.out.println("\n已注册 " + users.size() + " 人");
        for (Person person : users) {
            System.out.print("【" + person.getName() + "】");
            person.work();
        }
    }
}
