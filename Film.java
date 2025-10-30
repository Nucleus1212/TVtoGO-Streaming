/**
 * Name: Nucleus Shrestha
 * CSC 202-Project 2
 * Film.java
 * Date: 20 October 2025
 * <p>
 * This class represents a film.
 * <p>
 * Document Assistance(who and describe; if no assistance, declare that fact):
 * CodeHelp help me debug a problem in the constuctor.
 * - When I tried the code in the moodle, I kept getting released year as null.
 * I found that I had forgotten to set the released year in the constructor.
 */

import java.util.Arrays;
import java.util.Date;
import java.text.SimpleDateFormat;

public abstract class Film extends VideoItem {
    private static final String[] POSSIBLE_RATINGS = {"G", "NC-17", "PG", "PG-13", "R"};
    private static final String FIRST_RELEASE_YEAR = "1906";
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy");
    private static final String CURRENT_YEAR = dateFormat.format(new Date());
    private static final int NUM_DIGITS_IN_YEAR = 4;

    private String releaseYear;

    /**
     * Constructs a film object
     * @param title- the title of this film
     * @param releaseYear - the year this film was released
     * @param rating - this film's rating (i.e. G, R,...)
     * @param length - the length of this film in minutes
     * @param numDownloads - the number of times this film has been downloaded
     * @param ranking - the average ranking (1..10) of this film from the responses
     * @param numResponses - the number of responses ranking this film
     */
    public Film(String title, String releaseYear, String rating, int length, int numDownloads,
                double ranking, int numResponses) {
        super(title, rating, length, numDownloads, ranking, numResponses);

        setReleaseYear(releaseYear);
        setRating(rating);

    }

    @Override        // for setRating
    public void setRating(String rating) {
        boolean valid = false;
        for (String ratings : POSSIBLE_RATINGS) {
            if (ratings.equals(rating)) {
                valid = true;
            }
        }
        if (valid) {
            super.setRating(rating);
        } else {
            throw new IllegalArgumentException("Invalid rating: " + rating);
        }
    }


    /**
     * sets the year this film was released to the year received ("1906" and later)
     *
     * @param releaseYear - the year this film was released
     */
    public void setReleaseYear(String releaseYear) {
        if (releaseYear == null || !releaseYear.matches("[0-9]+") || releaseYear.length() != NUM_DIGITS_IN_YEAR ||
                releaseYear.compareTo(FIRST_RELEASE_YEAR) < 0 || releaseYear.compareTo(CURRENT_YEAR) > 0) {
            throw new IllegalArgumentException("Invalid release year: " + releaseYear);
        }
        this.releaseYear = releaseYear;
    }

    @Override        // for getItemDetails
    public String getItemDetails() {
        return releaseYear + "\n" + super.getItemDetails();
    }

    @Override       // for toString
    public String toString() {
        return getFullTitle();
    }


}
