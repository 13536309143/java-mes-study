import java.util.*;

public class ArraysIntro {
    public static void main(String[] args) {
        int[] known = {4, 6};
        int[] target = new int[5];
        int size = 0;
        for (int n : known) target[size++] = n;
        for (int i = 0; i < size; i++) target[i] *= 2;
        System.out.println(Arrays.toString(target));
        System.out.println(size + " / " + target.length);
        String[] names = new String[1];
        System.out.println(names[0] == null);
    }
}
