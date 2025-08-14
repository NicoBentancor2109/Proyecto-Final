package com.videogames;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.VideoGame.Game;
import com.VideoGame.Genre;
import com.VideoGame.VideoGameList;

import org.junit.jupiter.api.Tag;

import static org.junit.jupiter.api.Assertions.*;

public class GameListTest {

    private VideoGameList gameList;

    @BeforeEach
    void setup() {
        gameList = new VideoGameList();
    }

    @Test
    @Tag("regression")
    void testAddGame() {
        Game game = new Game("Fifa", Genre.SPORTS, 9);
        gameList.addGame(game);
        assertEquals(6, gameList.getGames().size());
        assertTrue(gameList.getGames().contains(game));
    }

    @Test
    @Tag("regression")
    void testRemoveGame() {
        Game game = new Game("The Legend of Zelda", Genre.ADVENTURE, 10);
        gameList.removeGame(game);
        assertEquals(4, gameList.getGames().size());
        assertFalse(gameList.getGames().contains(game));
    }

    @Test
    @Tag("smoke")
    void testGetGames() {
        assertEquals(5, gameList.getGames().size());
         assertTrue(gameList.getGames().contains(new Game("Minecraft", Genre.SANDBOX, 9)));
        assertTrue(gameList.getGames().contains(new Game("The Legend of Zelda", Genre.ADVENTURE, 10)));
        assertTrue(gameList.getGames().contains(new Game("The Last of Us", Genre.ACTION, 10)));
        assertTrue(gameList.getGames().contains(new Game("Pacman", Genre.ARCADE, 8)));
        assertTrue(gameList.getGames().contains(new Game("Fifa", Genre.SPORTS, 9)));
    }
}