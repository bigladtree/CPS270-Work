/*
 * Coded 4/08/2026
 * CPS 270 11 am class
 * Program: Tracking how long on average it takes to flip a coin and get heads 3 consecutive times
 */
import java.util.Random;
public class Main {

	public static void main(String[] args) {
		int heads = 0, totalFlips = 0, amtFlips = 0, turns = 5;
		Random random = new Random();
		
		
		for (int i = 0; i < turns; i++) {
			System.out.println("Turn " + (i + 1) + ": ");
			while (heads != 3) {
				int coin = random.nextInt(2);
				if (coin == 0) {
					heads++;
					amtFlips++;
				} else {
					heads = 0;
					amtFlips++;
				}
			}
			System.out.println("Amount of Flips: " + amtFlips);
			System.out.printf("Percentage of Heads to # of Flips: %.2f%% \n", ((3.0/amtFlips) * 100));
			heads = 0;
			totalFlips += amtFlips;
			amtFlips = 0;
			System.out.println();
		}
		double totalHeads = 3 * turns;
		int avgFlips = totalFlips/turns;
		System.out.println("\nAverage number of flips: " + avgFlips);
		System.out.printf("Overall percentage of Heads to # of Flips: %.2f%%", ((totalHeads/totalFlips) * 100));

	}

}
