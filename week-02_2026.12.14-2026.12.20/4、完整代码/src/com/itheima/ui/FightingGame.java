package com.itheima.ui;

import com.itheima.bean.EnemyCharacter;
import com.itheima.bean.HeroCharacter;

import java.util.Random;
import java.util.Scanner;

public class FightingGame {
    private final Scanner input;
    private final Random random = new Random();

    public FightingGame(Scanner input) {
        this.input = input;
    }

    public void start(String username) {
        HeroCharacter hero = createHero(username);
        int wins = 0;
        do {
            EnemyCharacter enemy = EnemyCharacter.randomOpponent(random, wins);
            System.out.printf("%n========== 第 %d 场 ==========%n", wins + 1);
            System.out.println("我方  " + hero);
            System.out.println("对手  " + enemy + "  技能 " + enemy.getSkill());
            fight(hero, enemy);
            if (!hero.isAlive()) {
                System.out.println("你被" + enemy.getName() + "击败了。");
                break;
            }

            wins++;
            int recovered = hero.restAfterWin(20 + random.nextInt(21));
            System.out.printf("战胜了%s！恢复 %d 点生命，当前胜场 %d。%n", enemy.getName(), recovered, wins);
            if (wins % 3 == 0) {
                hero.levelUp();
                System.out.println("角色升级！生命上限 +30，攻击 +5，防御 +3。");
            }
            System.out.println(hero);
        } while (continueGame());

        System.out.printf("%n游戏结束，%s 的总胜场为 %d。%n", username, wins);
    }

    private HeroCharacter createHero(String name) {
        System.out.println("\n创建角色 · " + name + "    共 20 点属性");
        System.out.println("初始生命 100，攻击 10，防御 0。");
        System.out.println("每点增加 10 生命、2 攻击或 1 防御。直接按回车可采用推荐加点。");
        int life = readPoints("生命", 0, HeroCharacter.POINTS, 10);
        int remaining = HeroCharacter.POINTS - life;
        int attack = readPoints("攻击", 0, remaining, remaining / 2);
        remaining -= attack;
        int defense = readPoints("防御", remaining, remaining, remaining);
        return new HeroCharacter(name, life, attack, defense);
    }

    private int readPoints(String attribute, int min, int max, int defaultValue) {
        while (true) {
            System.out.printf("%s（剩余 %d，回车分配 %d）> ", attribute, max, defaultValue);
            String answer = input.nextLine().trim();
            if (answer.isEmpty()) return defaultValue;
            try {
                int points = Integer.parseInt(answer);
                if (points >= min && points <= max) return points;
            } catch (NumberFormatException ignored) {
                // 超大整数和非数字输入统一提示后重试。
            }
            if (min == max) {
                System.out.println("请将剩余 " + max + " 点全部分给防御。");
            } else {
                System.out.println("请输入 0 到 " + max + " 的整数。");
            }
        }
    }

    private void fight(HeroCharacter hero, EnemyCharacter enemy) {
        int round = 1;
        while (hero.isAlive() && enemy.isAlive()) {
            System.out.printf("%n── 第 %d 回合 ──%n", round++);
            System.out.println("我方 " + hero.healthBar() + "  " + hero.getName());
            System.out.println("对手 " + enemy.healthBar() + "  " + enemy.getName());
            playerTurn(hero, enemy);
            if (!enemy.isAlive()) break;

            boolean useSkill = random.nextBoolean();
            int damage = enemy.act(hero, useSkill);
            String action = useSkill ? enemy.getSkill() : "普通攻击";
            if (damage == 0) {
                System.out.println(enemy.getName() + "进入防御姿态，下回合受到的伤害减半。");
            } else {
                System.out.printf("%s使用%s，造成 %d 点伤害。%n", enemy.getName(), action, damage);
            }
        }
    }

    private void playerTurn(HeroCharacter hero, EnemyCharacter enemy) {
        System.out.println("[1] 普通攻击    [2] 强力一击    [3] 生命吸取");
        System.out.println("技能消耗 10 HP。强力一击按 180% 攻击计算，生命吸取恢复 0~20 HP。");
        while (true) {
            System.out.print("选择行动 > ");
            String action = input.nextLine().trim();
            if ((action.equals("2") || action.equals("3")) && !hero.canUseSkill()) {
                System.out.println("生命不足，请选择普通攻击。");
                continue;
            }
            switch (action) {
                case "1" -> System.out.printf("普通攻击造成 %d 点伤害。%n", hero.normalAttack(enemy));
                case "2" -> System.out.printf("消耗 10 HP，强力一击造成 %d 点伤害。%n", hero.strongHit(enemy));
                case "3" -> System.out.printf("消耗 10 HP，生命吸取恢复 %d 点生命。%n",
                        hero.absorbLife(random.nextInt(21)));
                default -> {
                    System.out.println("请输入 1、2 或 3。");
                    continue;
                }
            }
            return;
        }
    }

    private boolean continueGame() {
        while (true) {
            System.out.print("继续下一场战斗？(y/n) > ");
            String answer = input.nextLine().trim();
            if (answer.equalsIgnoreCase("y")) return true;
            if (answer.equalsIgnoreCase("n")) return false;
            System.out.println("请输入 y 或 n。");
        }
    }
}
