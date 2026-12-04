array = [0, 1]
sum = 0

while sum < 100:
    print(sum)
    first_number = sum
    sum = array[0] + array[1]
    second_number = sum

    array[0] = first_number
    array[1] = second_number
