public interface Flyable {
    void fly();
    void land();

    default void glide() {
        System.out.println("Süzülüyor...");
    }

    default void greet() {
        System.out.println("Hey!");
    }
}
