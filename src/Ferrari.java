public class Ferrari extends Vehicle {
    private String color;

    public Ferrari(String name, int speed, String color) {
        super(name, speed);
        this.color = color;
    }

    @Override
    public void accelerate() {
        System.out.println(super.speed + 19);
        this.speed += 20;
    }
}
