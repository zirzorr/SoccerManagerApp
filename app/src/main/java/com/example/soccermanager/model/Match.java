package com.example.soccermanager.model;
public class Match implements SoccerEntity {
    private String home, away, score;
    public Match(String home, String away, String score) {
        this.home = home; this.away = away; this.score = score;
    }
    @Override public String getId() { return "Score: " + score; }
    @Override public String getName() { return home + " vs " + away; }
}