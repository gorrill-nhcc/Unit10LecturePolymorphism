package zombie_polymprphism.domain;

import zombie_polymprphism.services.Utilities;

/**
 * Standard firearm gear that deals single-target damage.
 */
public class GunGear implements CombatGear {

    @Override
    public void applyDamage(CombatContext context, Entity primaryTarget, boolean crit) {
        if (crit) {
            primaryTarget.takeDamage(primaryTarget.getHealth());
        } else {
            primaryTarget.takeDamage(Utilities.DEFAULT_GUN_DMG);
        }
    }

    @Override
    public String getGearName() {
        return "Standard Firearm";
    }
}
