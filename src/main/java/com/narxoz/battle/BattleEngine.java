package com.narxoz.battle;

import java.util.*;

public class BattleEngine {

    private static BattleEngine instance;   // 1 ғана объект
    private Random random;

    // 1️⃣ Constructor private
    private BattleEngine() {
        random = new Random();
    }

    // 2️⃣ Global access point
    public static BattleEngine getInstance() {
        if (instance == null) {
            instance = new BattleEngine();
        }
        return instance;
    }

    // 3️⃣ Deterministic random seed
    public BattleEngine setRandomSeed(long seed) {
        random = new Random(seed);
        return this;
    }

    // 4️⃣ Reset engine
    public void reset() {
        random = new Random();
    }

    // 5️⃣ Main battle logic
    public EncounterResult runEncounter(List<Combatant> teamA, List<Combatant> teamB) {

        int round = 1;

        while (!teamA.isEmpty() && !teamB.isEmpty()) {

            System.out.println("=== Round " + round + " ===");

            attackPhase(teamA, teamB);
            attackPhase(teamB, teamA);

            removeDead(teamA);
            removeDead(teamB);

            round++;
        }

        String winner = teamA.isEmpty() ? "Team B" : "Team A";

        return new EncounterResult(winner, round - 1);
    }

    private void attackPhase(List<Combatant> attackers, List<Combatant> defenders) {

        for (Combatant attacker : attackers) {

            if (defenders.isEmpty()) break;

            Combatant target = defenders.get(random.nextInt(defenders.size()));

            int damage = attacker.getAttackPower();
            target.takeDamage(damage);

            System.out.println(attacker.getName() +
                    " hits " + target.getName() +
                    " for " + damage);

        }
    }

    private void removeDead(List<Combatant> team) {
        team.removeIf(c -> !c.isAlive());
    }
}