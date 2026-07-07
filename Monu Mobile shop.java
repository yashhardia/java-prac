public class Main {
    public static void main(String[] args) {

        MobilePhone phone = new MobilePhone();

        phone.set_brand("Samsung");
        phone.set_model("Galaxy S24");
        phone.set_batteryPercentage(40);
        phone.set_storageInGB(128);
        phone.set_price(75000);

        System.out.println("Initial Details");
        System.out.println("Brand: " + phone.get_brand());
        System.out.println("Model: " + phone.get_model());
        System.out.println("Battery: " + phone.get_batteryPercentage() + "%");
        System.out.println("Storage: " + phone.get_storageInGB() + " GB");
        System.out.println("Price: " + phone.get_price());

        phone.chargeBattery(30);
        phone.chargeBattery(50);

        phone.installApp(20);
        phone.installApp(150);
    }
}

class MobilePhone {

    String brand;
    String model;
    int batteryPercentage;
    int storageInGB;
    double price;
    String get_brand() {
        return this.brand;
    }

    void set_brand(String brand) {
        this.brand = brand;
    }

    String get_model() {
        return this.model;
    }

    void set_model(String model) {
        this.model = model;
    }

    int get_batteryPercentage() {
        return this.batteryPercentage;
    }

    void set_batteryPercentage(int batteryPercentage) {
        this.batteryPercentage = batteryPercentage;
    }

    int get_storageInGB() {
        return this.storageInGB;
    }

    void set_storageInGB(int storageInGB) {
        this.storageInGB = storageInGB;
    }

    double get_price() {
        return this.price;
    }

    void set_price(double price) {
        this.price = price;
    }

    void chargeBattery(int percentage) {

        this.batteryPercentage += percentage;

        if (this.batteryPercentage > 100) {
            this.batteryPercentage = 100;
        }

        System.out.println("Battery charged to " + this.batteryPercentage + "%");
    }

    void installApp(int sizeInGB) {

        if (sizeInGB <= this.storageInGB) {
            this.storageInGB -= sizeInGB;
            System.out.println("App installed.");
            System.out.println("Remaining Storage: " + this.storageInGB + " GB");
        } else {
            System.out.println("Not enough storage available.");
        }
    }
}