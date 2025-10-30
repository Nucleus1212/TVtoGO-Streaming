/**
 * Name: Nucleus Shrestha
 * CSC 202-Project 2
 * Movie.java
 * Date: 20 October 2025
 * <p>
 * This class represents a movie (i.e. a fiction feature film)
 * <p>
 * Document Assistance(who and describe; if no assistance, declare that fact):
 * No Assistance
 */

import java.util.Arrays;

public class Movie extends Film {
    private static final String[] POSSIBLE_GENRES = {"Action & Adventure", "Animation", "Comedy", "Drama", "Fantasy", "Romantic Comedy", "Science-Fiction", "Thrillers"};
    private String genre;


    /**
     * Constructs a Movie object
     *
     * @param title        - the title of this movie
     * @param releaseYear  - the year this movie was released
     * @param genre        - the genre of this movie (Animation, Comedy, ...)
     * @param rating       - the rating of this movie (G, R, ...)
     * @param length       - the length of this movie in minutes
     * @param numDownloads - the number of times this movie has been downloaded
     * @param ranking      - the average ranking (1..10) of this movie from the responses
     * @param numResponses - the number of responses ranking this movie
     */
    public Movie(String title, String releaseYear, String genre, String rating, int length, int numDownloads,
                 double ranking, int numResponses) {
        super(title, releaseYear, rating, length, numDownloads, ranking, numResponses);

        this.genre = genre;
        setGenre(genre);

    }


    /**
     * sets the genre of this movie to the genre received
     *
     * @param genre - the genre for this movie (Animation, Comedy, ...)
     */
    public void setGenre(String genre) {
        boolean valid = false;
        for (String genres : POSSIBLE_GENRES) {
            if (genres.equals(genre)) {
                valid = true;
            }
        }
        if (valid) {
            this.genre = genre;
        } else {
            throw new IllegalArgumentException("Invalid genre: " + genre);
        }
    }

    @Override      // for getItemDetails
    public String getItemDetails() {
        return "\"" + getTitle() + "\"" + "\n" + genre + "\n" + super.getItemDetails();
    }


}

