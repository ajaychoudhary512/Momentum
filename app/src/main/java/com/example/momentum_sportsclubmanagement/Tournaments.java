package com.example.momentum_sportsclubmanagement;

public class Tournaments {

    private String name;
    private String date;
    private String type;

    // Constructor
    public Tournaments(String name, String date, String type) {
        this.name = name;
        this.date = date;
        this.type = type;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getType() {
        return type;
    }

    // Setter methods (optional)
    public void setName(String name) {
        this.name = name;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setType(String type) {
        this.type = type;
    }
}
