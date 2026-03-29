package com.example.soccermanager.repository;
import com.example.soccermanager.model.SoccerEntity;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public abstract class Repository<T extends SoccerEntity> {
    protected List<T> items = new ArrayList<>();
    public void add(T item) { items.add(item); }
    public List<T> getAll() { return new ArrayList<>(items); }

    // Requirement: Lambda filtering using Stream API
    public List<T> filter(Predicate<T> predicate) {
        return items.stream().filter(predicate).collect(Collectors.toList());
    }
}
