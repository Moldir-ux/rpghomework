package com.narxoz.enemy.factory;

import com.narxoz.enemy.ability.Ability;
import com.narxoz.enemy.loot.LootTable;
import com.narxoz.enemy.ability.Ability;
import com.narxoz.enemy.ability.FrostBreath;
import com.narxoz.enemy.ability.IceShield;
import com.narxoz.enemy.loot.IceLootTable;
import com.narxoz.enemy.loot.LootTable;

import java.util.ArrayList;
import java.util.List;

public class IceComponentFactory implements EnemyComponentFactory {

    @Override
    public List<Ability> createAbilities() {
        List<Ability> abilities = new ArrayList<>();
        abilities.add(new FrostBreath());
        abilities.add(new IceShield());
        return abilities;
    }

    @Override
    public LootTable createLootTable() {
        return new IceLootTable();
    }

    @Override
    public String createAIBehavior() {
        return "Defensive";
    }
}