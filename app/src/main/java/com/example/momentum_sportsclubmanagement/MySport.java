package com.example.momentum_sportsclubmanagement;
public class MySport {
    private String teamName;
    private String sportType;

    public MySport(String teamName, String sportType) {
        this.teamName = teamName;
        this.sportType = sportType;
    }

    public String getTeamName() {
        return teamName;
    }

    public String getSportType() {
        return sportType;
    }
}


