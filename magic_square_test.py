

from unittest import TestCase

from magic_square import suming_rows_of_2Dlist

class TestShoppingFunctions(TestCase):

	def test_array1_equals_array2(self):
		result = suming_rows_of_2Dlist( [ [2,3,5], [4,9,1], [4, 2, 4] ])
		self.assertTrue(result,  [] )
		
	def test_list_is_valid(self):
		result = suming_rows_of_2Dlist( [ [2,3,5], [4,9,1], [4, 2, 4] ])
		self.assertEqual(result, True)
		
			