package zombie_polymprphism.domain;

import java.util.Objects;
import zombie_polymprphism.services.Utilities;

public class Person extends Entity implements Combatant{
    private int sanityLevel;
    private int food;
    private int ammo;
    private CombatGear gear;

    public Person(String name) {
        this(name, 5, 8, 25, new GunGear());
    }

    public Person(String name, int health, int food, int ammo) {
        this(name, health, food, ammo, new GunGear());
    }

    public Person(String name, int health, int food, int ammo, CombatGear gear) {
        super(name, health);
        this.food = food;
        this.ammo = ammo;
        this.gear = gear != null ? gear : new GunGear();
    }

    public void combatUpdate(){
        if(Utilities.randomInRange(3, 10) == 5){
            sanityLevel--;
        }
    }

    public void eat() {
        if (food > 0) {
            food--;
        } else {
            takeDamage(1);
        }
    }

    public int getFood() {
        return food;
    }

    public void setFood(int food) {
        this.food = food;
    }

    public int getAmmo() {
        return ammo;
    }

    public void setAmmo(int ammo) {
        this.ammo = ammo;
    }

    public void useAmmo() {
        if (ammo > 0) {
            ammo--;
        }
    }

    public CombatGear getGear() {
        return gear;
    }

    public void setGear(CombatGear gear) {
        this.gear = gear != null ? gear : new GunGear();
    }

    @Override
    public String toString() {
        return "Person{name='" + getName() + "', health=" + getHealth() + ", food=" + food + ", ammo=" + ammo + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Person other = (Person) o;
        return super.equals(o) && food == other.food && ammo == other.ammo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), food, ammo);
    }
}
