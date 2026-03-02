package com.narxoz.battle;
import com.narxoz.hero.characters.Character;

public class HeroCombatantAdapter implements Combatant {

    private Character hero;

    public HeroCombatantAdapter(Character hero) {
        this.hero = hero;
    }

    @Override
    public String getName() {
        return hero.getName();
    }

    @Override
    public int getAttackPower() {
        return hero.getPower();
    }

    @Override
    public void takeDamage(int damage) {
        hero.receiveDamage(damage);
    }

    @Override
    public boolean isAlive() {
        return hero.getHealth() > 0;
    }
}