package basics;

/**
 * Lecture demonstration of polymorphism using Movable, Entity, and Animal.
 */
public class PolymorphismDemo {
    public static void main(String[] args) {
        Movable[] movables = {
            new Car(0, 0),
            new Dog(0, 0, "Rex"),
            new Magpie(0, 0, "Pip")
        };

        System.out.println("=== Moving all Movable objects NORTH ===");
        for (Movable m : movables) {
            m.move(Direction.NORTH);
        }

        System.out.println("\n=== Moving all Movable objects EAST ===");
        for (Movable m : movables) {
            m.move(Direction.EAST);
        }

        System.out.println("\n=== Speaking through Animal references ===");
        for (Movable m : movables) {
            if (m instanceof Animal animal) {
                animal.speak();
            }
        }
    }
}
