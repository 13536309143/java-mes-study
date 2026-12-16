import java.util.Scanner;

// AI 补充 · 第 1 周。每行一条教学记录，不连接 Mini MES。
public class LotSummary {
    static final int LIMIT = 100;

    static class Lot {
        final String id;
        final int quantity;
        final int priority;

        Lot(String id, int quantity, int priority) {
            this.id = id;
            this.quantity = quantity;
            this.priority = priority;
        }
    }

    static Lot parse(String line) {
        String[] parts = line.strip().split("\\s+");
        if (parts.length != 3) return null;
        try {
            int quantity = Integer.parseInt(parts[1]);
            int priority = Integer.parseInt(parts[2]);
            if (quantity <= 0 || priority < 1 || priority > 3) return null;
            return new Lot(parts[0], quantity, priority);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    static void report(Lot[] lots, int size) {
        if (size == 0) {
            System.out.println("批次 0，总片数 0，暂无最大批次");
            return;
        }
        long total = 0;
        Lot largest = lots[0];
        for (int i = 0; i < size; i++) {
            total += lots[i].quantity;
            if (lots[i].quantity > largest.quantity) largest = lots[i];
        }
        System.out.printf("批次 %d，总片数 %d，最大 %s (%d)%n",
                size, total, largest.id, largest.quantity);
    }

    public static void main(String[] args) {
        Lot[] lots = new Lot[LIMIT];
        int size = 0;
        System.out.println("每行输入 批次号 数量 优先级(1~3)，s 统计，q 退出");
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String line = in.nextLine().strip();
            if (line.equalsIgnoreCase("q")) break;
            if (line.equalsIgnoreCase("s")) {
                report(lots, size);
                continue;
            }
            Lot lot = parse(line);
            if (lot == null) {
                System.out.println("格式或范围有误，请重试，例如 A01 25 2");
                continue;
            }
            if (size == lots.length) {
                System.out.println("容量已满，本条未录入");
                continue;
            }
            lots[size++] = lot;
            System.out.printf("已录入 %s，%d 片，优先级 %d%n", lot.id, lot.quantity, lot.priority);
        }
        report(lots, size);
    }
}
