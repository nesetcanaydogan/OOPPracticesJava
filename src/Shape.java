public abstract class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    // Concrete Method
    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void displayInfo() {
        System.out.println("Renk: " + color + ", Alan: " + calculateArea());
    }

    // Abstract Method
    public abstract double calculateArea();
    public abstract double calculatePerimeter();
}
