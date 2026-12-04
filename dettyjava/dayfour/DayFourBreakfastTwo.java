public class DayFourBreakfastTwo{
	public static void main(String [] args){
		int sum = 0;
		for (int counter = 1; counter<=100; counter++){
			if (counter%5 == 0){
				sum+=counter;
			}
		}
		System.out.println("The sum of all the numbers from 1-100 that are divisible by 5 is " + sum);
	}
}
