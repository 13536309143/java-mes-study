---
id: W02-C20
title: "综合项目：从主菜单到结算"
status: 待本人复核
mastery: 待验证
updated: 2026-12-16
source: ../../1、自己笔记/15-project/raw.md
---

# 综合项目：从主菜单到结算

[本周目录](../README.md) · [原稿 P2929～P2930](../../1、自己笔记/15-project/raw.md) · [课程第 135–145 集](https://www.bilibili.com/video/BV1TJxCzSEEZ/?p=135)

## 本章要解决的问题

输入一次行动后，哪些对象变了，程序又回到哪里？

## 核心概念

原稿 P2929 只标了项目位置。以下按本地七个源文件追踪。App 创建一个 Scanner，交给 Login。注册校验用户名、查重、确认两次密码，再加入 ArrayList<User>。账号只在本次进程中存在。验证码错误时留在内层循环，验证通过后才检查密码。

登录成功后 FightingGame 创建一次 HeroCharacter。20 点按 10、5、5 分配，生命为 100 + 10×10 = 200，攻击为 10 + 5×2 = 20，防御为 5。每场按已有胜场和枚举类型创建新对手，每回合先让玩家行动。

首场战士有 80 生命、10 防御。选择强力一击先消耗 10 生命，再算 20×180/100 − 10 = 26。若对手仍存活才执行敌方行动。胜利先恢复生命，再每三胜增加上限、攻击和防御。主动结束和失败都会输出总胜场。 下方单文件复现玩家的一次行动，完整项目保留七个源文件。

## 示例与实践

[原始练习](../../4、完整代码/src/com/itheima/App.java) · [AI 补充完整源码](../../4、完整代码/examples/56-RoundTrip/RoundTrip.java) · [全部例程](../../4、完整代码/README.md)

```java
public class RoundTrip {
    public static void main(String[] args) {
        Hero hero = new Hero(10, 5, 5);
        int enemyHp = 80;
        int damage = hero.strongHit(10);
        enemyHp = Math.max(0, enemyHp - damage);
        System.out.println(damage);
        System.out.println(hero.hp + " / " + enemyHp);
    }

    static class Hero {
        int hp, attack;
        Hero(int life, int power, int defense) {
            if (life < 0 || power < 0 || defense < 0 || (long) life + power + defense != 20) {
                throw new IllegalArgumentException("需要分配 20 点");
            }
            hp = 100 + 10 * life;
            attack = 10 + 2 * power;
        }
        int strongHit(int defense) {
            if (hp <= 10) return 0;
            hp -= 10;
            return Math.max(1, attack * 180 / 100 - defense);
        }
    }
}
```

在当前源码目录运行 `java RoundTrip.java`，Java 21 实测结果如下。

```text
26
190 / 54
```

## 常见误区与纠正

技能条件是 hp > 10，正好 10 不可用。生命吸取会先扣再恢复，显示恢复量不等于净增量。第 145 集扩展未实现。账号与密码只作本地练习，不要输入真实资料。

## 我的理解与未解决问题

原稿见 [P2929 起](../../1、自己笔记/15-project/raw.md)。以下为 AI 自测建议，仍需本人独立解释并复写。

## 自测与验证

为什么打满三场，生命上限变了却没有回满？

参考答案　levelUp 调用 grow 只改变上限和攻防。若升级前恰好 200/200，升级后为 200/230。下一场的对手也按 3 胜增强。

## 来源与整理记录

2026-12-16　按 [12.14 原稿](../../1、自己笔记/12.14.docx)、[Java149 分集](../Java149.md) 与原代码整理。示例已用 JDK 21 独立编译运行。[验证范围](../practice-review.md)。

Java SE 21　[JLS 第 8 章](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [ArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html)
