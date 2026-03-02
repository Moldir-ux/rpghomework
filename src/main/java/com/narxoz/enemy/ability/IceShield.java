package com.narxoz.enemy.ability;

public class IceShield implements Ability {

    @Override
    public String getName() {
        return "Ice Shield";
    }

    @Override
    public int getDamage() {
        return 0;
    }

    @Override
    public String getDescription() {
        return "Increases defense and reduces incoming damage.";
    }

    @Override
    public Ability clone() {
        return new IceShield();
    }
}