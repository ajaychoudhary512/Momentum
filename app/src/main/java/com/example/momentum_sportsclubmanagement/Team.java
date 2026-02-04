package com.example.momentum_sportsclubmanagement;

public class Team {
    private final String name;
    private final String sport;
    private final String coach;
    private final int matches, members, wins, losses;

    public Team(String name, String sport, String coach,
                int matches, int members, int wins, int losses) {
        this.name = name;
        this.sport = sport;
        this.coach = coach;
        this.matches = matches;
        this.members = members;
        this.wins = wins;
        this.losses = losses;
    }

    public String getName() { return name; }
    public String getSport() { return sport; }
}
