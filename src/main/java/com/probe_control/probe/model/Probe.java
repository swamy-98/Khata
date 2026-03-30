package com.probe_control.probe.model;



public class Probe {

    private Position position;
    private Direction direction;

    public Probe(Position position, Direction direction) {
        this.position = position;
        this.direction = direction;
    }

    public void moveForward() {
        switch (direction) {
            case NORTH -> position.setY(position.getY() + 1);
            case SOUTH -> position.setY(position.getY() - 1);
            case EAST -> position.setX(position.getX() + 1);
            case WEST -> position.setX(position.getX() - 1);
        }
    }

    public void moveBackward() {
        switch (direction) {
            case NORTH -> position.setY(position.getY() - 1);
            case SOUTH -> position.setY(position.getY() + 1);
            case EAST -> position.setX(position.getX() - 1);
            case WEST -> position.setX(position.getX() + 1);
        }
    }

    public void turnLeft() {
        switch (direction) {
            case NORTH -> direction = Direction.WEST;
            case WEST -> direction = Direction.SOUTH;
            case SOUTH -> direction = Direction.EAST;
            case EAST -> direction = Direction.NORTH;
        }
    }

    public void turnRight() {
        switch (direction) {
            case NORTH -> direction = Direction.EAST;
            case EAST -> direction = Direction.SOUTH;
            case SOUTH -> direction = Direction.WEST;
            case WEST -> direction = Direction.NORTH;
        }
    }

    public Position getPosition() { return position; }
    public Direction getDirection() { return direction; }
}