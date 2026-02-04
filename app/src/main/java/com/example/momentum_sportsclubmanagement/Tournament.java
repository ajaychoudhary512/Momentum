package com.example.momentum_sportsclubmanagement;

public class Tournament {

    String name;
    String sport;
    int teams;

    public Tournament(String name, String sport, int teams) {
        this.name = name;
        this.sport = sport;
        this.teams = teams;
    }

    public String getName() {
        return name;
    }

    public String getSport() {
        return sport;
    }

    public int getTeams() {
        return teams;
    }
}
