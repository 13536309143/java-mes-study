package test4;

public class test {
    public static void main(String[] args) {
        Student s = new Student("小诗诗", 19, "黑马程序员");

        s.eat();      // 继承自父类 ✅
        s.sleep();    // 继承自父类 ✅
        s.study();    // 自己的 ✅

        System.out.println(s.getName() + ", " + s.getAge() + ", " + s.getSchool());
    }
}
