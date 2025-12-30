public class Main {
    public static void main(String[] args) {
        double earthWeight = 82.3;
        double mass = earthWeight / Planet.EARTH.surfaceGravity();

        System.out.println("Dünya ağırlığı: " + earthWeight + " kg");

        for (Planet p : Planet.values()) {
            double weight = p.surfaceWeight(mass);
            System.out.println(p + "'teki ağırlığınız: " + weight + " kg");
        }
    }
}