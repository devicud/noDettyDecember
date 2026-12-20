import random
sum_frequency = [];
for filler in range(13):
	sum_frequency.append(0)
for counter in range(36000000):
	dice_one = random.randint(1,6)
	dice_two = random.randint(1,6)
	sum = dice_one + dice_two
	sum_frequency[sum]+=1
print("Sum\tFrequency")
for index in range(2,13):
	print(f"{index}\t{sum_frequency[index]}")
