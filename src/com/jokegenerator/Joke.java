/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.jokegenerator;

public class Joke {
    private final String jokeText;
    private final String category;

    public Joke(String jokeText, String category) {
        this.jokeText = jokeText;
        this.category = category;
    }

    public String getJokeText() {
        return jokeText;
    }

    public String getCategory() {
        return category;
    }

    public void tellJoke() {
        System.out.println(jokeText);
    }
}
