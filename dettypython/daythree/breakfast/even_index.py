def even_index (number_list):
	new_array = [];
	for number in number_list:
		if number % 2 == 0:
			new_array.append(True)
		else:
			new_array.append(False)
	return new_array
			
number_list = [1,2,3,4,5,6,7,8]
print(even_index(number_list))
