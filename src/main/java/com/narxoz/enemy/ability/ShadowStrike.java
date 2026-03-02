package com.narxoz.enemy.ability;

public class ShadowStrike implements Ability {

    @Override
    public String getName() {
        return "Shadow Strike";
    }

    @Override
    public int getDamage() {
        return 130;
    }

    @Override
    public String getDescription() {
        return "High single-target damage and blinds the enemy.";
    }

    @Override
    public Ability clone() {
        return new ShadowStrike();
    }
}