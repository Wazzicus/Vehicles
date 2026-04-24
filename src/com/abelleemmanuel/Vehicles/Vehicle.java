package com.abelleemmanuel.Vehicles;

public abstract class Vehicle {
    protected String brand;
    protected String model;
    protected int currentSpeed;

    public Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.currentSpeed = 0 ;
    }


    public Vehicle(String brand, String model, int currentSpeed) {
        this.brand = brand;
        this.model = model;
        this.currentSpeed = currentSpeed;
    }



    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

    // Getters and Setters
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getCurrentSpeed() {
        return currentSpeed;
    }

    public void setCurrentSpeed(int currentSpeed) {
        this.currentSpeed = currentSpeed;
    }

    public void showAttributes() {
        System.out.println(brand + " " + model + " is currently moving at " + currentSpeed + "km/h.");
    }
}
