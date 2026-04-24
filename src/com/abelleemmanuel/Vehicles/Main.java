package com.abelleemmanuel.Vehicles;

public class Main {
    static void main() {
        System.out.println("--- Start of Program ---");

        //  Create instance of class Sedan
        System.out.println("\n--- Sedan ---");
        Sedan mySedan = new Sedan("Toyota", "Corolla");

        // Demonstrate method overriding
        System.out.println("\n Method Overriding (accelerate()):");
        mySedan.accelerate();

        // Demonstrate method overloading
        System.out.println("\n Method Overloading (accelerate(int)):");
        mySedan.accelerate(25);

        System.out.println("\n--- End of Program ---");
    }
}
