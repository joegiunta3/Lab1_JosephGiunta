import java.util.Scanner;

public class Main {

    private static final int DICE_PER_ROLL = 4;

    public static void main(String[] args) {
        System.out.println("=== Four-Dice Goal Game ===");
        System.out.println("Rules:");
        System.out.println("- Roll 4 dice. Sum 7, 11, 15, 21 = INSTANT WIN");
        System.out.println("- Sum 10, 12, 19, 20, 22, 23, 24 = INSTANT LOSS");
        System.out.println("- Any roll of 13 at ANY time = LOSS");
        System.out.println("- Otherwise your first sum becomes the GOAL. Keep rolling 4 dice until:");
        System.out.println("  -> You match the GOAL (win) or roll 13 (lose).");
        System.out.println();

        try (Scanner sc = new Scanner(System.in)) {
            prompt(sc, "Press ENTER to roll your first 4 dice...");
            int sum = rollAndShow();

            DiceGame.Result first = DiceGame.evaluateFirstRoll(sum);
            if (first == DiceGame.Result.WIN) {
                System.out.println("You won on the first roll.");
                return;
            } else if (first == DiceGame.Result.LOSE) {
                System.out.println("You lost on the first roll.");
                return;
            }

            int goal = sum;
            System.out.println("Your goal is: " + goal);

            while (true) {
                prompt(sc, "Press ENTER to roll again...");
                int s = rollAndShow();
                DiceGame.Result next = DiceGame.evaluateSubsequentRoll(s, goal);

                if (next == DiceGame.Result.WIN) {
                    System.out.println("You hit the goal. You won.");
                    break;
                } else if (next == DiceGame.Result.LOSE) {
                    System.out.println("You rolled 13. You lost.");
                    break;
                } else {
                    System.out.println("No result. Keep rolling...");
                }
            }
        }
    }

    private static void prompt(Scanner sc, String msg) {
        System.out.println();
        System.out.print(msg);
        sc.nextLine();
    }

    private static int rollAndShow() {
        int[] dice = new int[DICE_PER_ROLL];
        int sum = 0;
        for (int i = 0; i < DICE_PER_ROLL; i++) {
            dice[i] = Dice.d6();
            sum += dice[i];
        }
        System.out.printf("You rolled: [%d, %d, %d, %d]  -> Sum = %d%n",
                dice[0], dice[1], dice[2], dice[3], sum);
        return sum;
    }
}
