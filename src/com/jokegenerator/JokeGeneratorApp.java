/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jokegenerator;

import java.util.Random;
import java.util.Scanner;

public class JokeGeneratorApp {
    private Joke[] jokes;
    private final Random random;
    private final Scanner scanner;

    public JokeGeneratorApp() {
        random = new Random();
        scanner = new Scanner(System.in);
        initializeJokes();
    }

    private void initializeJokes() {
        jokes = new Joke[10];
        
        jokes[0] = new Joke("Why don't scientists trust atoms?", "Science");
        jokes[1] = new Joke("I told my wife she was drawing her eyebrows too high.", "Everyday");
        jokes[2] = new Joke("Why don't skeletons fight each other?", "Fantasy");
        jokes[3] = new Joke("What do you call a fake noodle?", "Food");
        jokes[4] = new Joke("Why did the scarecrow win an award?", "Farm");
        jokes[5] = new PunJoke("I'm reading a book on anti-gravity", "Pun", "It's impossible to put down!");
        jokes[6] = new PunJoke("I used to be a baker", "Pun", "But I couldn't make enough dough");
        jokes[7] = new PunJoke("I'm friends with 25 letters of the alphabet", "Pun", "I don't know Y");
        jokes[8] = new PunJoke("Why don't eggs tell jokes?", "Pun", "They'd crack each other up!");
        jokes[9] = new PunJoke("I told my computer I needed a break", "Pun", "Now it won't stop sending me vacation ads");
    }

    public Joke getRandomJoke() {
        int randomIndex = random.nextInt(jokes.length);
        return jokes[randomIndex];
    }

    public void displayAllJokes() {
        System.out.println("\n=== ALL JOKES REPORT ===");
        System.out.println("Total jokes: " + jokes.length);
        System.out.println("========================");
        
        for (int i = 0; i < jokes.length; i++) {
            System.out.println("\nJoke #" + (i + 1));
            System.out.println("Category: " + jokes[i].getCategory());
            jokes[i].tellJoke();
            System.out.println("------------------------");
        }
    }

    public void run() {
        try (scanner) {
            System.out.println("😄 WELCOME TO JOKE GENERATOR! 😄");
            System.out.println("When life gets tough, laughter helps!");
            
            boolean running = true;
            
            while (running) {
                System.out.println("\n=== MAIN MENU ===");
                System.out.println("1. Get a random joke");
                System.out.println("2. View all jokes");
                System.out.println("3. Exit");
                System.out.print("Choose an option (1-3): ");
                
                int choice = scanner.nextInt();
                scanner.nextLine();
                
                switch (choice) {
                    case 1 -> {
                        Joke randomJoke = getRandomJoke();
                        System.out.println("\n🎭 HERE'S A JOKE TO CHEER YOU UP! 🎭");
                        System.out.println("Category: " + randomJoke.getCategory());
                        randomJoke.tellJoke();
                    }
                        
                    case 2 -> displayAllJokes();
                        
                    case 3 -> {
                        System.out.println("Thanks for using Joke Generator! Hope you're feeling better! 😊");
                        running = false;
                    }
                        
                    default -> System.out.println("Invalid option! Please choose 1-3.");
                }
            }
        }
    }
}

