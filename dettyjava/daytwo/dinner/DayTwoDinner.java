public class DayTwoDinner{
	public static void main (String [] args){
	
	System.out.println( secondLargest());
	
	}
	public static int secondLargest(int [] array){
		int largest = array [0];
		int secondLargest = array[1];
		for (int counter = 1; counter< array.length; counter++){
			if (array[counter] > largest){
				secondLargest = largest;
				largest = array[counter];
			}
			
		}
				for (int counter = 1; counter< array.length; counter++){
					if (array[counter]== largest){
					continue;  
					}
					else if (array[counter]> secondLargest){
					secondLargest  = array[counter];  
					}
					
			}
			return secondLargest;
		
		
	}
	public static String secondLargest(){
	  int [] array = {4,3,4,2,3,1};
		int secondLargest = secondLargest(array);
		
		return ("The second largest number is " + secondLargest);
	}
}

