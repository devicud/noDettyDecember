def even_index (list):
	new_array = [];
	for index in list:
		if index % 2 == 0:
			new_array.append(True)
		else:
			new_array.append(False)
	return new_array
			
list = [1,2,3,4,5,6,7,8]
print(even_index(list))
