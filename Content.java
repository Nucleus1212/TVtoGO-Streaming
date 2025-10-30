/**
 * Name: Nucleus Shrestha
 * CSC 202--Project 2
 * Content.java
 * Date: 11 October 2025
 * <p>
 * Content.java implements a collection of VideoItems for on-line posting.
 * It provides methods to search for a video item given a phrase in its title and to
 * find the top-ranked item.
 * <p>
 * Document Assistance(who and describe; if no assistance, declare that fact):
 * No Assistance
 */

import java.util.ArrayList;

public class Content {

    private final String name; // the name of the content
    private final ArrayList<VideoItem> items; // the items

    /**
     * Creates a content object with the given name and list of items
     *
     * @param name-the  name of this content collection
     * @param items-the list of video items in this content collection
     */
    public Content(String name, ArrayList<VideoItem> items) {
        this.name = name;
        this.items = items;
    }

    /**
     * Returns a short string description of all video items in this content object
     *
     * @return a short string description of all video items in the Content object
     */
    public String toString() {
        String result = "";
        for (int i = 0; i < items.size(); i++) {
            result += items.get(i).toString() + "\n";
        }
        return result;
    }

    /**
     * Returns a list of the video items
     *
     * @return a list of the video items
     */
    public ArrayList<VideoItem> getItems() {
        return items;
    }

    /**
     * Returns the name of the collection of video items
     *
     * @return the name of the collection of video items
     */
    public String getName() {
        return name;
    }

    /**
     * searches for a video item with a title that contains the identified search
     * phrase
     *
     * @param searchPhrase - the phrase which is being searched for
     * @return the first video item with the searchPhrase in its title
     */
    // TODO findVideoItem
    public VideoItem findVideoItem(String searchPhrase) {
        if (searchPhrase == null) {
            return null;
        }
        String updatedPhrase = searchPhrase.toLowerCase();
        for (VideoItem items : items) {
            if (items != null && items.getTitle() != null) {
                if (items.getTitle().toLowerCase().contains(updatedPhrase)) {
                    return items;
                }
            }
        }
        return null;
    }

    /**
     * finds the video item with the highest rank
     *
     * @return the VideoItem with the highest rank or the first encountered if more
     *         than one item has the same highest rank
     */
    // TODO topRanked
    public VideoItem topRanked() {
        if (items.isEmpty()) {
            return null;
        }
        VideoItem bestItem = items.get(0);
        for (int i = 1; i < items.size(); i++) {
            VideoItem currentItem = items.get(i);
            if (currentItem.getRanking() > bestItem.getRanking()) {
                bestItem = currentItem;
            }
        }
        return bestItem;
    }

    /**
     * finds the video item with the most downloads
     *
     * @return the VideoItem with the most downloads or the first encountered if more
     *         than one item has the same greatest downloads
     */
    // TODO mostDownloads
    public VideoItem mostDownloads() {
        if (items.isEmpty()) {
            return null;
        }
        VideoItem highDownload = items.get(0);
        for (int i = 0; i < items.size(); i++) {
            VideoItem currentDownload = items.get(i);
            if (currentDownload.getNumDownloads() > highDownload.getNumDownloads()) {
                highDownload = currentDownload;
            }
        }
        return highDownload;
    }


}
