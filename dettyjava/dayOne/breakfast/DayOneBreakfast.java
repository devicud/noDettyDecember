import java.util.Scanner;
	public class DayOneBreakfast{
		public static void main(String [] args){
		  Scanner input = new Scanner(System.in);
		  System.out.print("Enter any Sentence: ");
		  String word = input.nextLine();
			System.out.println(toUpperCase(word));
		}
		public static String toUpperCase(String word){
			char [] uppercase = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
			char [] lowercase = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
			char [] charOfWord = new char[word.length()];
			for (int count = 0; count < word.length(); count ++){
			  charOfWord[count] = word.charAt(count);
			}
			/*int counter = 0;
			for (char character:charOfWord){
			    for (int index = 0; index <uppercase.length; index++){
			      if (character == uppercase[index]){
			        charOfWord[counter] = uppercase[index];
			        counter++;
			      }
			      
			    }
			    counter++;
			}*/
			
			int counter2 = 0;
			for (char character:charOfWord){
			    for (int index = 0; index <lowercase.length; index++){
			      if (character == lowercase[index]){
			        charOfWord[counter2] = uppercase[index];
			        //counter2++;
			      }
			      
			    }
			    counter2++;
			}
			String newWord = "";
			int counter3;
			for (char character:charOfWord){
			  newWord+=character;
			}
			return newWord;
		}
	}
