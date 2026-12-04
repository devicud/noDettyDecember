let array = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14];
let reverseIndex = 0;
for (let index = array.length - 1; index >= Math.floor(array.length / 2); index--) {
    let temporaryStorage = array[reverseIndex];
    array[reverseIndex] = array[index];
    array[index] = temporaryStorage;
    reverseIndex++;
}

console.log(array);
