package com.narxoz.enemy.ability;

public class FrostBreath implements Ability {

    @Override
    public String getName() {
        return "Frost Breath";
    }

    @Override
    public int getDamage() {
        return 100;
    }

    @Override
    public String getDescription() {
        return "Deals ice damage and slows enemies.";
    }

    @Override
    public Ability clone() {
        return new FrostBreath();
    }
}