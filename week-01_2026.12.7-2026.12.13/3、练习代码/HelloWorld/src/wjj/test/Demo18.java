package wjj.test;

public class Demo18 {
    public static void main(String[] args) {
        /*
         3. switch新特性：JDK12预览版 JDK14正式版
         一、箭头标签
         二、case后面可以写多个值
         三、switch可以有运行结果
         四、yield关键字
        */

        int number = 3;
        switch (number) {
            case 1 -> System.out.println("一");
            case 2 -> System.out.println("二");
            case 3 -> System.out.println("三");
            default -> System.out.println("没有这个星期");
        }
    }

}
