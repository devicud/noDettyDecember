const prompt = require("prompt-sync")();
function inLove (flowerOne,flowerTwo){
		if ((flowerOne %2 == 0 && flowerTwo % 2 !=0) || (flowerOne % 2 != 0 && flowerTwo%2 == 0)){
			return true;
		}
		else{
			return false;
		}
		
	}
	
flowerOne = prompt ("Enter Amount of Petals in Sarah's flower: ");
flowerTwo = prompt ("Enter Amount of Petals in Timmy's flower: ");
console.log (inLove(flowerOne,flowerTwo));
