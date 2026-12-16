public class Parents {
    public static void main(String[] args) {
        Student s = new Student("小林");
        System.out.println(s.label());
    }

    static class Person {
        private final String name;
        Person(String n) {
            name = n;
            System.out.println("父类初始化");
        }
        String getName() { return name; }
        String label() { return getName(); }
    }
    static class Student extends Person {
        Student(String n) {
            super(n);
            System.out.println("子类初始化");
        }
        @Override String label() { return super.label() + "同学"; }
    }
}
