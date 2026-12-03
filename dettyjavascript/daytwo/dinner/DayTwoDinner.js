function secondLargest(array) {
    let largest = array[0];
    let secondLargest = array[1];
    for (let counter = 1; counter < array.length; counter++) {
        if (array[counter] > largest) {
            secondLargest = largest;
            largest = array[counter];
        }
    }

    for (let counter = 1; counter < array.length; counter++) {
        if (array[counter] == largest) {
            continue;
        } else if (array[counter] > secondLargest) {
            secondLargest = array[counter];
        }
    }

    return secondLargest;
}

function secondLargestMessage() {
    let array = [4, 3, 4, 2, 3, 1];
    let result = secondLargest(array);

    return "The second largest number is " + result;
}

console.log(secondLargestMessage());
