public class DayThreeDinnerTwo{
	public static void main (String [] args){
		int [] array = {0,1};
		int sum = 0;
		
		while (sum < 100){
		System.out.println(sum);
		int firstNumber = sum;
		sum = array[0] + array[1];
		int secondNumber = sum;
		
		array [0] = firstNumber;
		array[1] = secondNumber;
		}
	}
}
