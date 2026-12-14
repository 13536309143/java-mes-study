package study.week01;

import java.util.Arrays;
import java.util.Random;

// AI 补充：查找、极值、Fisher–Yates 打乱和有序数组原地去重。
public class ArrayAlgorithmsDemo {
    public static void main(String[] args) {
        int[] values = {33, 5, 22, 44, 55, 33};
        int firstIndex = -1;
        int count = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] == 33) {
                if (firstIndex == -1) {
                    firstIndex = i;
                }
                count++;
            }
        }
        System.out.println("first = " + firstIndex + ", count = " + count);
        System.out.println("max = " + max(values));
        System.out.println("negative max = " + max(new int[]{-9, -2, -5}));
        int[] sorted = {1, 1, 2, 2, 2, 3, 3};
        int size = removeSortedDuplicates(sorted);
        System.out.println("unique = " + Arrays.toString(Arrays.copyOf(sorted, size)));
        System.out.println("empty unique size = " + removeSortedDuplicates(new int[0]));
        int[] shuffled = {1, 2, 3, 4, 5};
        shuffle(shuffled, new Random(21));
        System.out.println("shuffled = " + Arrays.toString(shuffled));
    }

    public static int max(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("数组必须非空且至少有一个元素");
        }
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    // 前提：array 非 null，且已按非降序排列；只保证返回长度内的前缀有效。
    public static int removeSortedDuplicates(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("数组不能为 null");
        }
        if (array.length == 0) {
            return 0;
        }
        int slow = 0;
        for (int fast = 1; fast < array.length; fast++) {
            if (array[fast] != array[slow]) {
                slow++;
                array[slow] = array[fast];
            }
        }
        return slow + 1;
    }

    public static void shuffle(int[] array, Random random) {
        if (array == null || random == null) {
            throw new IllegalArgumentException("数组与随机数生成器不能为 null");
        }
        for (int i = array.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temporary = array[i];
            array[i] = array[j];
            array[j] = temporary;
        }
    }
}
