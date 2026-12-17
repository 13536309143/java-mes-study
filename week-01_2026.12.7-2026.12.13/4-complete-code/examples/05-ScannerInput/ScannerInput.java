import java.util.*;

public class ScannerInput {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        String rest = in.nextLine();
        String name = in.nextLine();
        System.out.println(rest.length());
        System.out.println(name + " " + ((long) a + b));
    }
}
