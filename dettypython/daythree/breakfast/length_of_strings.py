def length_of_strings(word_list):
	new_word_list = []
	for word in word_list:
		length = len(word)
		if length>0:
			new_word_list.append(length)
	return new_word_list

word_list = ["apple","","banana","korede"]
print(length_of_strings(word_list))
