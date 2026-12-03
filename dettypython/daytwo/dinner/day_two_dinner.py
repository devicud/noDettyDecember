def second_largest(array):
    largest = array[0]
    second_largest = array[1]
    for counter in range(1, len(array)):
        if array[counter] > largest:
            second_largest = largest
            largest = array[counter]

    for counter in range(1, len(array)):
        if array[counter] == largest:
            continue
        elif array[counter] > second_largest:
            second_largest = array[counter]

    return second_largest


def second_largest_two():
    array = [4, 3, 4, 2, 3, 1]
    result = second_largest(array)

    return "The second largest number is ",result


print(second_largest_two())
