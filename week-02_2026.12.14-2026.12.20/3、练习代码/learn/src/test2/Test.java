package test2;

public class Test {
    public static void main(String[] args) {
        // 1. 空参构造 + set 赋值
        Student s1 = new Student();
        s1.setName("张三");
        s1.setAge(18);
        s1.setGender("男");
        s1.setHeight(183);
        System.out.println(s1.getName() + ", " + s1.getAge() + ", "
            + s1.getGender() + ", " + s1.getHeight());

        // 2. 全参构造：创建即带数据
        Student s2 = new Student("李四", 19, "女", 168);
        System.out.println(s2.getName() + ", " + s2.getAge() + ", "
            + s2.getGender() + ", " + s2.getHeight());
    }
}
