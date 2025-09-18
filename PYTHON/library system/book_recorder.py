class Book:
    name = ''
    author = ''
    isbn = ''
    description = description
    is_borrowed = False

    def __init__(self, name, isbn,  author = "makaveli"):
        self.name = name
        self.author = author
        self.isbn = isbn

    def name(self):
        return self.name

    def check_book_availability(self):
        return self.is_borrowed

    def add_description(self, description):
        self.description = description
        return f"Description added..."

    def borrow_book(self):
        if not self.check_book_availability:
            self.is_borrowed = True
            return "Book has been borrowed"
        return "book unavailable"

    def __str__(self):
        return f"{self.name}\n {self.author}\n {self.isbn}\n {self.description}"

