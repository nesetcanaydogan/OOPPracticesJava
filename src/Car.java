public class Car {
    // Attributes
    String brand;
    String model;
    String color;
    int speed;

    void accelerate() {
        speed += 10;
        System.out.println("Hızlanıyor... Hız: " + speed);
    }

    void brake() {
        speed -= 10;
        if (speed < 0) speed = 0;
        System.out.println("Yavaşlıyor... Hız " + speed);
    }

    void displayInfo() {
        System.out.println(brand + " " + model + " " + color);
    }
}
