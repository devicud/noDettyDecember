array = ["owolabi", "victor", "kamdi", "chidubem", "paul", "mathew"]
word = input("Enter word: ")
for index in range(len(array)):
    if array[index] == word:
        print("The index of this word in the array is ",index))
        break
    if index == len(array) - 1:
        print(-1)
