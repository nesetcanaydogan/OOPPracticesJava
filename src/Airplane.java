public class Airplane implements Flyable {
    private String modelName;

    public Airplane(String name) {
        this.modelName = name;
    }

    @Override
    public void fly() {
        System.out.println(modelName + " uçuyor - motorlar tam aktif.");
    }

    @Override
    public void land() {
        System.out.println(modelName + " piste iniyor - frenler aktif, motor gücü korumada.");
    }
}
