public class TimeParts {
    public static void main(String[] args) {
        int seconds = 3661;
        int h = seconds / 3600;
        int m = seconds % 3600 / 60;
        int s = seconds % 60;
        System.out.println(h + " " + m + " " + s);
        System.out.println(h * 3600 + m * 60 + s);
    }
}
