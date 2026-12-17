package com.itheima.bean;

import java.util.Random;

public class EnemyCharacter extends Character {
    public enum Type {
        WARRIOR("初级战士", 80, 15, 10, "猛击"),
        ASSASSIN("敏捷刺客", 60, 20, 5, "快速攻击"),
        TANK("重装坦克", 120, 10, 20, "防御姿态"),
        MAGE("神秘法师", 70, 25, 8, "火球术");

        final String name;
        final int hp, attack, defense;
        final String skill;

        Type(String name, int hp, int attack, int defense, String skill) {
            this.name = name;
            this.hp = hp;
            this.attack = attack;
            this.defense = defense;
            this.skill = skill;
        }
    }

    private final Type type;
    private boolean defending;

    public EnemyCharacter(Type type, int wins) {
        super(type.name, type.hp + wins * 10, type.attack + wins * 3, type.defense + wins * 2);
        this.type = type;
    }

    public static EnemyCharacter randomOpponent(Random random, int wins) {
        Type[] types = Type.values();
        return new EnemyCharacter(types[random.nextInt(types.length)], wins);
    }

    public String getSkill() {
        return type.skill;
    }

    @Override
    protected int reduceDamage(int damage) {
        return defending ? Math.max(1, damage / 2) : damage;
    }

    public int act(HeroCharacter hero, boolean useSkill) {
        // 上一回合的防御姿态只覆盖玩家的一次行动。
        defending = false;
        if (!useSkill) return normalAttack(hero);
        return switch (type) {
            case WARRIOR -> strike(hero, 150);
            case MAGE -> strike(hero, 180);
            case ASSASSIN -> {
                int first = strike(hero, 50);
                yield first + (hero.isAlive() ? strike(hero, 50) : 0);
            }
            case TANK -> {
                defending = true;
                yield 0;
            }
        };
    }
}
