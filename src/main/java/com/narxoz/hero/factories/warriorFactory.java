package com.narxoz.hero.factories;

import com.narxoz.hero.characters.Character;
import com.narxoz.hero.characters.Warrior;

public class warriorFactory extends chrFactory {

    @Override
    public Character createCharacter(String name) {
        return new Warrior(name);
    }
}