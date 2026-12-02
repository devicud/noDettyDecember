def inLove (flowerOne,flowerTwo):
	if ((flowerOne %2 == 0 and flowerTwo % 2 !=0) or (flowerOne % 2 != 0 and flowerTwo%2 == 0)):
		return True;
	else:
		return False;

i = 31
j = 41
print(inLove(i,j))
