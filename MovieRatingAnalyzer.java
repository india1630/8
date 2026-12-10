import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Movie {
    private String title;
    private String genre;
    private double rating;
    private int year;

    public Movie(String title, String genre, double rating, int year) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.year = year;
    }

    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public double getRating() { return rating; }
    public int getYear() { return year; }
}

public class MovieRatingAnalyzer {
    static List<Movie> movies = new ArrayList<>();

    public static void main(String[] args) {
        movies.add(new Movie("Inception", "Sci-Fi", 8.8, 2010));
        movies.add(new Movie("Interstellar", "Sci-Fi", 8.7, 2014));
        movies.add(new Movie("The Dark Knight", "Action", 9.0, 2008));
        movies.add(new Movie("Gladiator", "Action", 8.5, 2000));
        movies.add(new Movie("The Godfather", "Drama", 9.2, 1972));

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Online Movie Rating Analyzer ---");
            System.out.println("1. Add Movie");
            System.out.println("2. View All Movies");
            System.out.println("3. Sort Movies by Rating");
            System.out.println("4. Sort Movies by Year");
            System.out.println("5. Filter Movies by Genre");
            System.out.println("6. Highest-Rated Movie in Each Genre");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addMovie(sc);
                    break;
                case 2:
                    displayMovies(movies);
                    break;
                case 3:
                    sortByRating();
                    break;
                case 4:
                    sortByYear();
                    break;
                case 5:
                    filterByGenre(sc);
                    break;
                case 6:
                    highestRatedPerGenre();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);

        sc.close();
    }

    static void addMovie(Scanner sc) {
        System.out.print("Enter Title: ");
        String title = sc.nextLine().trim();
        System.out.print("Enter Genre: ");
        String genre = sc.nextLine().trim();
        System.out.print("Enter Rating (0.0 - 10.0): ");
        double rating = sc.nextDouble();
        System.out.print("Enter Release Year: ");
        int year = sc.nextInt();
        sc.nextLine();

        movies.add(new Movie(title, genre, rating, year));
        System.out.println("Movie added.");
    }

    static void sortByRating() {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(Comparator.comparingDouble(Movie::getRating).reversed());
        displayMovies(sorted);
    }

    static void sortByYear() {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(Comparator.comparingInt(Movie::getYear).reversed());
        displayMovies(sorted);
    }

    static void filterByGenre(Scanner sc) {
        System.out.print("Enter Genre: ");
        String genre = sc.nextLine().trim();
        List<Movie> filtered = new ArrayList<>();
        for (Movie m : movies) {
            if (m.getGenre().equalsIgnoreCase(genre)) {
                filtered.add(m);
            }
        }
        displayMovies(filtered);
    }

    static void highestRatedPerGenre() {
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }
        Map<String, Movie> bestByGenre = new HashMap<>();
        for (Movie m : movies) {
            String key = m.getGenre();
            if (!bestByGenre.containsKey(key) || m.getRating() > bestByGenre.get(key).getRating()) {
                bestByGenre.put(key, m);
            }
        }

        System.out.println("\nHighest-Rated Movie per Genre:");
        System.out.printf("%-12s %-20s %-8s %-6s%n", "Genre", "Title", "Rating", "Year");
        for (Movie m : bestByGenre.values()) {
            System.out.printf("%-12s %-20s %-8.1f %-6d%n",
                    m.getGenre(), m.getTitle(), m.getRating(), m.getYear());
        }
    }

    static void displayMovies(List<Movie> list) {
        if (list.isEmpty()) {
            System.out.println("No movies found.");
            return;
        }
        System.out.printf("%n%-20s %-12s %-8s %-6s%n", "Title", "Genre", "Rating", "Year");
        for (Movie m : list) {
            System.out.printf("%-20s %-12s %-8.1f %-6d%n",
                    m.getTitle(), m.getGenre(), m.getRating(), m.getYear());
        }
    }
}
