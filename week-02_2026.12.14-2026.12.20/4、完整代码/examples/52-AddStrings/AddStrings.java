public class AddStrings {
    public static void main(String[] args) {
        System.out.println(add("999", "1"));
        System.out.println(add("99999999999999999999", "25"));
    }

    static String add(String a, String b) {
        if (!a.matches("0|[1-9][0-9]*") || !b.matches("0|[1-9][0-9]*")) {
            throw new IllegalArgumentException("只接受规范十进制文本");
        }
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        StringBuilder digits = new StringBuilder();
        while (i >= 0 || j >= 0 || carry != 0) {
            int total = carry;
            if (i >= 0) total += a.charAt(i--) - '0';
            if (j >= 0) total += b.charAt(j--) - '0';
            digits.append(total % 10);
            carry = total / 10;
        }
        return digits.reverse().toString();
    }
}
