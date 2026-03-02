package com.narxoz.battle;

public class EncounterResult {

    private String winner;
    private int rounds;

    public EncounterResult(String winner, int rounds) {
        this.winner = winner;
        this.rounds = rounds;
    }

    @Override
    public String toString() {
        return "Winner: " + winner + ", Rounds: " + rounds;
    }
}