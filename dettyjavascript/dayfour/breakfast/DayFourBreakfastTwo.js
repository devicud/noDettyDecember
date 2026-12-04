let sum = 0;
for (let counter = 1; counter <= 100; counter++) {
    if (counter % 5 == 0) {
        sum += counter;
    }
}
console.log("The sum of all the numbers from 1-100 that are divisible by 5 is " + sum);
