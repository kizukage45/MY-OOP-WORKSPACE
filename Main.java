public class Main {
    public static void main(String[] args) {
        Vehicle Vehicle = new Vehicle();
        vehicle.start();

        System.out.println("Make: " + vehicle.make);
        System.out.println("Model: " + vehicle.model);
        System.out.println("Year: " + vehicle.year);
        System.out.println("Price: $" + vehicle.price);

        vehicle.stop();
    }
}
