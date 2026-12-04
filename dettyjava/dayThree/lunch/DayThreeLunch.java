import java.util.Scanner;
import java.util.Arrays;
	public class DayThreeLunch {
		public static void main (String [] args){
			int [] array = {2,3,3,3,3,3,4,5,6,4,4,3,2,7};
			System.out.println(Arrays.toString(removeDuplicateIn(array)));
		} 
		public static int[] removeDuplicateIn(int[] array){
		int index2 = 0;
			int [] array2 = new int[array.length];
			int counter = 0;
			for (int index = 0; index<array.length; index++){
				for ( index2 = 0; index2<array.length; index2++){
					if (array[index]== array2[index2]){
						break;
						}
						if (array[index] != array2[index2] && index2 == array.length-1){
						array2[counter] = array[index];
						counter++;
						}
					
				}
				
			}
			int [] new_array = new int [counter];
			for (int index = 0; index<new_array.length; index++){
				new_array[index] = array2[index];
			}
			return new_array;
		}
	}
