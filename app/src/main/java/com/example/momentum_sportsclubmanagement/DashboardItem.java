package com.example.momentum_sportsclubmanagement;

public class DashboardItem {

    private int image;
    private String title;

    public DashboardItem(int image, String title) {
        this.image = image;
        this.title = title;
    }

    public int getImage() {
        return image;
    }

    public String getTitle() {
        return title;
    }
}
