package basics;

/**
 * A dog that wags its tail when moving and barks when speaking.
 */
public class Dog extends Animal{
    private static final int SPEED = 2;

    private int tailWags;
    private int barkCount;

    public Dog(int positionX, int positionY, String name) {
        super(positionX, positionY, name);
    }

    public void honk() {
        System.out.println("honk");
    }

    public int getTailWags() {
        return tailWags;
    }

    public int getBarkCount() {
        return barkCount;
    }

    @Override
    public void move(Direction direction) {
        moveBy(direction, SPEED);
        tailWags++;
        System.out.println(getName() + " (Dog) trots " + direction + " to (" + getPositionX() + ", "
                + getPositionY() + ") [tail wags: " + tailWags + "]");
    }

    @Override
    public void speak() {
        barkCount++;
        System.out.println(getName() + " says: Woof! [barks: " + barkCount + "]");
    }
}
