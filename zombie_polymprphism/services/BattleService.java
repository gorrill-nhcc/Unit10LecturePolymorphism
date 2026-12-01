package zombie_polymprphism.services;

import java.util.List;
import zombie_polymprphism.domain.CombatContext;
import zombie_polymprphism.domain.Entity;
import zombie_polymprphism.domain.Person;
import zombie_polymprphism.domain.ShieldBearer;
import zombie_polymprphism.domain.Zombie;

/*
Rules:
o A gun has a 1 in 5 chance of hitting a zombie
o If the hit is successful, there is a 1 in 3 chance of instantly killing the zombie
o If the hit is not critical, it does 2 damage
o It takes 2 non-critical hits or 1 critical hit to kill a zombie
o If the hit misses, there is a 1 in 2 chance the zombie instantly kills the person
o If the zombie hit is not critical, it does 1 damage
o Each shot uses one round of ammo

*/

public class BattleService {

    // int hitOnVal = 3;
    // if(randomInRange(0, GUN_HIT_PROB) == hitOnVal){
    // its a hit!
    // }
    public static boolean gunBattle(Person p, Zombie z) {
        return gunBattle(p, z, List.of(z));
    }

    private static void updateCombatants(Person p, Zombie z) {
        p.combatUpdate();
        if (p instanceof ShieldBearer && p.getHealth() < 2) {
            ShieldBearer sb = (ShieldBearer) p;
            sb.useShieldAbility();
        }
        z.combatUpdate();
    }

    public static boolean gunBattle(Person p, Zombie z, List<Entity> allTargets) {
        CombatContext context = new CombatContext(p, allTargets);
        while (p.isLiving() && z.isLiving() && p.getAmmo() > 0) {
            updateCombatants(p, z);
            p.useAmmo();
            if (Utilities.randomInRange(0, Utilities.GUN_HIT_PROB) == 0) {
                boolean crit = Utilities.randomInRange(0, Utilities.GUN_CRIT_PROB) == 0;
                p.getGear().applyDamage(context, z, crit);
            } else { // miss clause
                if (Utilities.randomInRange(0, Utilities.ZOMBIE_CRIT_PROB) == 0) {
                    p.takeDamage(p.getHealth());
                } else {
                    p.takeDamage(Utilities.DEFAULT_ZOMBIE_DMG);
                }
            }
        }
        if (p.isLiving() && z.isLiving() && p.getAmmo() < 1) {
            return meleeBattle(p, z);
        }
        return p.isLiving();
    }

    /*
     * Method: boolean meleeBattle(Person p, Zombie z)
     * • Returns true if the person kills the zombie, false if the person dies
     * • Rules:
     * o Melee attack has a 1 in 3 chance of hitting a zombie
     * o If the hit is successful, there is a 1 in 10 chance of instantly killing
     * the zombie
     * o If the hit is not critical, it does 1 damage
     * o The person dies if the attack misses
     */
    public static boolean meleeBattle(Person p, Zombie z) {
        while (p.isLiving() && z.isLiving()) {
            updateCombatants(p, z);
            if (Utilities.randomInRange(0, Utilities.MELEE_HIT_PROB) == 0) {
                if (Utilities.randomInRange(0, Utilities.MELEE_CRIT_PROB) == 0) {
                    z.takeDamage(z.getHealth());
                } else {
                    z.takeDamage(Utilities.DEFAULT_MELEE_DMG);
                }
            } else {
                p.takeDamage(p.getHealth()); // person dies on a miss
            }
        }
        return p.isLiving();   
    }
}
