package zombie_polymprphism.domain;
import java.util.List;

/**
 * Molotov - Throws an incendiary device that spreads fire to nearby enemies.
 */
public class MolotovGear implements CombatGear {
    private static final int SPLASH_RADIUS = 2;
    private static final int PRIMARY_DAMAGE = 3;
    private static final int SPLASH_DAMAGE = 1;

    @Override
    public void applyDamage(CombatContext context, Entity primaryTarget, boolean crit) {
        if (crit) {
            primaryTarget.takeDamage(primaryTarget.getHealth());
        } else {
            primaryTarget.takeDamage(PRIMARY_DAMAGE);
        }

        // Apply splash damage to nearby living enemies
        List<Entity> nearbyTargets = context.getTargetsInRadius(primaryTarget, SPLASH_RADIUS);
        for (Entity target : nearbyTargets) {
            if (target != primaryTarget && target != context.getAttacker() && target.isLiving()) {
                target.takeDamage(SPLASH_DAMAGE);
            }
        }
    }

    @Override
    public String getGearName() {
        return "Molotov Cocktail";
    }
}
