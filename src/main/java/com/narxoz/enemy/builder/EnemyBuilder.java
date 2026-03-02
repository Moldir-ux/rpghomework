package com.narxoz.enemy.builder;

import com.narxoz.enemy.ability.Ability;
import com.narxoz.enemy.core.Enemy;
import com.narxoz.enemy.loot.LootTable;

import java.util.List;

public interface EnemyBuilder {

    EnemyBuilder setName(String name);
    EnemyBuilder setHealth(int health);
    EnemyBuilder setDamage(int damage);
    EnemyBuilder setDefense(int defense);
    EnemyBuilder setSpeed(int speed);
    EnemyBuilder setElement(String element);
    EnemyBuilder addAbility(Ability ability);
    EnemyBuilder setAbilities(List<Ability> abilities);
    EnemyBuilder setLootTable(LootTable loot);
    EnemyBuilder setAI(String ai);
    EnemyBuilder addPhase(int phaseNumber, int healthThreshold);

    Enemy build();
}