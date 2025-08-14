package com.VideoGame;

public class Game {
    private String name;
    private Genre genre;
    private int rating;

    public Game(String name, Genre genre, int rating) {
        setName(name);
        this.genre = genre;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    // equals() y hashCode() si estás usando contains() en listas
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Game)) return false;
        Game game = (Game) o;
        return rating == game.rating &&
               name.equals(game.name) &&
               genre == game.genre;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, genre, rating);
    }
}
