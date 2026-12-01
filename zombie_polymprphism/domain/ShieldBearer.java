package zombie_polymprphism.domain;

public class ShieldBearer extends Person{

    private final int DEFAULT_SHIELD_ABILITY_COOLDOWN = 3;
    private int shieldStrength;
    private int shieldTimer;
    private int shieldAbilityCooldown;
    private boolean shieldInUse = false;
    private int hitsBlocked = 0;

    public ShieldBearer(String name, int health, int food, int ammo, int shieldStrength){
        super(name, health, food, ammo);
        this.shieldStrength = shieldStrength;
    }

    public ShieldBearer(String name, int health, int food, int ammo, int shieldStrength, CombatGear gear){
        super(name, health, food, ammo, gear);
        this.shieldStrength = shieldStrength;
    }

    @Override 
    public void combatUpdate(){
        if(shieldInUse){
            heal(1);
            shieldTimer--;
            if(shieldTimer < 1){
                shieldInUse = false;
                shieldAbilityCooldown = DEFAULT_SHIELD_ABILITY_COOLDOWN;
            }
        } else if(shieldAbilityCooldown > 0){
            shieldAbilityCooldown--;
        }

    }

    public void useShieldAbility(){
        if(!shieldInUse && shieldAbilityCooldown <= 0){
            shieldTimer = shieldStrength;
            shieldInUse = true;
        }
    }

    @Override 
    public void takeDamage(int amt){
        if(!shieldInUse){
            super.takeDamage(amt);
        } else {
            hitsBlocked++;
        }
    }

    public int getHitsBlocked(){
        return hitsBlocked;
    }

    @Override
    public String toString() {
        return "ShieldBearer{name='" + getName() + "', health=" + getHealth() + ", food=" + getFood()
                + ", ammo=" + getAmmo() + ", hitsBlocked=" + hitsBlocked + "}";
    }

}
