package zombie_polymprphism.domain;

import java.util.Objects;
import zombie_polymprphism.services.Utilities;

public class Zombie extends Entity implements Combatant{

    private String zombieType;

    public Zombie(String zombieType) {
        super(zombieType, Utilities.DEFAULT_ZOMBIE_HEALTH);
        this.zombieType = zombieType;
    }

    public Zombie(String zombieType, int health) {
        super(zombieType, health);
        this.zombieType = zombieType;
    }

    @Override
    public void combatUpdate(){
        if (isLiving() && Utilities.randomInRange(0, 10) == 0) {
            heal(1);
        }
    }

    public String getZombieType() {
        return zombieType;
    }

    public void setZombieType(String zombieType) {
        this.zombieType = zombieType;
    }

    @Override
    public String toString() {
        return "Zombie{zombieType='" + zombieType + "', health=" + getHealth() + ", isLiving=" + isLiving() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Zombie other = (Zombie) o;
        return super.equals(o) && Objects.equals(zombieType, other.zombieType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), zombieType);
    }
}
