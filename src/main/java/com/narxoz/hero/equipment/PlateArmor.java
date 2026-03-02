package com.narxoz.hero.equipment;

public class PlateArmor implements Armor {

    @Override
    public String getName() {
        return "Plate Armor";
    }

    @Override
    public int getDefense() {
        return 30;
    }
}