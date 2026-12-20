import java.security.SecureRandom;
public class DiceRoll{
	public static void main(String [] args){
		int [] sumFrequency = new int[13];
		SecureRandom diceOne = new SecureRandom();
		SecureRandom diceTwo = new SecureRandom();
		for (int counter = 1; counter<=30000000; counter++){
			int diceOneFace = 1 + diceOne.nextInt(6);
			int diceTwoFace = 1 + diceTwo.nextInt(6);
			int sum = diceOneFace + diceTwoFace;
			sumFrequency[sum]++;
		}
		System.out.printf("sum\t%s\n","Frequency");
		for (int index = 2; index< sumFrequency.length; index++){
			System.out.printf("%d\t%d\n", index, sumFrequency[index]);
		}
	}
}
