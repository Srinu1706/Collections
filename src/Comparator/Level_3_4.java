package Comparator;

import java.util.ArrayList;
import java.util.List;

class Movie{
    String tittle;
    int year;
    Double rating;

    public Movie(String tittle, int year, Double rating) {
        this.tittle = tittle;
        this.year = year;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "tittle='" + tittle + '\'' +
                ", year=" + year +
                ", rating=" + rating +
                '}';
    }
}
public class Level_3_4 {
    //Sort list of movies by IMDB rating, then year, then title
    public static void main(String[] args) {
        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("Inception", 2010, 8.8));
        movies.add(new Movie("Interstellar", 2014, 8.6));
        movies.add(new Movie("The Dark Knight", 2008, 9.0));
        movies.add(new Movie("Avatar", 2009, 7.9));
        movies.add(new Movie("Titanic", 1997, 7.8));
        movies.add(new Movie("The Godfather", 1972, 9.2));
        movies.add(new Movie("The Shawshank Redemption", 1994, 9.3));
        movies.add(new Movie("Gladiator", 2000, 8.5));
        movies.add(new Movie("The Matrix", 1999, 8.7));
        movies.add(new Movie("Joker", 2019, 8.4));
        movies.add(new Movie("Avengers: Endgame", 2019, 8.4));
        movies.add(new Movie("Forrest Gump", 1994, 8.8));
        System.out.println("Sort By -------->Rating");
        movies.sort((r1,r2)->Double.compare(r2.rating,r1.rating));
        for (Movie m:movies){
            System.out.println(m);
        }
        System.out.println("Sort By -------->Year");
        movies.sort((y1,y2)-> y2.year-y1.year);
        for (Movie m:movies){
            System.out.println(m);
        }
        System.out.println("Sort By -------->Alphabet");
        movies.sort((a1,a2)->a1.tittle.compareTo(a2.tittle));
        for (Movie m:movies){
            System.out.println(m);
        }
    }
}
