package com.narxoz.enemy.factory;

import com.narxoz.enemy.ability.Ability;
import com.narxoz.enemy.loot.LootTable;
import com.narxoz.enemy.ability.Ability;
import com.narxoz.enemy.loot.LootTable;

import java.util.List;

public interface EnemyComponentFactory {

    List<Ability> createAbilities();
    LootTable createLootTable();
    String createAIBehavior();
}