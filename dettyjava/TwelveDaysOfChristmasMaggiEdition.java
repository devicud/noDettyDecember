import java.util.Scanner;
public class TwelveDaysOfChristmasMaggiEdition{
	public static void main(String[]args){
	  Scanner input = new Scanner (System.in);
	  System.out.print("Enter Number of days (1-12): ");
	  int days = input.nextInt();
	  while (days>12||days<1){
	    System.out.print("Invalid Input");
	    System.out.print("Enter Number of days (1-12): ");
      days = input.nextInt();
	  }
	  System.out.println();
		String[] arrayOfDays = {"first","second","third","fourth","fifth","sixth","seventh","eighth","ninth","tenth","eleventh","twelveth"};
		String[] arrayOfMethods = {"Fufu with egusi.", "Two gizdodo,", "Three party jollof,", "Four peppered turkey,","Five meat pies,", "Six plates of fried rice,", "Seven portions of moi moi,", "Eight pieces of suya", "Nine pieces of akara,", "Ten puff-puffs,", "Eleven portions of Ofada rice,", "Twelve pieces of grilled chicken,"};
     for (int daysCounter = days-1; daysCounter>=0; daysCounter--){
      System.out.printf("On the %s Day of christmas, \nmy MAGGI gave to me:\n\n", arrayOfDays[daysCounter]);
        for (int giftCounter = daysCounter; giftCounter>=0; giftCounter--){
        if (giftCounter == 0 && daysCounter>0){
          System.out.print("And ");
        }
        System.out.println(arrayOfMethods[giftCounter]);
        }
      System.out.println("_____________________________________________");
     }
	}
}
