package patterns;

import model.Movie;

public class MovieBuilder {
    private String title;
    private int duration;
    private String genre;

    public MovieBuilder setTitle(String title) {
        this.title = title;
        return this;
    }

    public MovieBuilder setDuration(int duration) {
        this.duration = duration;
        return this;
    }

    public MovieBuilder setGenre(String genre) {
        this.genre = genre;
        return this;
    }

    public Movie build() {
        return new Movie(title, duration, genre);
    }
}

