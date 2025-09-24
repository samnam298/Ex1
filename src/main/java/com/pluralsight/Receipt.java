package com.pluralsight;

public class Receipt {
    public static void main(String[] args) {
        // Declare AND initialize variables
        String itemName = "Apples";
        double itemPrice = 2.37;   // price per item
        int quantity = 3;

        // Calculate total cost
        double totalPrice = itemPrice * quantity;

        // Print receipt in full sentence
        System.out.println("You bought " + quantity + " " + itemName +
                " for $" + totalPrice);
    }
}
