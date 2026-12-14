package study.week01;

// AI 补充：用一个普通实体类演示封装、构造方法、属性访问与实例行为。
public class TeacherBeanDemo {
    public static void main(String[] args) {
        Teacher teacher = new Teacher();
        teacher.setName("示例老师");
        teacher.setAge(18);
        System.out.println(teacher.getName() + ": " + teacher.getAge());
        teacher.teach();
    }
}

// 本例将非 public 的辅助类放在同一文件；正式练习可拆成 Teacher.java。
class Teacher {
    private String name;
    private int age;

    public Teacher() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("姓名不能为空");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("年龄不能为负数");
        }
        this.age = age;
    }

    public void teach() {
        System.out.println(name + "在授课");
    }
}
