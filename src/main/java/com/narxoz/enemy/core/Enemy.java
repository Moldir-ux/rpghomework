package com.narxoz.enemy.core;

import com.narxoz.enemy.ability.Ability;
import com.narxoz.enemy.loot.LootTable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Enemy implements Cloneable {

    private final String name;
    private final int health;
    private final int damage;
    private final int defense;
    private final int speed;
    private final String element;

    private final List<Ability> abilities;
    private final LootTable lootTable;
    private final String aiBehavior;
    private final Map<Integer, Integer> phases;

    public void addAbility(Ability ability) {
        this.abilities.add(ability);
    }

    public Enemy(String name,
                 int health,
                 int damage,
                 int defense,
                 int speed,
                 String element,
                 List<Ability> abilities,
                 LootTable lootTable,
                 String aiBehavior,
                 Map<Integer, Integer> phases) {

        this.name = name;
        this.health = health;
        this.damage = damage;
        this.defense = defense;
        this.speed = speed;
        this.element = element;
        this.abilities = abilities;
        this.lootTable = lootTable;
        this.aiBehavior = aiBehavior;
        this.phases = phases;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getDamage() { return damage; }
    public int getDefense() { return defense; }
    public int getSpeed() { return speed; }
    public String getElement() { return element; }
    public List<Ability> getAbilities() { return abilities; }
    public LootTable getLootTable() { return lootTable; }
    public String getAiBehavior() { return aiBehavior; }
    public Map<Integer, Integer> getPhases() { return phases; }

    @Override
    public Enemy clone() {

        List<Ability> clonedAbilities = new ArrayList<>();
        for (Ability ability : abilities) {
            clonedAbilities.add(ability.clone());
        }

        Map<Integer, Integer> clonedPhases = new HashMap<>(phases);

        return new Enemy(
                name,
                health,
                damage,
                defense,
                speed,
                element,
                clonedAbilities,
                lootTable.clone(),
                aiBehavior,
                clonedPhases
        );
    }

    public void displayInfo() {
        System.out.println("Enemy: " + name);
        System.out.println("Element: " + element);
        System.out.println("Health: " + health);
        System.out.println("Damage: " + damage);
        System.out.println("Defense: " + defense);
        System.out.println("AI: " + aiBehavior);
        System.out.println("Abilities:");
        for (Ability a : abilities) {
            System.out.println("- " + a.getName());
        }
        System.out.println("Loot: " + lootTable.getItems());
        System.out.println("----------------------");
    }


    public void applyDamage(int damage) {
    }

    public int getHp() {
        return 0;
    }
}