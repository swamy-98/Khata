package com.probe_control.probe.util;



import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.probe_control.probe.model.Position;

public class Grid {

    private int width;
    private int height;
    private Set<Position> obstacles;

    public Grid(int width, int height, List<Position> obstacles) {
        this.width = width;
        this.height = height;
        this.obstacles = obstacles != null ? new HashSet<>(obstacles) : new HashSet<>();
    }

    public boolean isValid(Position p) {
        return p.getX() >= 0 && p.getX() < width &&
               p.getY() >= 0 && p.getY() < height;
    }

    public boolean isObstacle(Position p) {
        return obstacles.contains(p);
    }
}