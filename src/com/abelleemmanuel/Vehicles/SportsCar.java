package com.abelleemmanuel.Vehicles;

public class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void accelerate() {
        currentSpeed += 50;
        System.out.println("The sports car roars and accelerates! Speed: " + currentSpeed + " km/h.");
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("The sports car has stopped.");
    }

    @Override
    public void gas() {
        System.out.println("Refueling the sports car with racing  fuel.");
    }

    // Implementing Automobile methods
    @Override
    public int getNumberOfDoors() {
        return 2;
    }

    @Override
    public String getFuelType() {
        return "Racing Fuel";
    }

    @Override
    public void playRadio() {
        System.out.println("The sports car's radio is playing rock music.");
    }
}
