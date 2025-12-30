public interface Animal {
    // Public abstract metot - Interface'de otomatik eklenir
    void eat();
    void sleep();

    default void breathe() {
        System.out.println("Nefes alıyor...");
    }

    static void info() {
        System.out.println("Bu, Animal interface'sinden geliyor.");
    }

    default void greet() {
        System.out.println("Yo!");
    }

    // Constant - public static final Interface'de otomatik eklenir
    int MAX_AGE = 100;
    String CATEGORY = "Living Being";
}

// Interface'lerde Constructor olmaz!
// Private metot kullanılabilir