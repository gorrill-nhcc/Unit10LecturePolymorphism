package basics;
import java.util.Objects;

public class Entity {
    private int positionX;
    private int positionY;
    private int id;


    public Entity(int positionX, int positionY) {
        this.positionX = positionX;
        this.positionY = positionY;
        id = (int)(Math.random() * Integer.MAX_VALUE);
    }

    public Entity(int positionX, int positionY, int id) {
        this.positionX = positionX;
        this.positionY = positionY;
        this.id = id;
    }

    public int getPositionX() {
        return this.positionX;
    }

    public void setPositionX(int positionX) {
        this.positionX = positionX;
    }

    public int getPositionY() {
        return this.positionY;
    }

    public void setPositionY(int positionY) {
        this.positionY = positionY;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Entity positionX(int positionX) {
        setPositionX(positionX);
        return this;
    }

    public Entity positionY(int positionY) {
        setPositionY(positionY);
        return this;
    }

    public Entity id(int id) {
        setId(id);
        return this;
    }

    /**
     * Shifts this entity's coordinates in the given direction by {@code distance} units.
     */
    protected void moveBy(Direction direction, int distance) {
        Objects.requireNonNull(direction, "Direction cannot be null");
        this.positionX += direction.getDx() * distance;
        this.positionY += direction.getDy() * distance;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof Entity)) {
            return false;
        }
        Entity entity = (Entity) o;
        return positionX == entity.positionX && positionY == entity.positionY && id == entity.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(positionX, positionY, id);
    }

    @Override
    public String toString() {
        return "{" +
            " positionX='" + getPositionX() + "'" +
            ", positionY='" + getPositionY() + "'" +
            ", id='" + getId() + "'" +
            "}";
    }
    
}
