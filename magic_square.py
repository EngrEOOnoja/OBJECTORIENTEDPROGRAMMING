def suming_rows_of_2Dlist(digit):
	list = []
	list2 = []
	sum =  0
	sum1 = 0
	size = len(digit)
	for index in range(size):
		for count in range(size):
			sum1 += digit[index][count]
			sum += digit[count][index]
	print(sum1)
	print(sum)
	list.append(sum1)
	list2.append(sum)
					
	return list == list2
	
digit =  [ [2,1,5], [4,9,1], [4, 2, 4] ]
result = suming_rows_of_2Dlist(digit)
print(result)
