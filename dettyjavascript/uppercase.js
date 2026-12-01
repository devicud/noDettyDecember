const prompt = require("prompt-sync")();
function toUpperCase(name){
	covertedcase = "";
	lowercase = ['a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z']
   	uppercase = ['A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z']
    
    for (letter of name){
        	for (index = 0; index< lowercase.length; index++){
            		if (letter == lowercase[index]){
                		covertedcase += uppercase[index]
                		break
                		}
            		if (index == lowercase.length-1){      
                		covertedcase += letter;
                		}
                		}
                		}
    return covertedcase;
    }





name = prompt("Enter your name: ");
console.log(toUpperCase(name));
