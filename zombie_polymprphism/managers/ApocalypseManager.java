package zombie_polymprphism.managers;
import zombie_polymprphism.services.Utilities;
import zombie_polymprphism.services.BattleService;
import zombie_polymprphism.domain.Entity;
import zombie_polymprphism.domain.Person;
import zombie_polymprphism.domain.ShieldBearer;
import zombie_polymprphism.domain.Zombie;
import java.util.ArrayList;
import java.util.List;

public class ApocalypseManager {
    private ArrayList<Person> survivors;
    private int daysLeft = Utilities.DEFAULT_DAYS_LEFT;
    private int zombiesKilled = 0;
    private int totalZombiesKilled = 0;

    public ApocalypseManager(ArrayList<Person> survivors) {
        this.survivors = survivors;
    }

    public boolean runSimulation(){

        printIntro();

        while(survivorsLiving() && daysLeft > 0){
            runDaySequence();
            if(survivorsLiving()){
                runNightSequence();
            }
            printDaySummary();
        }

        printSimulationSummary();
        return survivorsLiving();
    }

    public boolean runNightSequence(){

        zombiesKilled = 0;
        ArrayList<Zombie> zombies = spawnZombies();

        printBattleIntro(zombies.size());

        while(survivorsLiving() && zombies.size() > 0){

            Person currentSurvivor = survivors.get(survivors.size() - 1);
            Zombie zombie = zombies.get(zombies.size() - 1);
            int beforeCount = zombies.size();

            boolean survivorWins;
            if(currentSurvivor.getAmmo() > 0){
                survivorWins = BattleService.gunBattle(currentSurvivor, zombie, new ArrayList<Entity>(zombies));
            } else {
                survivorWins = BattleService.meleeBattle(currentSurvivor, zombie);
            }

            zombies.removeIf(z -> !z.isLiving());
            int killedThisFight = beforeCount - zombies.size();
            zombiesKilled += killedThisFight;
            totalZombiesKilled += killedThisFight;

            if(survivorWins){
                System.out.println(currentSurvivor.getName() + " defeated " + killedThisFight
                        + " zombie(s) with " + currentSurvivor.getGear().getGearName() + "!");
            } else {
                survivors.remove(survivors.size() - 1);
                System.out.println(currentSurvivor.getName() + " was killed by a zombie!");
            }
        }
        return survivorsLiving();
    }

    public void runDaySequence(){
        feedSurvivors();
        removeDeadSurvivors(); // people my die from starvation
        daysLeft--;
    }

    public void feedSurvivors(){
        for(Person survivor : survivors){
            survivor.eat();
        }
    }

    public void removeDeadSurvivors(){
        // removeIf accepts a predicate and removes all matches
        // this avoids any ConcurrentModificationExceptions risk. 
        // CMEs occur when a list item is removed while iterating
        survivors.removeIf(survivor -> !survivor.isLiving());
    }

    public ArrayList<Zombie> spawnZombies(){
        ArrayList<Zombie> zombies = new ArrayList<>();
        int zombieCount = Utilities.randomInRange(Utilities.MIN_ZOMBIE_COUNT, Utilities.MAX_ZOMBIE_COUNT);
        for(int i = 0; i < zombieCount; i++){
            zombies.add(new Zombie("base zombie"));
        }
        return zombies;
    }

    public boolean survivorsLiving(){
        return survivors.size() > 0;
    }

    public void printIntro(){
        System.out.println("Welcome to the Zombie Apocalypse Simulation!");
        System.out.println("You have " + daysLeft + " days to survive.");
        System.out.println("There are " + survivors.size() + " survivors in your group.");
    }

    public void printBattleIntro(int numZombies){
        System.out.println("As the sun sets, you see a shabmling horde approaching. . .");
        System.out.printf("You see %d zombies at the perimiter. To battle positions!\n", numZombies);;
    }

    public void printDaySummary(){
        System.out.println("Day " + (Utilities.DEFAULT_DAYS_LEFT - daysLeft) + " Summary:");
        System.out.println("Survivors remaining: " + survivors.size());
        System.out.println("Days left: " + daysLeft);
        System.out.println("Zombies Killed this night: " + zombiesKilled);
        System.out.println("Total Zombies Killed: " + totalZombiesKilled);
    }

    /**
     * Demonstrates processing a heterogeneous {@code List<Entity>} where
     * {@code instanceof} checks and downcasting are required to access
     * subclass-specific methods (ShieldBearer before Person).
     */
    public void printBattlefieldRoster(List<Entity> entities){
        System.out.println("=== Battlefield Roster (Polymorphic List<Entity>) ===");
        for(Entity entity : entities){
            if(entity instanceof ShieldBearer){
                ShieldBearer sb = (ShieldBearer) entity;
                System.out.println("  [ShieldBearer] " + sb.getName()
                        + " | HP: " + sb.getHealth()
                        + " | Ammo: " + sb.getAmmo()
                        + " | Gear: " + sb.getGear().getGearName()
                        + " | Hits Blocked: " + sb.getHitsBlocked());
            } else if(entity instanceof Person){
                Person p = (Person) entity;
                System.out.println("  [Person] " + p.getName()
                        + " | HP: " + p.getHealth()
                        + " | Ammo: " + p.getAmmo()
                        + " | Gear: " + p.getGear().getGearName());
            } else if(entity instanceof Zombie){
                Zombie z = (Zombie) entity;
                System.out.println("  [Zombie] " + z.getZombieType()
                        + " | HP: " + z.getHealth()
                        + " | Living: " + z.isLiving());
            }
        }
    }

    public void printSimulationSummary(){
        int shieldBearerCount = 0;
        int totalHitsBlocked = 0;
        for(Person survivor : survivors){
            if(survivor instanceof ShieldBearer){
                ShieldBearer sb = (ShieldBearer) survivor;
                shieldBearerCount++;
                totalHitsBlocked += sb.getHitsBlocked();
            }
        }

        System.out.println("Simulation Summary:");
        if(survivorsLiving()){
            System.out.println("Survivors made it through the apocalypse!");
            System.out.println("Survivors remaining: " + survivors.size());
            System.out.println("ShieldBearers remaining: " + shieldBearerCount
                    + " (hits blocked: " + totalHitsBlocked + ")");
        } else {
            System.out.println("All survivors have perished.");
        }
        System.out.println("Days left: " + daysLeft);
        System.out.println("Total Zombies Killed: " + totalZombiesKilled);
    }
}
