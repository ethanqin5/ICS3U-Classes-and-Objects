public class Car {
    String brand;
    int speed;

    void showSpeedStatus() {
        System.out.println("Brand: " + brand);
        if (speed > 100) {
            System.out.println("Speeding");
        } else {
            System.out.println("Safe speed");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.speed = 120;

        Car car2 = new Car();
        car2.brand = "Honda";
        car2.speed = 80;

        car1.showSpeedStatus();
        car2.showSpeedStatus();
    }
}