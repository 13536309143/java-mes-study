import java.util.*;
import java.math.*;

public class DecimalMath {
    public static void main(String[] args) {
        BigInteger big = BigInteger.valueOf(Long.MAX_VALUE).add(BigInteger.ONE);
        System.out.println(big);
        System.out.println(Arrays.toString(big.divideAndRemainder(BigInteger.TEN)));
        System.out.println(0.1 + 0.2);
        BigDecimal a = new BigDecimal("0.1");
        BigDecimal b = new BigDecimal("0.2");
        System.out.println(a.add(b));
        System.out.println(BigDecimal.TEN.divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_UP));
        BigDecimal x = new BigDecimal("2.0"), y = new BigDecimal("2.00");
        System.out.println(x.compareTo(y) + " " + x.equals(y));
    }
}
