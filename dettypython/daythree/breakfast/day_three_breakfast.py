def string_split(sentence):
    array = []
    counter = 1
    for index in range(len(sentence)):
        array.append(sentence[index])
        if sentence[index] == ' ' and sentence[index + 1] == ' ':
            continue
        if sentence[index] == ' ':
            counter += 1
    new_array = []
    word = ""
    counter = 0
    for string in range(len(array)):
        word = ""
        for index in range(counter, len(array)):
            if array[counter] == ' ':
                counter += 1
                break
            word += array[index]
            counter += 1
        if word != "":
            new_array.append(word)
    return new_array


sentence = input("Enter sentence: ")
print(string_split(sentence))
