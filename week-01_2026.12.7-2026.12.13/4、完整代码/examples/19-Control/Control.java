public class Control {
    public static void main(String[] args) {
        int visits = 0;
        do {
            visits++;
        } while (visits < 0);
        System.out.println(visits);
        int i = 0;
        while (true) {
            i++;
            if (i == 3) continue;
            if (i == 5) break;
            System.out.println(i);
        }
    }
}
