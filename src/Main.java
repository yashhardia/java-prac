//Exercise 6: Fuel Tank
//
//Create a class named Car.
//
//Fields
//        brand
//model
//        fuelLevel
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
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        Car my_car = new Car();
        my_car.setBrand("Toyota");
        my_car.setModel("Corolla");
        my_car.setFuelCapacity(50);
        my_car.setMileage(15);
        my_car.refuel(30);
        my_car.drive(100);
        my_car.drive(1000);
    }
}