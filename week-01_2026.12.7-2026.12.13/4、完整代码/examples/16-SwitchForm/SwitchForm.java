public class SwitchForm {
    public static void main(String[] args) {
        int day = 6;
        switch (day) {
            case 6: case 7: System.out.println("周末"); break;
            default: System.out.println("其他");
        }
        String op = "+";
        int value = switch (op) {
            case null -> 0;
            case "+" -> 2 + 3;
            case "/" -> {
                int divisor = 3;
                yield 6 / divisor;
            }
            default -> -1;
        };
        System.out.println(value);
    }
}
