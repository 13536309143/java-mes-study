public class Objects {
    public static void main(String[] args) {
        Dog a = new Dog();
        Dog b = new Dog();
        Dog c = a;
        a.name = "小黑";
        b.name = "小白";
        c.age++;
        a.show();
        b.show();
        System.out.println(c == a);
    }

    static class Dog {
        String name;
        int age;
        void show() { System.out.println(name + " " + age); }
    }
}
