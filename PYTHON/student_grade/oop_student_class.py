class Student:
    def __init__(self, name, age):
        self.name = name
        self.age = age

        @property
        def age(self):
            return self._age

        @age.setter
        def set_age(self, age):
            if age < 5:
                raise ValueError('Age must be at least 5')
            self._age =_age

    @property
    def name(self):
        return self._name

    @name.setter
    def name(self, value):
        self._name = value


s1 = Student('John', 7)
print(s1.age)
print(s1.name)