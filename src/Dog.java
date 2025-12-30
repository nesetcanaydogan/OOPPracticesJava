public class Dog extends AnimalOverride {
    @Override
    public void makeSound() {
        super.makeSound();
        System.out.println("Barking");
    }

    @Override
    public void eatFood() {
        super.eatFood();
        System.out.println("Eating meat");
    }
}
