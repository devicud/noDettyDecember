let sentence = prompt("Enter sentence: ");
let array = [];
let counter = 1;
for (let index = 0; index < sentence.length; index++) {
    array[index] = sentence.charAt(index);
    if (sentence.charAt(index) == ' ' && sentence.charAt(index + 1) == ' ') {
        continue;
    }
    if (sentence.charAt(index) == ' ') {
        counter++;
    }
}
let newArray = [];
let word = "";
counter = 0;
let indexOfNewArray = 0;
for (let string = 0; string < array.length; string++) {
    word = "";
    for (let index = counter; index < array.length; index++) {
        if (array[counter] == ' ') {
            counter++;
            break;
        }
        word += array[index];
        counter++;
    }
    if (word != "") {
        newArray[indexOfNewArray] = word;
        indexOfNewArray++;
    }
}
counter = 0;
for (let index of newArray) {
    if (index.length > 5) {
        counter++;
    }
}
console.log("There are " + counter + " words greater then five letters in this sentence");
