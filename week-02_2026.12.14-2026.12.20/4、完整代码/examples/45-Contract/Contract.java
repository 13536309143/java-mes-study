public class Contract {
    public static void main(String[] args) {
        Frog frog = new Frog();
        Animal animal = frog;
        animal.eat();
        Swim s = frog;
        s.start();
        Swim.rule();
    }

    static abstract class Animal {
        abstract void eat();
    }
    interface Swim {
        void swim();
        default void start() { prepare(); swim(); }
        private void prepare() { System.out.println("准备"); }
        static void rule() { System.out.println("遵守规则"); }
    }
    static class Frog extends Animal implements Swim {
        @Override void eat() { System.out.println("吃虫"); }
        @Override public void swim() { System.out.println("蛙泳"); }
    }
}
