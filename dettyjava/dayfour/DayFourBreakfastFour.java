import java.util.Scanner;
public class DayFourBreakfastThree{
	public static void main(String[] args){
		String [] array = {"owolabi","victor","kamdi","chidubem","paul","mathew"};
		Scanner input = new Scanner(System.in);
		System.out.print("Enter word: ");
		String word = input.nextLine();
		for (int index = 0; index< array.length	; index++){
			if (array[index].equals(word)){
				System.out.println("The index of this word in the array is " + index);
				break;
			}
			if (index == array.length-1){
				System.out.println(-1);
			}
		}
	}
}
