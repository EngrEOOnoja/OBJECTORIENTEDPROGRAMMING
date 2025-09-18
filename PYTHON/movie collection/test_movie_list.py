from movie_list import Movie
from movie_collection import MovieCollection

def main():
    collection = MovieCollection()

    while True:
        print("\nSelect an option:")
        print("1. Add Movie")
        print("2. Give Movie Ratings 1 - 5")
        print("3. Show Movies with Timestamp and Rating")
        print("4. Enter movie to title to get the average rating")
        print("5. Exit")

        choice_input = input("Enter your choice (1–5): ")

        if not choice_input.isdigit():
            print(" Input must be a number between 1 and 5.")
            continue

        choice = int(choice_input)

        if choice == 1:
            title = input("Enter movie title: ")

            rating_input = input("Enter movie rating (1–5): ")
            if not rating_input.isdigit():
                print(" Rating must be a number between 1 and 5.")
                continue
            rating = int(rating_input)
            if rating < 1 or rating > 5:
                print(" Rating must be between 1 and 5.")
                continue

            producer = input("Enter producer name: ")

            year_input = input("Enter year of release (2000–2025): ")
            if not year_input.isdigit():
                print(" Year must be a number between 2000 and 2025.")
                continue
            year = int(year_input)
            if year < 2000 or year > 2025:
                print(" Year must be between 2000 and 2025.")
                continue

            type_of_movie = input("Enter type of movie (optional): ") or None

            movie = Movie(title, rating, producer, year, type_of_movie)
            collection.add_movie(movie)
            print(f" Movie '{title}' added successfully.")

        elif choice == 2:
            print("\n Movie Ratings (1 - 5):")
            for info in collection.get_movie_ratings():
                print(info)

        elif choice == 3:
            print("\n️ Movies with Timestamp and Rating:")
            movies_with_time = collection.get_movies_with_time()
            ratings = collection.get_movie_ratings()

            for time_info, rating_info in zip(movies_with_time, ratings):
                print(f"{time_info} | {rating_info}")

        elif choice == 4:
            target_title = input("Enter the movie title to calculate its average rating: ").strip()
            matched_movies = [m for m in collection.movies if m.title.lower() == target_title.lower()]

            if not matched_movies:
                print(f" No movies found with the title '{target_title}'.")
            else:
                total_rating = sum(m.rating for m in matched_movies)
                count = len(matched_movies)
                average = total_rating / count
                print(f" Average rating for '{target_title}': {average:.2f} based on {count} entries.")

        elif choice == 5:
            print(" Exiting program. Goodbye!")
            break

        else:
            print(" Invalid choice. Please enter a number between 1 and 5.")

if __name__ == "__main__":
    main()
