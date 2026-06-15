package br.com.jhonnynho.models;

import java.util.ArrayList;
import java.util.List;

public class Music {
    private String songTitle;
    private String artistName;
    private List<Rating> ratings;

    public Music(String songTitle, String artistName) {
        this.songTitle = songTitle;
        this.artistName = artistName;
        this.ratings = new ArrayList<>();

    }

    public void addRating(Rating newRating){
        this.ratings.add(newRating);
    }

    public String getSongTitle() {
        return songTitle;
    }

    public String getArtistName() {
        return artistName;
    }

    public List<Rating> getRatings() {
        return ratings;
    }

}
