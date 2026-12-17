public class Access {
    public static void main(String[] args) {
        Child x = new Child();
        System.out.println(x.value());
        System.out.println(Child.shared());
        System.out.println(x.read());
    }

    static class Parent {
        private int value = 7;
        protected int count = 3;
        public final int value() { return value; }
        public static int shared() { return 9; }
    }
    static class Child extends Parent {
        int read() { return count; }
    }
}
