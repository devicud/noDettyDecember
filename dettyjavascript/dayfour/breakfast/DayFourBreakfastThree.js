let array = ["owolabi", "victor", "kamdi", "chidubem", "paul", "mathew"];
let word = prompt("Enter word: ");
for (let index = 0; index < array.length; index++) {
    if (array[index] === word) {
        console.log("The index of this word in the array is " + index);
        break;
    }
    if (index === array.length - 1) {
        console.log(-1);
    }
}
