/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jokegenerator;

public class PunJoke extends Joke {
    private final String punchline;

    public PunJoke(String jokeText, String category, String punchline) {
        super(jokeText, category);
        this.punchline = punchline;
    }

    @Override
    public void tellJoke() {
        System.out.println(getJokeText());
        System.out.println("Punchline: " + punchline + " 😄");
    }
}
