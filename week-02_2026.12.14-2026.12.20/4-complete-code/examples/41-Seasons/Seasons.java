public class Seasons {
    public static void main(String[] args) {
        final int[] points = {1, 2};
        points[0] = 8;
        System.out.println(points[0]);
        Season s = Season.valueOf("SPRING");
        System.out.println(s == Season.SPRING);
        for (Season season : Season.values()) System.out.println(season.label);
    }

    enum Season {
        SPRING("春"), SUMMER("夏"), AUTUMN("秋"), WINTER("冬");
        final String label;
        Season(String label) { this.label = label; }
    }
}
