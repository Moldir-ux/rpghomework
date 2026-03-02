package com.narxoz.hero.factories;

import com.narxoz.hero.characters.Character;
import com.narxoz.hero.characters.Archer;

public class archerFactory extends chrFactory {

    @Override
    public Character createCharacter(String name) {
        return new Archer(name);
    }
}