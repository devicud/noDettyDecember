public class TwelveDaysOfChristmasMethods{
	public static String firstDay(){
		return "A partridge in a pear tree.";
		}
		public static String secondDay(){
		String song = "\nTwo turtle doves,\nAnd ";
		return song + firstDay();
		}
		public static String thirdDay(){
		String song = "\nThree French hens,";
		return song + secondDay();
		}
		public static String fourthDay(){
		String song = "\nFour calling birds,";
		return song + thirdDay();
		}
		public static String fifthDay(){
		String song = "\nFive gold rings,";
		return song + fourthDay();
		}
		public static String sixthDay(){
		String song = "\nSix geese a-laying,";
		return song + fifthDay();
		}
		public static String seventhDay(){
		String song = "\nSeven swans a-swimming,";
		return song + sixthDay();
		}
		public static String eightDay(){
		String song = "\nEight maids a-milking,";
		return song + seventhDay(); 
		}
		public static String ninthDay(){
		String song = "\nNine ladies dancing,";
		return song + eightDay(); 
		}
		public static String tenthDay(){
		String song = "\nTen lords a-leaping,";
		return song + ninthDay(); 
		}
		public static String eleventhDay(){
		String song = "\nEleven pipers piping,";
		return song + tenthDay();
		}
		public static String twelvthDay(){
		String song = "\nTwelve drummers drumming,";
		return song + eleventhDay();
		}
	public static void main(String[]args){
		String[] arrayOfDays = {"first","second","third","fourth","fifth","sixth","seventh","eighth","ninth","tenth","eleventh","twelveth"};
		String[] arrayOfMethods = {firstDay(), secondDay(), thirdDay(), fourthDay(),fifthDay(), sixthDay(), seventhDay(), eightDay(), ninthDay(), tenthDay(), eleventhDay(), twelvthDay()};
     for (int daysCounter = 0; daysCounter<12; daysCounter++){
      System.out.printf("On the %s Day of christmas, \nmy true love sent to me\n\n", arrayOfDays[daysCounter]);
      System.out.println(arrayOfMethods[daysCounter]);
      System.out.println("_____________________________________________");
     }
	}
}
