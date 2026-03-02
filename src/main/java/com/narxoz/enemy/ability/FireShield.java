package com.narxoz.enemy.ability;

public class FireShield implements Ability {

    private final String name = "Fire Shield";
    private final int damage = 0;
    private final String description = "Increases defense and reflects fire damage.";

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getDamage() {
        return damage;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public Ability clone() {
        return new FireShield();
    }
}