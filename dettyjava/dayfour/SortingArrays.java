import java.util.Arrays;
public class SortingArrays{

	public static int[] sortArray(int[] array){
		for (int index = 0; index< array.length; index++){
			
			for (int innerIndex = 0; innerIndex<array.length-index-1; innerIndex++){
				if (array[innerIndex]>array[innerIndex+1]){
					array[innerIndex] = array[innerIndex] + array[innerIndex + 1];
					array[innerIndex + 1] = array[innerIndex] - array[innerIndex + 1];
					array[innerIndex] = array[innerIndex] - array[innerIndex + 1];
					
				}
			}
		}
		return array;
	}
	public int[] mergeArray(int [] firstArray,int[] secondArray){
		 firstArray = sortArray(firstArray);
		 secondArray = sortArray(secondArray);
		int [] newArray = new int [firstArray.length + secondArray.length];
		int newArrayIndex= 0;
		for (int index = 0; index< firstArray.length; index++){
			newArray[newArrayIndex] = firstArray[index];
			newArrayIndex++;
		}
		for (int index = 0; index< secondArray.length; index++){
			newArray[newArrayIndex] = secondArray[index];
			newArrayIndex++;
		}
		 newArray = sortArray(newArray);
		 
		 return newArray;
	
	}
	
	/*public static void main(String [] args){
		int[] array = {5,6,7,8,9,10};
		int [] array2 = {1,2,3,4};
		System.out.println(Arrays.toString(mergeArray(array,array2)));
	}
	*/
	
}
