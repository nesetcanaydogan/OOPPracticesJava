public class Bird implements Flyable {
    private String name;

    public Bird (String name) {
        this.name = name;
    }

    // Interface'deki tüm metotlar implement edilmeli
    @Override
    public void fly() {
        System.out.println(name + " uçuyor.");
    }

    @Override
    public void land() {
        System.out.println(name + " iniyor.");
    }

    // Default metot isteğe göre Override edilebilir
    public void glide() {
        System.out.println(name + " kanatlarını açıp süzülüyor.");
    }
}
