import java.util.Arrays;

public class DiceRoller {
    public static int[] roll(int numDice) {
        int[] dice = new int[numDice];
        for (int i = 0; i < numDice; i++) {
            dice[i] = (int)(Math.random() * 6) + 1;
        }
        Arrays.sort(dice);
        return dice;
    }
}