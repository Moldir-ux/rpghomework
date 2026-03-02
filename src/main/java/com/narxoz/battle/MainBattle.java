package com.narxoz.battle;

import com.narxoz.hero.characters.Character;
import com.narxoz.hero.characters.Warrior;
import com.narxoz.hero.characters.Mage;
import com.narxoz.enemy.core.Enemy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MainBattle {

    public static void main(String[] args) {

        // Singleton test
        BattleEngine engine1 = BattleEngine.getInstance();
        BattleEngine engine2 = BattleEngine.getInstance();

        System.out.println(engine1 == engine2); // true

        engine1.setRandomSeed(42);

        // Heroes
        Character hero1 = new Warrior("Warrior");
        Character hero2 = new Mage("Mage");

        // Enemies
        Enemy enemy1 = new Enemy(
                "Goblin",
                60,
                0,
                15,
                0,
                "Fire",
                new ArrayList<>(),
                null,
                "Normal",
                new HashMap<>()
        );
        Enemy enemy2 = new Enemy(
                "Orc",
                90,
                0,
                18,
                0,
                "Earth",
                new ArrayList<>(),
                null,
                "Brute",
                new HashMap<>()
        );

        // Wrap with adapters
        List<Combatant> teamA = new ArrayList<>();
        teamA.add(new HeroCombatantAdapter(hero1));
        teamA.add(new HeroCombatantAdapter(hero2));

        List<Combatant> teamB = new ArrayList<>();
        teamB.add(new EnemyCombatantAdapter(enemy1));
        teamB.add(new EnemyCombatantAdapter(enemy2));

        // Run battle
        EncounterResult result = engine1.runEncounter(teamA, teamB);

        System.out.println(result);
    }
}