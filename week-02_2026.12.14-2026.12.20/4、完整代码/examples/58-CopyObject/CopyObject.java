public class CopyObject {
    public static void main(String[] args) {
        long start = System.nanoTime();
        StringBuilder[] a = {new StringBuilder("A")};
        StringBuilder[] b = new StringBuilder[1];
        System.arraycopy(a, 0, b, 0, 1);
        b[0].append("B");
        b[0] = new StringBuilder("C");
        System.out.println(a[0]);
        Item x = new Item(7), y = new Item(7);
        System.out.println(x);
        System.out.println(x == y);
        System.out.println(x.equals(y) && x.hashCode() == y.hashCode());
        System.out.println(System.nanoTime() - start >= 0);
    }

    static final class Item {
        final int id;
        Item(int id) { this.id = id; }
        @Override public String toString() { return "编号 " + id; }
        @Override public boolean equals(Object o) {
            return o instanceof Item that && id == that.id;
        }
        @Override public int hashCode() { return Integer.hashCode(id); }
    }
}
