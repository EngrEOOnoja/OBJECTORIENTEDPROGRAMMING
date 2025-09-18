from datetime import datetime

class Movie:
    def __init__(self, title, rating, producer, year_of_release, type_of_movie=None):
        self.title = title
        self.rating = rating
        self.producer = producer
        self.year_of_release = year_of_release
        self.type_of_movie = type_of_movie or ""
        self.timestamp = datetime.now()

    @property
    def rating(self):
        return self._rating

    @rating.setter
    def rating(self, value):
        if value < 1 or value > 5:
            raise ValueError("Rating must be between 1 and 5")
        self._rating = value

    def time_movie(self):
        return f"{self.title} added at {self.timestamp.strftime('%Y-%m-%d %H:%M:%S')}"

    def rating_movie(self):
        return f"{self.title} rated {self.rating}"