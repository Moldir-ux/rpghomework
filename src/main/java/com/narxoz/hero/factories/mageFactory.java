package com.narxoz.hero.factories;

import com.narxoz.hero.characters.Character;
import com.narxoz.hero.characters.Mage;

public class mageFactory extends chrFactory {

    @Override
    public Character createCharacter(String name) {
        return new Mage(name);
    }
}