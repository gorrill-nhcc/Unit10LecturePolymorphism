package zombie_polymprphism.managers;

import zombie_polymprphism.domain.CombatGear;
import zombie_polymprphism.domain.Entity;
import zombie_polymprphism.domain.GunGear;
import zombie_polymprphism.domain.MolotovGear;
import zombie_polymprphism.domain.Person;
import zombie_polymprphism.domain.ShieldBearer;
import zombie_polymprphism.domain.Zombie;

import zombie_polymprphism.services.Utilities;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        String[] names = {"Ripley", "Neo", "Furiosa", "Hicks", 
        "Trinity", "Sarah", "Dutch", "Korben", "Leeloo", "Vasquez", 
        "Blade", "Deckard", "Maximus", "Logan", "Selene", "Riddick", 
        "Kaneda", "Imperator", "Morpheus", "T-800", "Star-Lord", 
        "John", "Leia", "Han", "Rambo"};

        ArrayList<Person> colony = new ArrayList<>();

        for(int i = 0; i < names.length; i++){
            int health = Utilities.DEFAULT_PERSON_HEALTH;
            int food = Utilities.randomInRange(5, 10);
            int ammo = Utilities.randomInRange(20, 30);
            CombatGear gear = (i % 5 == 0) ? new MolotovGear() : new GunGear();
            Person p = (i % 4 == 0)
                    ? new ShieldBearer(names[i], health, food, ammo, 2, gear)
                    : new Person(names[i], health, food, ammo, gear);
            colony.add(p);
        }

        ApocalypseManager manager = new ApocalypseManager(colony);

        // Polymorphic collection holding mixed Entity subtypes
        List<Entity> sampleEntities = new ArrayList<>();
        sampleEntities.add(colony.get(0)); // ShieldBearer
        sampleEntities.add(colony.get(1)); // Person
        sampleEntities.add(new Zombie("Shambler"));
        sampleEntities.add(new Zombie("Runner", 5));
        manager.printBattlefieldRoster(sampleEntities);

        boolean survivors = manager.runSimulation();
        System.out.println("Simulation finished. Survivors alive: " + survivors);

    }
}
