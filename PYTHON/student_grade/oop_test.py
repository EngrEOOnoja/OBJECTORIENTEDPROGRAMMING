import unittest
from oop_student_class import Student

class TestStudent(unittest.TestCase):
    def setUp(self):
        self.student = Student(name= "John", age= 18)  # add assertion here

    def test_something(self):
        self.assertEqual(self.student.name, "John")
        self.assertEqual(self.student.age, 18)


if __name__ == '__main__':
    unittest.main()
