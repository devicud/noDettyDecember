const prompt = require("prompt-sync")();

let userInputs = [];
let count = 0;

while(true){
let user = prompt("Enter a number between 1 to 15: ");
if(user>=1 && user<=15){
	userInputs[count] = user;
	count++;
}
else if(user == 22){ break; }
else{ console.log("Invalid input"); }
}

for(let index = 0;index<userInputs.length;index++){
	let asterik = "";
	for(let asterisks = 1;asterisks<=userInputs[index];asterisks++){
	asterik += "*";
	}
	console.log(asterik);
}
