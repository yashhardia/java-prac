//Exercise 6: Fuel Tank
//
//Create a class named Car.
//
//Fields
//brand
//model
//fuelLevel
//fuelCapacity
//mileage (km per litre)
//Create
//Getters and setters.
//        Methods
//refuel(double litres)
//Fuel should not exceed the tank capacity.
//drive(double distance)
//Calculate required fuel.
//        Don't allow driving if fuel is insufficient.
//Deduct fuel after a successful drive.
//
//Print the remaining fuel after each operation.

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Car {
    String brand;
    String model;
    double fuelLevel;
    double fuelCapacity;
    double mileage;

    public Car() {
        this.brand = "";
        this.model = "";
        this.fuelCapacity = 0;
        this.mileage = 0;
        this.fuelLevel = 0;
    }

    String getBrand() {
        return this.brand;
    }
    void setBrand(String brand) {
        this.brand = brand;
    }
    String getModel() {
        return this.model;
    }
    void setModel(String model) {
        this.model = model;
    }
    double getFuelLevel() {
        return this.fuelLevel;
    }
    void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }
    double getFuelCapacity() {
        return this.fuelCapacity;
    }
    void setFuelCapacity(double fuelCapacity) {
        this.fuelCapacity = fuelCapacity;
    }
    double getMileage() {
        return this.mileage;
    }
    void setMileage(double mileage) {
        this.mileage = mileage;
    }

    void refuel(double litres){
        if(this.fuelLevel + litres > this.fuelCapacity){
            throw new Error("Tank does not have enough capacity for " + litres + " litres of fuel.");
        }
        this.fuelLevel += litres;
    }
    void drive(double distance){
        double fuelRequired = distance/this.mileage;
        if(fuelRequired > this.fuelLevel){
            throw new Error("Not enough fuel to drive " + distance + " km.");
        }
        this.fuelLevel -= fuelRequired;
        System.out.println("Drive successful. Remaining fuel: " + this.fuelLevel + " litres.");
    }
}
