package com.narxoz.hero.equipment;

public class RangerFactory implements equipmentFactory {

    @Override
    public Weapon createWeapon() {
        return new Longbow();
    }

    @Override
    public Armor createArmor() {
        return new LeatherArmor();
    }
}