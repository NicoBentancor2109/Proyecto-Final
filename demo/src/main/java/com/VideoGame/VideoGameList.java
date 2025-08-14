package com.VideoGame;

import java.util.ArrayList;
import java.util.List;


public class VideoGameList {
    private List<Game> games;

    public VideoGameList() {
        games = new ArrayList<>();
        initializeGames();
    }

    private void initializeGames() {
        games.add(new Game("The Legend of Zelda", Genre.ADVENTURE, 10));
        games.add(new Game("Minecraft", Genre.SANDBOX, 9));
        games.add(new Game("The Last of Us", Genre.ACTION, 10));
        games.add(new Game("Pacman", Genre.ARCADE, 8));
        games.add(new Game("Fifa", Genre.SPORTS, 9));
    }

    public List<Game> getGames() {
        return games;
    }

    public void displayGames() {
        for (Game game : games) {
            System.out.println(game.getName() + " - Genre: " + game.getGenre() + " - Rating: " + game.getRating());
        }
    }

    public void addGame(Game game) {
        games.add(game);
    }

    public void removeGame(Game game) {
        games.remove(game);
    }
}
