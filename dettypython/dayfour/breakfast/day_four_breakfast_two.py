sum = 0
for counter in range(1, 101):
    if counter % 5 == 0:
        sum += counter

print("The sum of all the numbers from 1-100 that are divisible by 5 is " ,sum)
