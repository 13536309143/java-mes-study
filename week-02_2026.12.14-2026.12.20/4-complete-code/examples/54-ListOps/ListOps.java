import java.util.*;

public class ListOps {
    public static void main(String[] args) {
        var xs = new ArrayList<>(List.of(1, 2, 1));
        System.out.println(xs.remove(1));
        System.out.println(xs.remove(Integer.valueOf(1)));
        System.out.println(xs);
        xs.add(3);
        xs.add(1, 2);
        System.out.println(xs.set(0, 9));
        System.out.println(xs.get(0) + " " + xs.size());
        xs.subList(1, 3).clear();
        System.out.println(xs);
    }
}
