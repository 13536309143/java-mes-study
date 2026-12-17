import java.util.*;

public class Boxing {
    public static void main(String[] args) {
        Integer a = 128, b = 128;
        System.out.println(Objects.equals(a, b));
        System.out.println(Integer.parseInt("123") + 1);
        List<Integer> list = new ArrayList<>();
        list.add(20);
        int n = list.get(0);
        System.out.println(n);
        try {
            System.out.println(Integer.parseInt("2147483648"));
        } catch (NumberFormatException ex) {
            System.out.println("超出 int 范围");
        }
    }
}
