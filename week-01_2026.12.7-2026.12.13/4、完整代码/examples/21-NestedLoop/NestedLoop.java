public class NestedLoop {
    public static void main(String[] args) {
        for (int row = 1; row <= 3; row++) {
            System.out.println(" ".repeat(3 - row) + "*".repeat(row));
        }
        for (int row = 1; row <= 9; row++) {
            for (int col = 1; col <= row; col++) {
                if (col > 1) System.out.print("  ");
                System.out.print(col + "*" + row + "=" + col * row);
            }
            System.out.println();
        }
    }
}
