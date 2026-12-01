import java.util.Scanner;

class Movie {
    private String movieTitle;
    private String director;
    private double rating;

    public Movie() {
        this.movieTitle = "";
        this.director = "";
        this.rating = 0.0;
    }

    public Movie(String movieTitle, String director, double rating) {
        this.movieTitle = movieTitle;
        this.director = director;
        this.rating = rating;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void updateRating(double newRating) {
        this.rating = newRating;
    }

    public boolean isRecommended() {
        return rating >= 7.5;
    }
}

public class Problem3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter number of movies: ");
        int n = s.nextInt();
        s.nextLine();

        Movie[] movies = new Movie[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter movie title: ");
            String title = s.nextLine();
            System.out.print("Enter director: ");
            String director = s.nextLine();
            System.out.print("Enter rating: ");
            double rating = s.nextDouble();
            s.nextLine();
            movies[i] = new Movie(title, director, rating);
        }

        if (n > 0) {
            System.out.print("Enter new rating for movie 1: ");
            double newRating = s.nextDouble();
            movies[0].updateRating(newRating);
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Title: " + movies[i].getMovieTitle() +
                    ", Director: " + movies[i].getDirector() +
                    ", Rating: " + movies[i].getRating() +
                    ", Recommended: " + movies[i].isRecommended());
        }
    }
}
