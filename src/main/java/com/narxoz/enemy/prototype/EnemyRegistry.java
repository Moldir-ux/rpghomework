package com.narxoz.enemy.prototype;

import com.narxoz.enemy.core.Enemy;

import java.util.HashMap;
import java.util.Map;

public class EnemyRegistry {

    private final Map<String, Enemy> templates = new HashMap<>();

    public void registerTemplate(String key, Enemy enemy) {
        templates.put(key, enemy);
    }

    public Enemy createFromTemplate(String key) {
        Enemy template = templates.get(key);
        if (template == null)
            throw new IllegalArgumentException("Template not found!");
        return template.clone(); // IMPORTANT: return clone
    }

    public void listTemplates() {
        System.out.println("Registered templates:");
        templates.keySet().forEach(System.out::println);
    }
}