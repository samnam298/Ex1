package com.pluralsight;

public class VariableApp {
    public static void main(String[] args) {
        // -------- STEP 1 --------
        String favoriteColor = "pink";
        int startYear = 2024;
        char middleInitial = 'H';
        boolean hasPets = false;
        String message = "I love cake";

        System.out.println("My favorite color is: " + favoriteColor);
        System.out.println("I started this class in: " + startYear);
        System.out.println("My middle initial is: " + middleInitial);
        System.out.println("Do I have pets? " + hasPets);
        System.out.println("Here’s a message: " + message);

        System.out.println("--------------------------------");

        // -------- STEP 2 --------
        int daysInWeek = 7;
        double coffeePrice = 4.99;
        char favoriteLetter = 'S';
        boolean isRaining = false;

        System.out.println("There are " + daysInWeek + " days in a week.");
        System.out.println("The price of coffee is $" + coffeePrice);
        System.out.println("My favorite letter is " + favoriteLetter + ".");
        System.out.println("Is it raining today? " + isRaining);
    }
}
