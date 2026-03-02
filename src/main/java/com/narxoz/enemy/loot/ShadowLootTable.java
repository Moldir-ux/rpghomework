package com.narxoz.enemy.loot;

import java.util.ArrayList;
import java.util.List;

public class ShadowLootTable implements LootTable {

    private final List<String> items = new ArrayList<>();

    public ShadowLootTable() {
        items.add("Shadow Gem");
        items.add("Dark Essence");
        items.add("Shadow Rune");
    }

    @Override
    public List<String> getItems() {
        return new ArrayList<>(items);
    }

    @Override
    public int getGoldDrop() {
        return 450;
    }

    @Override
    public int getExperienceDrop() {
        return 950;
    }

    @Override
    public LootTable clone() {
        return new ShadowLootTable();
    }
}