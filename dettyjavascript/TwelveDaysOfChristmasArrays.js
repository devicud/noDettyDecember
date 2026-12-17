arrayOfDays = ["first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelveth"];

arrayOfMethods = ["A partridge in a pear tree.", "Two turtle doves,", "Three French hens,", "Four calling birds,", "Five gold rings,", "Six geese a-laying,", "Seven swans a-swimming,", "Eight maids a-milking", "Nine ladies dancing,", "Ten lords a-leaping,", "Eleven pipers piping,", "Twelve drummers drumming,"];

for (daysCounter = 0; daysCounter < 12; daysCounter++) {
    console.log(`On the ${arrayOfDays[daysCounter]} Day of christmas, \nmy true love sent to me\n`);

    for (giftCounter = daysCounter; giftCounter >= 0; giftCounter--) {
        if (giftCounter == 0 && daysCounter > 0) {
            console.log("And ");
        }

        console.log(arrayOfMethods[giftCounter]);
    }

    console.log("_____________________________________________");
}

