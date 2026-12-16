public class Builder {
    public static void main(String[] args) {
        StringBuilder b = new StringBuilder("abc");
        String old = b.toString();
        System.out.println(b == b.reverse());
        System.out.println(old + " / " + b);
        b.reverse().insert(1, "X").delete(1, 2);
        b.setCharAt(0, 'A');
        System.out.println(b.replace(1, 3, "BC"));
        System.out.println(b.length() <= b.capacity());
        System.out.println(b.append((String) null));
    }
}
