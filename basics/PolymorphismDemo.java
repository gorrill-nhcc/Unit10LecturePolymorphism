package basics;

/**
 * Lecture demonstration of polymorphism using Movable, Entity, and Animal.
 */
public class PolymorphismDemo {
    public static void main(String[] args) {
        Direction d1 = Direction.NORTH;
        Movable car1 = new Car(3, 5);
        car1 = new Dog(2, 1, "Topaz");

        Movable[] movables = {
            new Car(0, 0),
            new Dog(5, 8, "Rex"),
            new Magpie(3, 6, "Pip")
        };

        System.out.println("=== Moving all Movable objects NORTH ===");
        for (Movable m : movables) {
            m.move(Direction.NORTH);
            if(m instanceof Dog){
                ((Dog)m).honk();
            }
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
