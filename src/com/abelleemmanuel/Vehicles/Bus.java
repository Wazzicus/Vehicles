package com.abelleemmanuel.Vehicles;

public class Bus extends Vehicle {

    public Bus(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void accelerate() {
        currentSpeed += 5;
        System.out.println("The bus accelerates. Speed: " + currentSpeed + " km/h.");
    }

    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println("The bus' current speed is" + currentSpeed);
    }

    @Override
    public void gas() {
        System.out.println("Filling the bus with fuel.");
    }
}
