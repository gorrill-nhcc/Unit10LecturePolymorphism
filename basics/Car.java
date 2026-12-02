package basics;

/**
 * A car that consumes fuel as it drives.
 */
public class Car extends Entity implements Movable {
    private static final int SPEED = 3;
    private static final int FUEL_PER_MOVE = 5;

    private int fuel;

    public void honk(){
        System.out.println("honk");
    }

    public Car(int positionX, int positionY) {
        this(positionX, positionY, 100);
    }

    public Car(int positionX, int positionY, int fuel) {
        super(positionX, positionY);
        this.fuel = fuel;
    }

    public int getFuel() {
        return fuel;
    }

    @Override
    public void move(Direction direction) {
        moveBy(direction, SPEED);
        fuel = Math.max(0, fuel - FUEL_PER_MOVE);
        System.out.println("Car drives " + direction + " to (" + getPositionX() + ", " + getPositionY()
                + ") [fuel left: " + fuel + "%]");
    }
}
