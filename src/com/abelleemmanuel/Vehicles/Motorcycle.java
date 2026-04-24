package com.abelleemmanuel.Vehicles;

public class Motorcycle extends Vehicle {

    public Motorcycle(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void accelerate() {
        currentSpeed += 20;
        System.out.println("The motorcycle accelerates. Speed: " + currentSpeed + " km/h.");
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("The motorcycle brakes to a halt.");
    }

    @Override
    public void gas() {
        System.out.println("Refilling the motorcycle's fuel tank.");
    }
}
