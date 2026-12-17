import java.nio.charset.StandardCharsets;

public class Strings {
    public static void main(String[] args) {
        String a = "abc";
        String b = new String(a);
        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(new String(new char[]{'a','b','c'}));
        byte[] data = {97, 98, 99};
        System.out.println(new String(data, StandardCharsets.UTF_8));
        String face = "😀";
        System.out.println(face.length() + " " + face.codePointCount(0, face.length()));
        int count = 0;
        for (char c : "Java21".toCharArray()) if (Character.isDigit(c)) count++;
        System.out.println(count);
    }
}
