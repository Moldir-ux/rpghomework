package com.narxoz.enemy.loot;

import java.util.ArrayList;
import java.util.List;

public class IceLootTable implements LootTable {

    private final List<String> items = new ArrayList<>();

    public IceLootTable() {
        items.add("Ice Gem");
        items.add("Frost Rune");
        items.add("Frozen Core");
    }

    @Override
    public List<String> getItems() {
        return new ArrayList<>(items);
    }

    @Override
    public int getGoldDrop() {
        return 400;
    }

    @Override
    public int getExperienceDrop() {
        return 900;
    }

    @Override
    public LootTable clone() {
        return new IceLootTable();
    }
}