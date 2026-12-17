package test4;

public class Student extends Person {

    private String school;   // 子类特有的属性

    public Student() {
    }

    public Student(String name, int age, String school) {
        // 调用父类构造方法，给 name、age 赋值
        super(name, age);
        this.school = school;
    }

    // 子类特有的行为
    public void study() {
        System.out.println(getName() + "在" + school + "学习");
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }
}
