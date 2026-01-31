public class Car {
    // attributes
    String make = "Ford";
    String model = "Mustang";
    int year = 2018;
    double price = 3300000.00;
    boolean isRunning = false;

    void start() {
        isRunning = true;
        System.out.println("Starting Car");
    }
    void stop() {
        isRunning = false;
        System.out.println("You Stopped the Car");
    }
    void drive() {
        System.out.println("You drive the " + model);
    }
    void brake() {
        System.out.println("You Brake the " + model);
    }


}
