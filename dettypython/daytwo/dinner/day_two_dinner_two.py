def count_negatives(array):
    count = 0
    for counter in range(len(array)):
        if array[counter] < 0:
            count += 1
    return count


array = [4, -3, 4, -2, 3, -1]
print("The number of negative numbers is ",count_negatives(array))
