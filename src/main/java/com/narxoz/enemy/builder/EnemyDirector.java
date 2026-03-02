package com.narxoz.enemy.builder;

import com.narxoz.enemy.core.Enemy;
import com.narxoz.enemy.factory.EnemyComponentFactory;

public class EnemyDirector {

    public Enemy createMinion(EnemyBuilder builder,
                              EnemyComponentFactory factory) {

        return builder
                .setName("Minion")
                .setHealth(500)
                .setDamage(50)
                .setDefense(20)
                .setSpeed(30)
                .setElement("Basic")
                .setAbilities(factory.createAbilities())
                .setLootTable(factory.createLootTable())
                .setAI(factory.createAIBehavior())
                .build();
    }

    public Enemy createRaidBoss(EnemyBuilder builder,
                                EnemyComponentFactory factory) {

        return builder
                .setName("Raid Boss")
                .setHealth(50000)
                .setDamage(500)
                .setDefense(300)
                .setSpeed(100)
                .setElement("Boss")
                .setAbilities(factory.createAbilities())
                .setLootTable(factory.createLootTable())
                .setAI(factory.createAIBehavior())
                .addPhase(1, 30000)
                .addPhase(2, 15000)
                .addPhase(3, 5000)
                .build();
    }
}