package study.week01;

// AI 补充：基本值、共享数组、重新赋值形参、返回值与方法重载。
public class ReferenceAndMethodDemo {
    public static void main(String[] args) {
        int number = 10;
        changeNumber(number);
        System.out.println("number = " + number);
        int[] values = {1, 2, 3};
        changeElement(values);
        printArr(values);
        rebind(values);
        printArr(values);
        printArr(values, 2);
        printArr(values, 20);
        printArr(values, 0);
        System.out.println("sum = " + sum(10, 20));
    }

    private static void changeNumber(int value) {
        value = 99;
    }

    private static void changeElement(int[] array) {
        array[0] = 99;
    }

    private static void rebind(int[] array) {
        array = new int[]{7, 8};
    }

    public static int sum(int a, int b) {
        return a + b;
    }

    public static void printArr(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("数组不能为 null");
        }
        printArr(array, array.length);
    }

    public static void printArr(int[] array, int n) {
        if (array == null || n < 0) {
            throw new IllegalArgumentException("数组不能为 null，n 不能为负数");
        }
        int limit = Math.min(n, array.length);
        System.out.print("[");
        for (int i = 0; i < limit; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(array[i]);
        }
        System.out.println("]");
    }
}
