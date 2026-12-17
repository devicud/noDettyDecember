function firstDay() {
    return "A partridge in a pear tree.";
}
function secondDay() {
    song = "\nTwo turtle doves,\nAnd ";
    return song + firstDay();
}
function thirdDay() {
    song = "\nThree French hens,";
    return song + secondDay();
}
function fourthDay() {
    song = "\nFour calling birds,";
    return song + thirdDay();
}
function fifthDay() {
    song = "\nFive gold rings,";
    return song + fourthDay();
}
function sixthDay() {
    song = "\nSix geese a-laying,";
    return song + fifthDay();
}
function seventhDay() {
    song = "\nSeven swans a-swimming,";
    return song + sixthDay();
}
function eightDay() {
    song = "\nEight maids a-milking,";
    return song + seventhDay();
}
function ninthDay() {
    song = "\nNine ladies dancing,";
    return song + eightDay();
}
function tenthDay() {
    song = "\nTen lords a-leaping,";
    return song + ninthDay();
}
function eleventhDay() {
    song = "\nEleven pipers piping,";
    return song + tenthDay();
}
function twelvthDay() {
    song = "\nTwelve drummers drumming,";
    return song + eleventhDay();
}
arrayOfDays = ["first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelveth"];
arrayOfMethods = [firstDay(), secondDay(), thirdDay(), fourthDay(), fifthDay(), sixthDay(), seventhDay(), eightDay(), ninthDay(), tenthDay(), eleventhDay(), twelvthDay()];

for (daysCounter = 0; daysCounter < 12; daysCounter++) {
    console.log(`On the ${arrayOfDays[daysCounter]} Day of christmas,\nmy true love sent to me\n`);
    console.log(arrayOfMethods[daysCounter]);
    console.log("_____________________________________________");
}
