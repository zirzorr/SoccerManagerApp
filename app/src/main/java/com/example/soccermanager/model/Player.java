package com.example.soccermanager.model;
public class Player implements SoccerEntity {
    private String name, position, team;
    public Player(String name, String position, String team) {
        this.name = name; this.position = position; this.team = team;
    }
    @Override public String getId() { return position + " @ " + team; }
    @Override public String getName() { return name; }
}