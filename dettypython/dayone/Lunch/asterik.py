users_input = []
count=0
while(True):
	number = int(input("Enter a number: "))
	if(number>=1 and number<=15):
		users_input += [number]
		count+=1
	elif number == 22:
		break
	else: print("Invalid input")

for index in range(count):
	for star in range(users_input[index]):
		print("*", end = " ")
	print()
