function countNegatives(array) {
    let count = 0;
    for (let counter = 0; counter < array.length; counter++) {
        if (array[counter] < 0) {
            count++;
        }
    }
    return count;
}

let array = [4, -3, 4, -2, 3, -1];
console.log("The number of negative numbers is " + countNegatives(array));
