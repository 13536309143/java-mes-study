import java.util.*;

public class StudentList {
    public static void main(String[] args) {
        List<Student> group = new ArrayList<>();
        group.add(new Student("A01", 0));
        group.add(new Student("A02", 0));
        group.add(new Student("A03", 80));
        Student found = find(group, "A02");
        if (found != null) System.out.println(found.id);
        group.removeIf(s -> s.score == 0);
        System.out.println(group.size() + " " + group.get(0).id);
    }

    static class Student {
        String id;
        int score;
        Student(String id, int score) { this.id = id; this.score = score; }
    }
    static Student find(List<Student> group, String id) {
        for (Student s : group) if (s.id.equals(id)) return s;
        return null;
    }
}
