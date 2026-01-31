public class Main {
    public static void main(String[] args) {
        // Object = An entity that holds data (attributes) and
        //          can perform actions (methods). It is a reference data type

        // Scanner sc = new Scanner(System.in);
        // Random rand = new Random();
        // these are objects. Just like these, car object is created

        Car car = new Car();

        /*car.isRunning = true;
        car.price = 3330000.45;

        System.out.println(car.make);
        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.price);
        System.out.println(car.isRunning);*/

        System.out.println(car.isRunning);
        car.start();
        System.out.println(car.isRunning);
        car.stop();
        System.out.println(car.isRunning);

    }
}
