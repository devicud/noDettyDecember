sumFrequency = [];
for (index = 0; index< 13; index++){
    sumFrequency[index]=0;
}
for ( counter = 1; counter<=36000000; counter++){
	dieOne = Math.floor(Math.random()*6) +1
	dieTwo = Math.floor(Math.random()*6) +1
	sum = dieOne + dieTwo
	sumFrequency[sum]+=1
}
console.log(`sum\tFrequency`);
for (index = 2; index< 13; index++){
	console.log(`${index}\t${sumFrequency[index]}`);
}
