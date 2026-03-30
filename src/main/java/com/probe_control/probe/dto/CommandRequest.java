package com.probe_control.probe.dto;
import java.util.List;

import com.probe_control.probe.model.Position;

public class CommandRequest {
    private int x;
    private int y;
    private String direction;
    private String commands;
    private int gridWidth;
    private int gridHeight;
    private List<Position> obstacles;
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	public String getDirection() {
		return direction;
	}
	public void setDirection(String direction) {
		this.direction = direction;
	}
	public String getCommands() {
		return commands;
	}
	public void setCommands(String commands) {
		this.commands = commands;
	}
	public int getGridWidth() {
		return gridWidth;
	}
	public void setGridWidth(int gridWidth) {
		this.gridWidth = gridWidth;
	}
	public int getGridHeight() {
		return gridHeight;
	}
	public void setGridHeight(int gridHeight) {
		this.gridHeight = gridHeight;
	}
	public List<Position> getObstacles() {
		return obstacles;
	}
	public void setObstacles(List<Position> obstacles) {
		this.obstacles = obstacles;
	}

  
}