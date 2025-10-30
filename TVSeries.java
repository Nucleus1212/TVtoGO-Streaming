/**
 * Name: Nucleus Shrestha
 * CSC 202-Project 2
 * TVSeries.java
 * Date: 18 October 2025
 * <p>
 * This class represents a TV series with a title
 * and the number of episodes per season
 * <p>
 * Document Assistance(who and describe; if no assistance, declare that fact):
 * Learnt how to use trim() method to remove the whitespace from both ends of a string.
 * - https://www.w3schools.com/java/ref_string_trim.asp
 */
public class TVSeries {
    private String title;
    private int[] numEpisodesInSeason;

    /**
     * Constructs TV Series
     *
     * @param title               - the title of the Series
     * @param numEpisodesInSeason - the number of episodes in a series
     */
    public TVSeries(String title, int[] numEpisodesInSeason) {
        this.title = title;
        this.numEpisodesInSeason = numEpisodesInSeason;
    }

    /**
     * @return the title of the series
     */
    public String getTitle() {
        return title;
    }

    /**
     * @return the total number of seasons in the series
     */
    public int getNumSeasons() {
        return numEpisodesInSeason.length;
    }

    /**
     * Returns the number of episodes in a season
     *
     * @param seasonNum - the season number.
     * @return number of episodes in a season
     */
    public int getNumEpisodesInSeason(int seasonNum) {
        if (seasonNum <= 0 || seasonNum > numEpisodesInSeason.length) {
            throw new IllegalArgumentException("Invalid season number: " + seasonNum);
        }
        return numEpisodesInSeason[seasonNum - 1];
    }

    /**
     * Returns the description of the TV Series including the series title,
     * and number of episodes in each seasons
     *
     * @return the description of the TV Series
     */
    public String toString() {
        String result = "\"" + title + "\"" + " TV Series\n";
        for (int i = 0; i < numEpisodesInSeason.length; i++) {
            result += "    Season " + (i + 1) + " has " + numEpisodesInSeason[i] + " episodes.\n";
        }
        return result.trim();
    }

}
