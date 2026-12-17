public class Bounds {
    public static void main(String[] args) {
        int hp = 5;
        hp = Math.max(1, hp - 12);
        hp = Math.min(200, hp + 10);
        System.out.println(hp);
        int price = 10000;
        int a = price >= 10000 ? price - 1000 : price;
        int b = price * 9 / 10;
        if (a == b) System.out.println("同价");
        else System.out.println(a < b ? "满减" : "九折");
    }
}
