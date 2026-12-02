import java.util.Scanner;
public class DayTwoLunchOne{
	public static void main (String [] args){
		Scanner input = new Scanner (System.in);
		System.out.print("Enter number: ");
		int number = input.nextInt();
		int primeCounter = 0;
		for (int factor = 1; factor<= number; factor++){
			if(number%factor == 0){
			primeCounter++;
			}
		}
		if (primeCounter == 2){
			System.out.println("It is a prime number");
			System.out.println("The prime numbers from 1 to " + number + " are:");
		for (int counter = 1; counter <= number; counter++){
		primeCounter = 0;
		for (int factor = 1; factor<= counter; factor++){
			if(counter%factor == 0){
			primeCounter++;
			}
			
		}
		if (primeCounter == 2){
			System.out.println(counter);
		}
		}
		}
		else{
			System.out.println("It is not a prime number");
		}
		
	}
}
