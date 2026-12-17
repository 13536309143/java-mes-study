public class Dispatch {
    public static void main(String[] args) {
        Animal a = new Dog();
        System.out.println(a.name);
        a.eat();
        if (a instanceof Dog d) {
            System.out.println(d.name);
            d.bark();
        }
    }

    static class Animal {
        String name = "动物";
        void eat() { System.out.println("进食"); }
    }
    static class Dog extends Animal {
        String name = "小黑";
        @Override void eat() { System.out.println("小狗在吃狗粮"); }
        void bark() { System.out.println("汪汪"); }
    }
}
