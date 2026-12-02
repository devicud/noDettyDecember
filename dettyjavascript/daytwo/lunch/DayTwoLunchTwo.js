const prompt = require("prompt-sync")();
let fixedNumber = 79;
let guess = Number(prompt("Guess a number: "))

while (guess !== fixedNumber) {
  if (guess > fixedNumber) {
    console.log("Too high");
  } else if (guess < fixedNumber) {
    console.log("Too low");
  } 
   let guess = Number(prompt("Guess a number: "))
}
console.log("Correct! You guessed it");


