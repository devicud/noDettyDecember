def remove_duplicate_in(array):
    array2 = []
    counter = 0
    for index in range(len(array)):
        for index2 in range(len(array)):
            if index2 < len(array2) and array[index] == array2[index2]:
                break
            if index2 == len(array) - 1:
                array2.append(array[index])
                counter += 1
    new_array = []
    for index in range(counter):
        new_array.append(array2[index])
    return new_array


array = [2, 3, 3, 3, 3, 3, 4, 5, 6, 4, 4, 3, 2, 7]
print(remove_duplicate_in(array))
