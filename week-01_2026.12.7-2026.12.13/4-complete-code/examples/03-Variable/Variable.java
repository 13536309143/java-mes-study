public class Variable {
    public static void main(String[] args) {
        int balance = 10;
        balance = balance + 5;
        {
            int fee = 2;
            balance -= fee;
        }
        System.out.println(balance);
    }
}
