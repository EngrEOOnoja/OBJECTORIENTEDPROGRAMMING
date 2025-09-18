class Student:
	#parameter constructor
	def --init--(self, pi):
	#initialization
	self.pi = pi
	
	#No parameter constructor.
	def --init--(self):
	#initialization
	self.pi = 3.142
	
	# argument with default parameter.
	def --init--(self, pi = 3.142):
	#initialization
	self.pi = pi

	def get_detail():
		print(f"this will display student details..{self.pi}")
		
		
		
student1 = Student()
student2 = Student(6)
student1.get_detail()



