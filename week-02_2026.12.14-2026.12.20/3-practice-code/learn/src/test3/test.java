package test3;

public class test {
    public static void main(String[] args) {
        Season s = Season.SPRING;
        System.out.println(s.getName());   // 春天
        s.show();                          // 春天：春暖花开

        // 遍历所有枚举项（每个枚举都有自带的 values() 方法）
        for (Season season : Season.values()) {
            System.out.println(season + " -> " + season.getDesc());
        }
    }
}
