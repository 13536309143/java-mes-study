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
