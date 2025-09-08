/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.jokegenerator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JokeGeneratorAppTest {
    private JokeGeneratorApp jokeApp;


    @Test
    void testGetRandomJokeNotNull() {
        Joke joke = jokeApp.getRandomJoke();
        assertNotNull(joke, "Random joke should not be null");
    }

    @Test
    void testGetRandomJokeHasText() {
        Joke joke = jokeApp.getRandomJoke();
        assertNotNull(joke.getJokeText(), "Joke should have text");
        assertFalse(joke.getJokeText().isEmpty(), "Joke text should not be empty");
    }

    @Test
    void testGetRandomJokeHasCategory() {
        Joke joke = jokeApp.getRandomJoke();
        assertNotNull(joke.getCategory(), "Joke should have a category");
        assertFalse(joke.getCategory().isEmpty(), "Joke category should not be empty");
    }

    @Test
    void testPunJokeInheritance() {
        PunJoke punJoke = new PunJoke("Test joke", "Test category", "Test punchline");
        assertTrue(punJoke instanceof Joke, "PunJoke should inherit from Joke");
        assertEquals("Test joke", punJoke.getJokeText());
        assertEquals("Test category", punJoke.getCategory());
    }

    @Test
    void testJokeConstructor() {
        Joke joke = new Joke("Why did the chicken cross the road?", "Classic");
        assertEquals("Why did the chicken cross the road?", joke.getJokeText());
        assertEquals("Classic", joke.getCategory());
    }
}
