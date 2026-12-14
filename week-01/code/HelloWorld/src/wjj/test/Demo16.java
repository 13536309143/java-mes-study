package wjj.test;
import java.util.Scanner; // 需手动导入

public class Demo16 {
//    public static void main(String[] args) {
//    /*
//        需求：初始最大生命200，受到X点伤害，技能恢复Y点血，X和Y由键盘录入而来
//        假设，游戏人物不会死亡，最少1点血
//        问：最终游戏人物血量是多少？
//    */
//
//        // 1. 定义变量记录游戏人物的生命值
//        int hp = 200;
//
//        // 2. 键盘录入一个值，表示当前人物受到的伤害
//        System.out.println("请输入当前人物受到的伤害：");
//        Scanner sc = new Scanner(System.in);
//        int hurt = sc.nextInt();
//
//        // 3. 计算当前的血量（受伤害）
//        hp = hp - hurt;
//
//        // 游戏人物不会死亡，最少1点血
//        if (hp <= 0) {
//            hp = 1;
//        }
//
//        // 4. 键盘录入一个值，表示技能回复的血量
//        System.out.println("请输入技能回复的血量：");
//        int add = sc.nextInt();
//
//        // 5. 计算当前游戏人物的血量（回血）
//        hp = hp + add;
//
//        // 血量上限为200（图6逻辑）
//        if (hp > 200) {
//            hp = 200;
//        }
//
//        System.out.println("当前游戏人物的血量是：" + hp);
//        sc.close(); // 建议关闭资源
//    }
public static void main(String[] args) {
    /*
        需求：定义一个小数表示考试成绩
        判断学生的考试成绩，如果大于等于60分输出通过，否则不通过。
    */

    // 1. 定义一个小数表示考试成绩
    double score = 80;

    // 2. 判断学生的考试成绩，如果大于等于60分输出通过，否则不通过。
    if (score >= 60) {
        System.out.println("通过");
    } else {
        System.out.println("不通过");
    }
}

}
