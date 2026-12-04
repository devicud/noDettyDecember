import java.util.Scanner;
	public class DayFourBreakfast{
		public static void main(String[] args){
			Scanner input = new Scanner (System.in);
			System.out.print("Enter Word: ");
			String word = input.nextLine();
			for (int index = 0; index<word.length(); index+=2){
				System.out.println(word.charAt(index));
			}
		}
	}
