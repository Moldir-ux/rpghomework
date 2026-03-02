package com.narxoz.enemy.factory;

import com.narxoz.enemy.ability.Ability;
import com.narxoz.enemy.loot.LootTable;
import com.narxoz.enemy.ability.Ability;
import com.narxoz.enemy.ability.FireShield;
import com.narxoz.enemy.ability.FlameBreath;
import com.narxoz.enemy.loot.FireLootTable;
import com.narxoz.enemy.loot.LootTable;

import java.util.ArrayList;
import java.util.List;

public class FireComponentFactory implements EnemyComponentFactory {

    @Override
    public List<Ability> createAbilities() {
        List<Ability> abilities = new ArrayList<>();
        abilities.add(new FlameBreath());
        abilities.add(new FireShield());
        return abilities;
    }

    @Override
    public LootTable createLootTable() {
        return new FireLootTable();
    }

    @Override
    public String createAIBehavior() {
        return "Aggressive";
    }
}