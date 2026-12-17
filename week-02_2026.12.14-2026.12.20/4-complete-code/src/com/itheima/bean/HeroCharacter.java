package com.itheima.bean;

public class HeroCharacter extends Character {
    public static final int POINTS = 20;
    public static final int SKILL_COST = 10;

    public HeroCharacter(String name, int life, int attack, int defense) {
        super(name, 100 + life * 10, 10 + attack * 2, defense);
        if (life < 0 || attack < 0 || defense < 0 || life + attack + defense != POINTS) {
            throw new IllegalArgumentException("请恰好分配 20 点属性。");
        }
    }

    public boolean canUseSkill() {
        return getHp() > SKILL_COST;
    }

    public int strongHit(EnemyCharacter enemy) {
        if (!canUseSkill()) return 0;
        takeDamage(SKILL_COST);
        return strike(enemy, 180);
    }

    public int absorbLife(int recovery) {
        if (!canUseSkill()) return 0;
        takeDamage(SKILL_COST);
        return heal(recovery);
    }

    public int restAfterWin(int recovery) {
        return heal(recovery);
    }

    public void levelUp() {
        grow(30, 5, 3);
    }
}
