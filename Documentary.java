/**
 * Name: Nucleus Shrestha
 * CSC 202-Project 2
 * Documentary.java
 * Date: 21 October 2025
 * <p>
 * This class represents a documentary (ie a non-fiction film)
 * <p>
 * Document Assistance(who and describe; if no assistance, declare that fact):
 * No Assistance
 */

public class Documentary extends Film {
    private static final String[] POSSIBLE_SUBJECTS = {"Adventure", "Crime", "History", "Music", "Reality-TV", "Sport"};

    private String subject;


    /**
     * constructs a documentary with a title, subject, rating, length of the film in minutes,
     * number of downloads, ranking from responders, and the number of responders
     *
     * @param title        - the title of the documentary
     * @param releaseYear  - the year the documentary was released
     * @param subject      - the subject of the documentary (ie. Crime, History,....)
     * @param rating       - the documentary's rating (ie. R, PG,...)
     * @param length       - the length of the documentary in minutes
     * @param numDownloads - the number of downloads of this documentary
     * @param ranking      - the average ranking (1..10) of this documentary from the responses
     * @param numResponses - the number of responses ranking this documentary
     */
    public Documentary(String title, String releaseYear, String subject, String rating, int length,
                       int numDownloads, double ranking, int numResponses) {
        super(title, releaseYear, rating, length, numDownloads, ranking, numResponses);

        setSubject(subject);
    }


    /**
     * sets the subject of this documentary to the received subject
     *
     * @param subject - the subject of this documentary
     */
    public void setSubject(String subject) {
        boolean valid = false;
        for (String subjects : POSSIBLE_SUBJECTS) {
            if (subjects.equals(subject)) {
                valid = true;
            }
        }
        if (valid) {
            this.subject = subject;
        } else {
            throw new IllegalArgumentException("Invalid subject: " + subject);
        }
    }

    @Override      //  for getItemDetails
    public String getItemDetails() {
        return "\"" + getTitle() + "\"" + "\n" + subject + "\n" + super.getItemDetails();
    }


}
