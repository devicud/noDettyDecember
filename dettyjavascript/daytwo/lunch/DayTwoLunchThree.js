const prompt = require("prompt-sync")();

let choice = 0;
let balance = 1000;
let depositAmount;
let withdrawalAmount;

while (choice !== 4) {
    console.log("\n===Welcome to ATM!===\n1. Deposit\n2. Withdraw\n3. Check Balance\n4. Exit\n");
    choice = Number(prompt("Choose an Option: "));

    switch (choice) {
        case 1:
            depositAmount = Number(prompt("\nHow much do you want to deposit: "));
            balance += depositAmount;
            console.log("\nDeposit successful!!");
            break;
        case 2:
            withdrawalAmount = Number(prompt("How much do you want to withdraw: "));
            if (withdrawalAmount <= balance) {
                balance -= withdrawalAmount;
                console.log("\nWithdrawal Successful!!");
            } else {
                console.log("\nInsufficient Balance");
            }
            break;
        case 3:
            console.log("Your balance is " + balance + " Naira");
            break;
        case 4:
            console.log("\nExiting Application...");
            break;
        default:
            console.log("\nInvalid input");
            break;
    }
}
