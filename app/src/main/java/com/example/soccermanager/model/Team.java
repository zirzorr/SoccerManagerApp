package com.example.soccermanager.model;
public class Team implements SoccerEntity {
    private String name, country, league;
    public Team(String name, String country, String league) {
        this.name = name; this.country = country; this.league = league;
    }
    @Override public String getId() { return "League: " + league; }
    @Override public String getName() { return name; }
    public String getLeague() { return league; }
}