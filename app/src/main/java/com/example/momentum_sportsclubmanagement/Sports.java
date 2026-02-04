package com.example.momentum_sportsclubmanagement;

public class Sports {
    String title, type, desc, status;
    int imageRes, members, teams, events;

    public Sports(String title, String type, String desc, String status, int imageRes,
                 int members, int teams, int events) {

        this.title = title;
        this.type = type;
        this.desc = desc;
        this.status = status;
        this.imageRes = imageRes;
        this.members = members;
        this.teams = teams;
        this.events = events;
    }
}
