/**
 * Name: Nucleus Shrestha
 * CSC 202-Project 2
 * Episode.java
 * Date: 19 October 2025
 * <p>
 * This class represents a one episode of a TV series with
 * the series, the episode number, and the season number of this episode.
 * <p>
 * Document Assistance(who and describe; if no assistance, declare that fact):
 * Code Help me find a bug in my code for setRating(String rating) method.
 * - In the method, I was comparing the String variable ratings with the ratings itself
 *   inside the for each loop, because of this the boolean valid was always true
 *   leading to fail the test code in moodle.
 */

import java.util.Arrays;

public class Episode extends VideoItem {

    private static final String[] POSSIBLE_RATINGS = {"TV-14", "TV-G", "TV-MA", "TV-PG", "TV-R"};
    private TVSeries series;
    private int episodeNumber;
    private int seasonNumber;

    /**
     * Constructs an Episode Object
     *
     * @param series        - the TVSeries this episode belongs to
     * @param rating        - the rating (R, TV-13, etc.) of this episode
     * @param length        - the length of this episode in minutes
     * @param seasonNumber  - the season number this episode is part of
     * @param episodeNumber - the number of this episode within the season
     * @param title         - the title of the episode
     * @param numDownloads  - the number of times this episode has been downloaded
     * @param ranking       - the average rank of the episode 0-10 from the responses
     * @param numResponse   - the number of responses ranking this episode
     */
    public Episode(TVSeries series, String rating, int length, int seasonNumber, int episodeNumber, String title, int numDownloads,
                   double ranking, int numResponse) {
        super(title, rating, length, numDownloads, ranking, numResponse);

        this.series = series;
        this.episodeNumber = episodeNumber;
        this.seasonNumber = seasonNumber;

        if (seasonNumber <= 0 || seasonNumber > series.getNumSeasons()) {
            throw new IllegalArgumentException("Invalid season number: " + seasonNumber);
        }

        if (episodeNumber <= 0 || episodeNumber > series.getNumEpisodesInSeason(seasonNumber)) {
            throw new IllegalArgumentException("Invalid episode number: " + episodeNumber);
        }
    }

    /**
     * Returns the episode number within the season
     *
     * @return the episode number
     */
    public int getEpisodeNum() {
        return episodeNumber;
    }

    /**
     * Returns the TVSeries this episode belongs to
     *
     * @return the series of this episode
     */
    public TVSeries getSeries() {
        return series;
    }

    /**
     * Returns the season number of this episode
     *
     * @return the season number
     */
    public int getSeason() {
        return seasonNumber;
    }

    /**
     * Returns the number of episodes remaining in this season
     *
     * @return the number of episodes remaining
     */
    public int getNumEpisodesLeftThisSeason() {
        return series.getNumEpisodesInSeason(seasonNumber) - episodeNumber;
    }

    /**
     * Returns a string description of the episode, including its
     * series title, season number, and episode number
     *
     * @return formatted episode string
     */
    public String toString() {
        return "\"" + series.getTitle() + "\"" + " Season " + seasonNumber +
                ", Episode " + episodeNumber;
    }


    @Override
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

    @Override
    public String getFullTitle() {
        return toString() + ", " +  super.getFullTitle();
    }

    @Override
    public String getItemDetails() {
        String text = "\"" + series.getTitle() + "\"\n";
        text += "Season " + seasonNumber + ", Episode " + episodeNumber + "\n";
        text += "\"" + getTitle() + "\"\n";
        return text + super.getItemDetails();
    }

    @Override
    public String download() {
        super.download();
        int leftEpisodes = getNumEpisodesLeftThisSeason();
        if(leftEpisodes == 0) {
            return  "No episodes left in this season.";
        } else if(leftEpisodes == 1) {
            return "1 episode left in this season.";
        } else {
            return leftEpisodes + " episodes left in this season.";
        }
    }
}
