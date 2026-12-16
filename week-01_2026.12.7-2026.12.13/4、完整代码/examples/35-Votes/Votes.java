public class Votes {
    public static void main(String[] args) {
        int[] votes = {1, 2, 2, 3, 0, 4};
        int[] counts = new int[4];
        int bad = 0;
        for (int v : votes) {
            if (v >= 1 && v < counts.length) counts[v]++;
            else bad++;
        }
        for (int i = 1; i <= 3; i++) System.out.println(i + "号 " + counts[i]);
        System.out.println("无效 " + bad);
    }
}
