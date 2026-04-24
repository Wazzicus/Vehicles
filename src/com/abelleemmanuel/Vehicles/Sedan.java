package com.abelleemmanuel.Vehicles;

public class Sedan extends Vehicle implements Automobile {

    public Sedan(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void accelerate() {
        currentSpeed += 10;
        System.out.println("The sedan accelerates smoothly. Speed: " + currentSpeed + " km/h.");
    }

    // Overloading accelerate()
    public void accelerate(int increment) {
        currentSpeed += increment;
        System.out.println("The sedan accelerates by " + increment + " km/h. New speed: " + currentSpeed + " km/h.");
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("The Sedan stops.");
    }

    @Override
    public void gas() {
        System.out.println("Refueling the sedan with unleaded petrol.");
    }

    // Implementing Automobile methods
    @Override
    public int getNumberOfDoors() {
        return 4;
    }

    @Override
    public String getFuelType() {
        return "Unleaded Petrol";
    }

    @Override
    public void playRadio() {
        System.out.println("The sedan's radio is playing soft jazz.");
    }
}
