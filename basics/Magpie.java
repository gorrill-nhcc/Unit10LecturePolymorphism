package basics;

/**
 * A magpie that gains altitude while flying and squawks when speaking.
 */
public class Magpie extends Animal {
    private static final int SPEED = 5;
    private static final int ALTITUDE_GAIN = 5;

    private int altitude;
    private int squawkCount;

    public Magpie(int positionX, int positionY, String name) {
        super(positionX, positionY, name);
    }

    public int getAltitude() {
        return altitude;
    }

    public int getSquawkCount() {
        return squawkCount;
    }

    @Override
    public void move(Direction direction) {
        moveBy(direction, SPEED);
        altitude += ALTITUDE_GAIN;
        System.out.println(getName() + " (Magpie) flies " + direction + " to (" + getPositionX() + ", "
                + getPositionY() + ") [altitude: " + altitude + "m]");
    }

    public void honk() {
        System.out.println("honk");
    }

    @Override
    public void speak() {
        squawkCount++;
        System.out.println(getName() + " squawks: Caw-caw! [squawks: " + squawkCount + "]");
    }
}
