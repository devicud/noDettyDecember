import java.util.Scanner;
import java.util.Arrays;
public class DayThreeDinner{
	public static int stringCount(String sentence){
		char [] array = new char [sentence.length()];
		int counter = 1;
		for (int index = 0; index<array.length; index++){
			array[index] = sentence.charAt(index);
			if (sentence.charAt(index) == ' ' && sentence.charAt(index+1) == ' '){continue;}
			if (sentence.charAt(index) == ' '){
				counter++;
				
			}
		}
		String [] newArray = new String [counter];
		String word = "";
		counter = 0;
		int indexOfNewArray = 0;
		for (int string = 0; string<array.length; string++){
				word = "";
			for (int index = counter; index<array.length; index++){
				if (array[counter] == ' '){counter++;break;}
				word+=array[index];
				counter++;
			}
			if (word !=""){
			newArray[indexOfNewArray] = word;
			indexOfNewArray++;
			}
		}
		counter = 0;
		for (String index : newArray)  {
			if (index.length()>5){
				counter++;
			}
		}
		return counter;
	}
	public static void main(String [] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter sentence: ");
		String sentence = input.nextLine();
		System.out.println("There are "+ stringCount(sentence)+ " words greater then five letters in this sentence");
	}
}
