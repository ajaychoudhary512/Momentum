
package com.example.momentum_sportsclubmanagement;

public class OwnSport {

    private String name;
    private String category;
    private int teamsCount;

    public OwnSport(String name, String category, int teamsCount) {
        this.name = name;
        this.category = category;
        this.teamsCount = teamsCount;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getTeamsCount() {
        return teamsCount;
    }
}
