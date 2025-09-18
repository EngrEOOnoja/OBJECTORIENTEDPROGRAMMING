from datetime import datetime

from movie_list import Movie

class MovieCollection:
    def __init__(self):
        self.movies = []

    def add_movie(self, movie):
        if isinstance(movie, Movie):
            self.movies.append(movie)
        else:
            raise TypeError("Only Movie objects can be added.")

    def get_movies_with_time(self):
        return [movie.time_movie() for movie in self.movies]

    def get_movie_ratings(self):
        return [movie.rating_movie() for movie in self.movies]

    def average_rating(self):
        if not self.movies:
            return 0
        total = sum(movie.rating for movie in self.movies)
        return total / len(self.movies)
