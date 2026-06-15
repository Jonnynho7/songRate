package br.com.jhonnynho.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import br.com.jhonnynho.models.Music;
import br.com.jhonnynho.service.response.LastFmResponse;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Requests {
    private static final String BASE_URL = "http://ws.audioscrobbler.com/2.0/";
    private static final String API_KEY = System.getenv("LASTFM_API_KEY");
    Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    private static record LastFmResponse(TrackContainer track){}
    private static record TrackContainer(String name, ArtistContainer artist){}
    private static record ArtistContainer(String name){}

        public Music searches(String songTitle, String artistName){

            try {

                String url = String.format("%s?method=track.getInfo&api_key=%s&artist=%s&track=%s&format=json",
                        BASE_URL, API_KEY, artistName.replace(" ", "+"), songTitle.replace(" ", "+"));

                HttpClient client = HttpClient.newHttpClient();

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());


                String jsonResponse = response.body();
                LastFmResponse apiData = gson.fromJson(jsonResponse, LastFmResponse.class);

                if (apiData != null && apiData.track != null){

                   String officialName = apiData.track.name();
                   String officialArtist = apiData.track.artist.name();

                    return new Music(officialName, officialArtist);
                }
                return null;

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }



}
