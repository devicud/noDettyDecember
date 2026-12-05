function sortArray(array) {
    for (let index = 0; index < array.length; index++) {
        for (let innerIndex = 0; innerIndex < array.length - index - 1; innerIndex++) {
            if (array[innerIndex] > array[innerIndex + 1]) {
                array[innerIndex] = array[innerIndex] + array[innerIndex + 1];
                array[innerIndex + 1] = array[innerIndex] - array[innerIndex + 1];
                array[innerIndex] = array[innerIndex] - array[innerIndex + 1];
            }
        }
    }
    return array;
}

function mergeArray(firstArray, secondArray) {
    firstArray = sortArray(firstArray);
    secondArray = sortArray(secondArray);
    let newArray = [];
    let newArrayIndex = 0;
    for (let index = 0; index < firstArray.length; index++) {
        newArray[newArrayIndex] = firstArray[index];
        newArrayIndex++;
    }
    for (let index = 0; index < secondArray.length; index++) {
        newArray[newArrayIndex] = secondArray[index];
        newArrayIndex++;
    }
    newArray = sortArray(newArray);

    return newArray;
}

let array = [1, 3, 5, 4, 2];
let array2 = [4, 5, 2, 6, 7, 3];
console.log(mergeArray(array, array2));
