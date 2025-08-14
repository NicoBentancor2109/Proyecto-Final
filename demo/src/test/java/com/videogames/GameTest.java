package com.videogames;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import com.VideoGame.Game;
import com.VideoGame.Genre;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;

public class GameTest {
    private Game game;

    // Datos para pruebas parametrizadas
    static Stream<Object[]> data() {
        return Stream.of(
            new Object[]{"Minecraft", Genre.SANDBOX, 9},
        new Object[]{"The Legend of Zelda", Genre.ADVENTURE, 10},
        new Object[]{"The Last of Us", Genre.ACTION, 10},
        new Object[]{"Pacman", Genre.ARCADE, 8},
        new Object[]{"Fifa", Genre.SPORTS, 9}
        );
    }

    // Test parametrizado para la creación de juegos
    @ParameterizedTest
    @MethodSource("data")
    @Tag("regression") 
    public void testGameCreation(String name, Genre genre, int rating) {
        game = new Game(name, genre, rating);
        assertEquals(name, game.getName());
        assertEquals(genre, game.getGenre());
        assertEquals(rating, game.getRating());
    }

    // Test para crear un juego con nombre vacío
    @Test
    @Tag("smoke") 
    public void testGameCreationWithEmptyName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            game = new Game("", Genre.ACTION, 5);
        });
        assertEquals("Name cannot be null or empty", exception.getMessage());
    }

    // Test para crear un juego con nombre nulo
    @Test
    @Tag("smoke") 
    public void testGameCreationWithNullName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            game = new Game(null, Genre.ACTION, 5);
        });
        assertEquals("Name cannot be null or empty", exception.getMessage());
    }

    // Test para rating negativo (permite negativos
    @Test
    @Tag("edge-case")
    public void testGameCreationWithNegativeRating() {
        game = new Game("Negative Game", Genre.ACTION, -5);
        assertEquals(-5, game.getRating());

    }
}    
    