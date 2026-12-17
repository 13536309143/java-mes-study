public class Constructor {
    public static void main(String[] args) {
        Student s = new Student(18);
        Student.change(s);
        System.out.println(s.age);
        System.out.println(new Student().age);
    }

    static class Student {
        private int age;
        Student() { this(0); }
        Student(int age) { this.age = age; }
        void birthday() { age++; }
        static void change(Student s) {
            s.birthday();
            s = new Student(99);
        }
    }
}
