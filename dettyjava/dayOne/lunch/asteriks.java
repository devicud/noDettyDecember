import java.util.Scanner;
import java.util.Arrays;
public class asteriks{
	public static void main (String [] args){
	Scanner input = new Scanner (System.in);
		int counter = 1;
		int index = 0;
		int newIndex = 0;
		int [] array = new int[counter];
		
	/*	System.out.print("Enter number (Enter '22' to end): ");
		int number = input.nextInt();
		
	  if (number<0 || number>15){
		  System.out.println("Invalid input");
		}
		else {
		array[index] = number;
		}
		
    int[] array2 = new int [array.length];
    
    array2 = array;
		index++;*/
		
		while (true){
		  System.out.print("Enter number (Enter '22' to end): ");
		  int number = input.nextInt();
		  
		  if (number == 22){break;}
		  else if (number<0 || number>15){
		    System.out.println("Invalid input");
		  }
		  else{
		    int[] array2 = new int[array.length];
		  	array2 = array;
		  	array = new int [array2.length+1];
		  	
		  	for (newIndex = 0; newIndex < array2.length; newIndex++){
		  	  array[newIndex] = array2[newIndex];
		  	}
		  	if (newIndex==array2.length){
		  	  array[newIndex] = number;
		  	}
		  	//index++;
		  	}
		}
		
		int index3 = 0;
		for (int rows = 1; rows<=array.length ; rows++){
		  for (int column = 1; column<= array[index3]; column++){
		      System.out.print("*");
		  }
		  index3++;
		  System.out.println();
		}
	}
}
