def sort_array(array):
    for index in range(len(array)):
        for inner_index in range(len(array) - index - 1):
            if array[inner_index] > array[inner_index + 1]:
                array[inner_index] = array[inner_index] + array[inner_index + 1]
                array[inner_index + 1] = array[inner_index] - array[inner_index + 1]
                array[inner_index] = array[inner_index] - array[inner_index + 1]
    return array


def merge_array(first_array, second_array):
    first_array = sort_array(first_array)
    second_array = sort_array(second_array)
    new_array = []
    for index in range(len(first_array)):
        new_array.append(first_array[index])
    for index in range(len(second_array)):
        new_array.append(second_array[index])
    new_array = sort_array(new_array)

    return new_array


array = [1, 3, 5, 4, 2]
array2 = [4, 5, 2, 6, 7, 3]
print(merge_array(array, array2))
