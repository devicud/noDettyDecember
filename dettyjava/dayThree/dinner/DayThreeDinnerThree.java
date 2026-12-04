import java.util.Arrays;
	public class DayThreeDinnerThree{
		public static void main (String [] args){
			int [] array = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
			int reverseIndex = 0;
			for (int index = array.length-1; index>=(array.length/2); index--){
				int temporaryStorage = array[reverseIndex];
				array[reverseIndex] = array[index];
				array[index] = temporaryStorage;
				reverseIndex++;
				
			}
			System.out.println(Arrays.toString(array));
		}
	}
