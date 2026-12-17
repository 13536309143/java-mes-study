package test1;

public class Student {
    // 在校学生有属性：姓名、年龄、身高、体重
    private String name;
    private int age;
    private int height;   // 单位 cm
    private int weight;   // 单位 kg

    // 无参构造（JavaBean 规范，框架反射会用到）
    public Student() {
    }

    // 全参构造（可选，方便一次性创建）
    public Student(String name, int age, int height, int weight) {
        this.name = name;
        this.age = age;
        this.height = height;
        this.weight = weight;
    }

    // 行为：学习
    public void study() {
        System.out.println(name + "正在努力学习...");
    }

    // get/set
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }

    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }
}
