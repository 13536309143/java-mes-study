import java.util.*;

public class Share {
    public static void main(String[] args) {
        int left = 10, people = 4;
        if (people < 1 || left < people) return;
        Random r = new Random(7);
        int[] result = new int[people];
        for (int i = 0; i < people - 1; i++) {
            int max = left - (people - i - 1);
            result[i] = 1 + r.nextInt(max);
            left -= result[i];
        }
        result[people - 1] = left;
        System.out.println(Arrays.toString(result));
        System.out.println(Arrays.stream(result).sum());
    }
}
