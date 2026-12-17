import java.util.*;

public class TextTools {
    public static void main(String[] args) {
        String s = "　A-007　";
        String clean = s.strip().replace("-", "");
        System.out.println(clean.substring(1));
        System.out.println(clean.indexOf("A"));
        System.out.println(clean.matches("A[0-9]{3}"));
        System.out.println(clean.startsWith("A") && clean.endsWith("07"));
        System.out.println(clean.contains("00"));
        System.out.println(clean.toLowerCase(Locale.ROOT));
        System.out.println(clean.replaceAll("[0-9]", "*"));
    }
}
