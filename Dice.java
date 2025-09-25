import java.security.SecureRandom;

public class Dice {
    private static final SecureRandom RNG = new SecureRandom();

    public static int d6() {
        return 1 + RNG.nextInt(6);
    }

    public static int rollSum(int count) {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += d6();
        }
        return sum;
    }
}
