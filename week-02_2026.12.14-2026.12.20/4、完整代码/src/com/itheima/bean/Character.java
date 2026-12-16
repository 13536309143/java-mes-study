package com.itheima.bean;

// 玩家和对手共享的属性及伤害计算。
public abstract class Character {
    private final String name;
    private int hp;
    private int maxHp;
    private int attack;
    private int defense;

    protected Character(String name, int maxHp, int attack, int defense) {
        this.name = name;
        this.hp = maxHp;
        this.maxHp = maxHp;
        this.attack = attack;
        this.defense = defense;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int damage) {
        hp = Math.max(0, hp - damage);
    }

    protected int heal(int amount) {
        int before = hp;
        hp = Math.min(maxHp, hp + amount);
        return hp - before;
    }

    protected void grow(int extraHp, int extraAttack, int extraDefense) {
        maxHp += extraHp;
        attack += extraAttack;
        defense += extraDefense;
    }

    // 先乘技能倍率，再减防御。保留至少 1 点伤害，避免高防御导致僵局。
    protected int strike(Character target, int percent) {
        int damage = Math.max(1, attack * percent / 100 - target.defense);
        damage = target.reduceDamage(damage);
        target.takeDamage(damage);
        return damage;
    }

    protected int reduceDamage(int damage) {
        return damage;
    }

    public int normalAttack(Character target) {
        return strike(target, 100);
    }

    public String healthBar() {
        int filled = hp * 20 / maxHp;
        return "[" + "█".repeat(filled) + " ".repeat(20 - filled) + "] "
                + hp + "/" + maxHp + " HP";
    }

    @Override
    public String toString() {
        return name + "  生命 " + hp + "/" + maxHp + "  攻击 " + attack + "  防御 " + defense;
    }
}
