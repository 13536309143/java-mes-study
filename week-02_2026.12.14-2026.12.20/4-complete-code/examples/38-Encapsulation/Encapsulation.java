public class Encapsulation {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.setAge(2);
        System.out.println(dog.setAge(-200));
        System.out.println(dog.getAge());
    }

    static class Dog {
        private int age;
        int getAge() { return age; }
        boolean setAge(int n) {
            if (n < 0 || n > 30) return false;
            age = n;
            return true;
        }
    }
}
