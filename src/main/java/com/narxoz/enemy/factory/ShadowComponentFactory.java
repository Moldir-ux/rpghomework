package com.narxoz.enemy.factory;

import com.narxoz.enemy.ability.Ability;
import com.narxoz.enemy.loot.LootTable;
import com.narxoz.enemy.ability.Ability;
import com.narxoz.enemy.ability.ShadowStrike;
import com.narxoz.enemy.ability.Vanish;
import com.narxoz.enemy.loot.LootTable;
import com.narxoz.enemy.loot.ShadowLootTable;

import java.util.ArrayList;
import java.util.List;

public class ShadowComponentFactory implements EnemyComponentFactory {

    @Override
    public List<Ability> createAbilities() {
        List<Ability> abilities = new ArrayList<>();
        abilities.add(new ShadowStrike());
        abilities.add(new Vanish());
        return abilities;
    }

    @Override
    public LootTable createLootTable() {
        return new ShadowLootTable();
    }

    @Override
    public String createAIBehavior() {
        return "Tactical";
    }
}