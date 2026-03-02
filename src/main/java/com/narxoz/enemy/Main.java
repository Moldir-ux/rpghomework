package com.narxoz.enemy;

import com.narxoz.enemy.ability.ShadowStrike;
import com.narxoz.enemy.ability.Vanish;
import com.narxoz.enemy.builder.BossEnemyBuilder;
import com.narxoz.enemy.builder.EnemyBuilder;
import com.narxoz.enemy.builder.EnemyDirector;
import com.narxoz.enemy.core.Enemy;
import com.narxoz.enemy.factory.*;
import com.narxoz.enemy.prototype.EnemyRegistry;
public class Main {

    public static void main(String[] args) {


        EnemyDirector director = new EnemyDirector();
        EnemyBuilder bossBuilder = new BossEnemyBuilder();
        EnemyComponentFactory fireFactory = new FireComponentFactory();

        Enemy fireBoss = director.createRaidBoss(bossBuilder, fireFactory);
        fireBoss.displayInfo();

        EnemyRegistry registry = new EnemyRegistry();
        registry.registerTemplate("fireBoss", fireBoss);

        Enemy eliteFireBoss = registry.createFromTemplate("fireBoss");


        System.out.println("Cloned variant:");
        eliteFireBoss.displayInfo();


        eliteFireBoss.addAbility(new ShadowStrike());

        System.out.println("ORIGINAL:");
        fireBoss.displayInfo();

        System.out.println("CLONE (Modified):");
        eliteFireBoss.displayInfo();


        EnemyBuilder basicBuilder = new BossEnemyBuilder();

        Enemy goblin = basicBuilder
                .setName("Goblin")
                .setHealth(300)
                .setDamage(40)
                .setDefense(15)
                .setSpeed(60)
                .setElement("Earth")
                .setAbilities(fireFactory.createAbilities())
                .setLootTable(fireFactory.createLootTable())
                .setAI("Basic")
                .build();

        registry.registerTemplate("goblin", goblin);

        Enemy eliteGoblin = registry.createFromTemplate("goblin");
        eliteGoblin.addAbility(new ShadowStrike());

        System.out.println("=== ELITE GOBLIN ===");
        eliteGoblin.displayInfo();

        Enemy championGoblin = registry.createFromTemplate("goblin");
        championGoblin.addAbility(new ShadowStrike());
        championGoblin.addAbility(new Vanish());

        System.out.println("=== CHAMPION GOBLIN ===");
        championGoblin.displayInfo();

        Enemy dragon = new BossEnemyBuilder()
                .setName("Dragon")
                .setHealth(20000)
                .setDamage(400)
                .setDefense(200)
                .setSpeed(120)
                .setElement("Neutral")
                .setAbilities(fireFactory.createAbilities())
                .setLootTable(fireFactory.createLootTable())
                .setAI("Aggressive")
                .addPhase(1, 15000)
                .addPhase(2, 5000)
                .build();

        registry.registerTemplate("dragon", dragon);

        Enemy fireDragon = registry.createFromTemplate("dragon");
        System.out.println("=== FIRE DRAGON ===");
        fireDragon.displayInfo();


        EnemyComponentFactory iceFactory = new IceComponentFactory();
        Enemy iceDragon = new BossEnemyBuilder()
                .setName("Ice Dragon")
                .setHealth(20000)
                .setDamage(350)
                .setDefense(250)
                .setSpeed(100)
                .setElement("Ice")
                .setAbilities(iceFactory.createAbilities())
                .setLootTable(iceFactory.createLootTable())
                .setAI(iceFactory.createAIBehavior())
                .build();

        System.out.println("=== ICE DRAGON ===");
        iceDragon.displayInfo();

        Enemy skeleton = new BossEnemyBuilder()
                .setName("Skeleton")
                .setHealth(500)
                .setDamage(60)
                .setDefense(20)
                .setSpeed(40)
                .setElement("Undead")
                .setAbilities(fireFactory.createAbilities())
                .setLootTable(fireFactory.createLootTable())
                .setAI("Slow")
                .build();

        registry.registerTemplate("skeleton", skeleton);

        Enemy cursedSkeleton = registry.createFromTemplate("skeleton");
        cursedSkeleton.addAbility(new ShadowStrike());

        System.out.println("=== CURSED SKELETON ===");
        cursedSkeleton.displayInfo();
    }
}