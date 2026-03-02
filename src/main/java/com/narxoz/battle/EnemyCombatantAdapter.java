package com.narxoz.battle;

import com.narxoz.enemy.core.Enemy;

public class EnemyCombatantAdapter implements Combatant {

    private Enemy enemy;

    public EnemyCombatantAdapter(Enemy enemy) {
        this.enemy = enemy;
    }

    @Override
    public String getName() {
        return enemy.getName();
    }

    @Override
    public int getAttackPower() {
        return enemy.getDamage(); // translate
    }

    @Override
    public void takeDamage(int damage) {
        enemy.applyDamage(damage); // translate
    }

    @Override
    public boolean isAlive() {
        return enemy.getHp() > 0;
    }
}