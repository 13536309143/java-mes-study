public class Branch {
    public static void main(String[] args) {
        int perfect = 0;
        for (int score : new int[]{-1, 59, 60, 90, 100, 101}) {
            if (score == 100) perfect++;
            if (score < 0 || score > 100) System.out.println("无效");
            else if (score >= 90) System.out.println("优秀");
            else if (score >= 60) System.out.println("通过");
            else System.out.println("未通过");
        }
        System.out.println("满分 " + perfect);
    }
}
