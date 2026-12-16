package test1;

public class Test {
    public static void main(String[] args) {
        // 1. 创建学生对象
        Student s = new Student();

        // 2. 赋值
        s.setName("张三");
        s.setAge(18);
        s.setHeight(183);
        s.setWeight(60);

        // 要求1：大一新生，张三，18岁，183cm，60kg，南开大学努力学习
        s.study();
        System.out.println(s.getName() + ", " + s.getAge() + ", "
            + s.getHeight() + "cm, " + s.getWeight() + "kg");

        // 要求2：大二期间张三体重增加了10kg
        s.setAge(s.getAge() + 1);
        int newWeight = s.getWeight() + 10;
        s.setWeight(newWeight);
        System.out.println(s.getName() + ", " + s.getAge() + ", "
            + s.getHeight() + "cm, " + s.getWeight() + "kg");

        // 要求3：大三期间张三减肥成功，身高增加2cm，体重减少3kg
        s.setAge(s.getAge() + 1);
        int newHeight2 = s.getHeight() + 2;
        s.setHeight(newHeight2);
        int newWeight2 = s.getWeight() - 3;
        s.setWeight(newWeight2);
        System.out.println(s.getName() + ", " + s.getAge() + ", "
            + s.getHeight() + "cm, " + s.getWeight() + "kg");

        // 要求4：打印大学毕业之后，张三的所有信息
        s.setAge(s.getAge() + 1);
        System.out.println(s.getName() + ", " + s.getAge() + ", "
            + s.getHeight() + "cm, " + s.getWeight() + "kg");
    }
}
