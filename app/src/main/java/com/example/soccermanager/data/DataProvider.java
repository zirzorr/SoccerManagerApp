package com.example.soccermanager.data;
import com.example.soccermanager.model.*;
import java.util.*;

public class DataProvider {
    public static List<Team> createSampleTeams() {
        List<Team> l = new ArrayList<>();
        l.add(new Team("FC Barcelona", "Spain", "La Liga"));
        l.add(new Team("Manchester United", "England", "Premier League"));
        l.add(new Team("Bayern Munich", "Germany", "Bundesliga"));
        l.add(new Team("Juventus", "Italy", "Serie A"));
        l.add(new Team("Ajax Amsterdam", "Netherlands", "Eredivisie"));
        return l;
    }
    public static List<Player> createSamplePlayers() {
        List<Player> l = new ArrayList<>();
        l.add(new Player("Lionel Messi", "Forward", "FC Barcelona"));
        l.add(new Player("Cristiano Ronaldo", "Forward", "Juventus"));
        l.add(new Player("Kevin De Bruyne", "Midfielder", "Man City"));
        return l;
    }
    public static List<Match> createSampleMatches() {
        List<Match> l = new ArrayList<>();
        l.add(new Match("FC Barcelona", "Real Madrid", "2-1"));
        l.add(new Match("Juventus", "AC Milan", "1-1"));
        return l;
    }
}