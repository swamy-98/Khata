package com.probe_control.probe.dto;

import java.util.List;

import com.probe_control.probe.model.Position;

public class CommandResponse {
    private int finalX;
    private int finalY;
    private String direction;
    private List<Position> visited;
	public int getFinalX() {
		return finalX;
	}
	public void setFinalX(int finalX) {
		this.finalX = finalX;
	}
	public int getFinalY() {
		return finalY;
	}
	public void setFinalY(int finalY) {
		this.finalY = finalY;
	}
	public String getDirection() {
		return direction;
	}
	public void setDirection(String direction) {
		this.direction = direction;
	}
	public List<Position> getVisited() {
		return visited;
	}
	public void setVisited(List<Position> visited) {
		this.visited = visited;
	}

    // getters & setters
}