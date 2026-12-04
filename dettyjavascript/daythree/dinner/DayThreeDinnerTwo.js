let array = [0, 1];
let sum = 0;

while (sum < 100) {
    console.log(sum);
    let firstNumber = sum;
    sum = array[0] + array[1];
    let secondNumber = sum;

    array[0] = firstNumber;
    array[1] = secondNumber;
}
