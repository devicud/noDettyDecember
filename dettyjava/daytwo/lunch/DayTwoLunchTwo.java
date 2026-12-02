import java.util.Scanner;
	public class DayTwoLunchTwo{
		public static void main (String [] args){
			Scanner input = new Scanner (System.in);
			int fixedNumber = 78;
			System.out.print("Guess a lucky number from 1 to 1000: ");
			int number = input.nextInt();
			while (number!= fixedNumber){
				if (number>fixedNumber){
					System.out.println("Too high!!!");
				}
				if (number<fixedNumber){
					System.out.println("Too low!!!");
				}
			System.out.print("Guess a lucky number from 1 to 1000: ");
			number = input.nextInt();
			}
			System.out.println("Congratulations!! You guessed the correct number!");
		}
	}
