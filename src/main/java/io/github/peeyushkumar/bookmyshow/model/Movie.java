package io.github.peeyushkumar.bookmyshow.model;


import jakarta.persistence.*;

import java.util.List;

@Entity
public class Movie {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String releaseDate;

    @OneToMany(mappedBy = "movie")
    private List<Show> shows;

    protected Movie() {
    }

    public void setShows(List<Show> shows) {
        this.shows = shows;
    }

    public List<Show> getShows(){
        return shows;
    }

    public Movie (String title, String description, String releaseDate){
        this.description = description;
        this.title = title;
        this.releaseDate = releaseDate;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public Long getId() {
        return id;
    }
}
