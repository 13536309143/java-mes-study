package wjj.test;

public class Demo6 {
    public static void main(String[] args) {

        // BMI = 体重 / 身高的平方

        // 1. 定义变量记录我的体重 68.9KG
        double weight = 88.9;

        // 2. 定义变量记录我的身高
        double height = 1.78;

        // 3. 计算BMI
        double bmi = weight / (height * height);
        System.out.println(bmi);
    }
}
