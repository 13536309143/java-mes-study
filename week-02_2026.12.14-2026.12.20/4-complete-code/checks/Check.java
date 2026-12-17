import com.itheima.bean.*;
import java.math.*;
import java.util.*;

// AI 补充 · 用确定的输入复查原笔记。运行时加 -ea。
public class Check {
    static class Parent {
        private int n = 7;
        public final int value() { return n; }
        static int shared() { return 9; }
        int read() { return n; }
    }
    static class Child extends Parent {
        int n = 3;
        @Override int read() { return n; }
    }
    static void change(Child c) { c.n++; c = new Child(); c.n = 99; }
    static boolean prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) if (n % i == 0) return false;
        return true;
    }
    static boolean narcissistic(int n) {
        if (n < 0) return false;
        int digits = Integer.toString(n).length(), rest = n;
        long sum = 0;
        do {
            int d = rest % 10;
            long power = 1;
            for (int j = 0; j < digits; j++) power *= d;
            sum += power;
            rest /= 10;
        } while (rest > 0);
        return sum == n;
    }
    public static void main(String[] args) {
        if (!Check.class.desiredAssertionStatus()) throw new IllegalStateException("请加 -ea");
        Child c = new Child();
        Parent p = c;
        assert Child.shared() == 9 && c.value() == 7 && p.read() == 3;
        change(c);
        assert p.read() == 4;
        assert new String("abc").equals("abc") && "😀".length() == 2;
        StringBuilder sb = new StringBuilder("abc");
        String old = sb.toString();
        assert sb == sb.reverse() && old.equals("abc") && sb.toString().equals("cba");
        assert sb.append((String) null).toString().equals("cbanull");
        ArrayList<Integer> xs = new ArrayList<>(List.of(1, 2, 1));
        assert xs.remove(1) == 2 && xs.remove(Integer.valueOf(1)) && xs.equals(List.of(1));
        assert prime(97) && !prime(1) && !prime(49) && prime(Integer.MAX_VALUE);
        assert narcissistic(153) && narcissistic(1634) && !narcissistic(154);
        assert Math.round(-1.5) == -1 && Math.floor(-1.5) == -2;
        assert new BigDecimal("0.1").add(new BigDecimal("0.2")).equals(new BigDecimal("0.3"));
        assert new BigDecimal("2.0").compareTo(new BigDecimal("2.00")) == 0;
        assert !new BigDecimal("2.0").equals(new BigDecimal("2.00"));
        assert BigDecimal.TEN.divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_UP).toString().equals("3.33");
        assert BigInteger.valueOf(Long.MAX_VALUE).add(BigInteger.ONE).equals(BigInteger.TWO.pow(63));
        HeroCharacter hero = new HeroCharacter("A",10,5,5);
        EnemyCharacter enemy = new EnemyCharacter(EnemyCharacter.Type.WARRIOR,0);
        assert hero.getHp() == 200 && hero.strongHit(enemy) == 26;
        assert hero.getHp() == 190 && enemy.getHp() == 54;
        assert hero.restAfterWin(40) == 10;
        hero.levelUp();
        assert hero.getHp() == 200 && hero.getMaxHp() == 230;
        hero.takeDamage(190);
        assert !hero.canUseSkill() && hero.strongHit(enemy) == 0 && enemy.getHp() == 54;
        try {
            new HeroCharacter("B", 10, 5, 4);
            throw new AssertionError("19 点分配应失败");
        } catch (IllegalArgumentException expected) { }
        System.out.println("OK");
    }
}
