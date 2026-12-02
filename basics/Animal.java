package basics;

/**
 * Base class for all movable animals that can also speak.
 */
public abstract class Animal extends Entity implements Movable {
    private String name;

    public Animal(int positionX, int positionY, String name) {
        super(positionX, positionY);
        this.name = name;
    }

    public Animal(int positionX, int positionY, int id, String name) {
        super(positionX, positionY, id);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    

    public abstract void speak();
}
