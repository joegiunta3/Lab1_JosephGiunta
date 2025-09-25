import java.util.Set;

public class DiceGame {
    private static final Set<Integer> INSTANT_WINS  = Set.of(7, 11, 15, 21);
    private static final Set<Integer> INSTANT_LOSSES = Set.of(10, 12, 19, 20, 22, 23, 24);

    public enum Result { WIN, LOSE, CONTINUE }

    // First roll 
    public static Result evaluateFirstRoll(int sum) {
        if (sum == 13) return Result.LOSE;
        if (INSTANT_WINS.contains(sum)) return Result.WIN;
        if (INSTANT_LOSSES.contains(sum)) return Result.LOSE;
        return Result.CONTINUE;
    }

    // Subsequent roll 
    public static Result evaluateSubsequentRoll(int sum, int goal) {
        if (sum == 13) return Result.LOSE;
        if (sum == goal) return Result.WIN;
        return Result.CONTINUE;
    }
}
