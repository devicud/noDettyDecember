function removeDuplicateIn(array) {
    let array2 = new Array(array.length).fill(0);
    let counter = 0;
    for (let index = 0; index < array.length; index++) {
        for (let index2 = 0; index2 < array.length; index2++) {
            if (array[index] == array2[index2]) {
                break;
            }
            if (array[index] != array2[index2] && index2 == array.length - 1) {
                array2[counter] = array[index];
                counter++;
            }
        }
    }
    let newArray = [];
    for (let index = 0; index < counter; index++) {
        newArray[index] = array2[index];
    }
    return newArray;
}

let array = [2, 3, 3, 3, 3, 3, 4, 5, 6, 4, 4, 3, 2, 7];
console.log(removeDuplicateIn(array));
