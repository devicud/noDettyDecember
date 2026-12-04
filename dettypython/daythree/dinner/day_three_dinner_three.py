array = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14]
reverse_index = 0
for index in range(len(array) - 1, len(array) // 2 - 1, -1):
    temporary_storage = array[reverse_index]
    array[reverse_index] = array[index]
    array[index] = temporary_storage
    reverse_index += 1

print(array)
