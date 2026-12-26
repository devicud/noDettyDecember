const prompt = require("prompt-sync")();
days = prompt("Enter Number of days (1-12): ")
while (days>12||days<1||isNaN(days)){
	    console.log("Invalid Input");
        days = prompt("Enter Number of days (1-12): ")
	  }
	  console.log();
arrayOfDays = ["first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelveth"];

arrayOfMethods = ["Fufu with egusi.", "Two gizdodo,", "Three party jollof,", "Four peppered turkey,","Five meat pies,", "Six plates of fried rice,", "Seven portions of moi moi,", "Eight pieces of suya", "Nine pieces of akara,", "Ten puff-puffs,", "Eleven portions of Ofada rice,", "Twelve pieces of grilled chicken,"];

for (daysCounter = days-1; daysCounter >= 0; daysCounter--) {
    console.log(`On the ${arrayOfDays[daysCounter]} Day of christmas, \nmy true love sent to me\n`);
    
    for (giftCounter = daysCounter; giftCounter >= 0; giftCounter--) {
        result = ""
        if (giftCounter == 0 && daysCounter > 0) {
            result+="And ";
        }

        result += `${arrayOfMethods[giftCounter]}`;
        console.log(result);
    }
    
    console.log("_____________________________________________");
}

