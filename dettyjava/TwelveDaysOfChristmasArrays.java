public class TwelveDaysOfChristmasArrays{
	public static void main(String[]args){
		String[] arrayOfDays = {"first","second","third","fourth","fifth","sixth","seventh","eighth","ninth","tenth","eleventh","twelveth"};
		String[] arrayOfMethods = {"A partridge in a pear tree.", "Two turtle doves,", "Three French hens,", "Four calling birds,","Five gold rings,", "Six geese a-laying,", "Seven swans a-swimming,", "Eight maids a-milking", "Nine ladies dancing,", "Ten lords a-leaping,", "Eleven pipers piping,", "Twelve drummers drumming,"};
     for (int daysCounter = 0; daysCounter<12; daysCounter++){
      System.out.printf("On the %s Day of christmas, \nmy true love sent to me\n\n", arrayOfDays[daysCounter]);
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
