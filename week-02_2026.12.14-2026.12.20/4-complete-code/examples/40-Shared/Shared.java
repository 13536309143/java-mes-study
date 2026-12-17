public class Shared {
    public static void main(String[] args) {
        Student a = new Student("小林");
        Student b = new Student("小明");
        Student.teacher = "王老师";
        a.show();
        b.show();
        System.out.println(max(new int[]{-5, -3}));
    }

    static class Student {
        static String teacher;
        String name;
        Student(String name) { this.name = name; }
        void show() { System.out.println(name + " " + teacher); }
    }
    static int max(int[] a) {
        if (a == null || a.length == 0) throw new IllegalArgumentException();
        int best = a[0];
        for (int n : a) best = Math.max(best, n);
        return best;
    }
}
