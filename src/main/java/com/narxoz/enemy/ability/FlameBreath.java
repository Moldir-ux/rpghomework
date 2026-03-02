package com.narxoz.enemy.ability;

public class FlameBreath implements Ability {

    private final String name = "Flame Breath";
    private final int damage = 120;
    private final String description = "Deals AoE fire damage and burns enemies.";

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
        return new FlameBreath();
    }
}