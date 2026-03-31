package com.probe_control.probe.service;

import org.springframework.stereotype.Service;

import com.probe_control.probe.dto.CommandRequest;
import com.probe_control.probe.dto.CommandResponse;
import com.probe_control.probe.exception.InvalidCommandException;
import com.probe_control.probe.model.Direction;
import com.probe_control.probe.model.Position;
import com.probe_control.probe.model.Probe;
import com.probe_control.probe.util.Grid;

import java.util.*;

@Service
public class ProbeService {

    public CommandResponse execute(CommandRequest request) {
        
        if (request.getCommands() == null || request.getCommands().isEmpty()) {
            throw new InvalidCommandException("Commands cannot be empty");
        }

       
        if (request.getDirection() == null) {
            throw new InvalidCommandException("Direction cannot be null");
        }

        Direction direction;
        try {
            direction = Direction.valueOf(request.getDirection().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidCommandException("Invalid direction: " + request.getDirection());
        }

        
        Probe probe = new Probe(
                new Position(request.getX(), request.getY()),
                direction
        );

        
        Grid grid = new Grid(
                request.getGridWidth(),
                request.getGridHeight(),
                request.getObstacles()
        );

        
        Set<Position> visitedSet = new LinkedHashSet<>();

        visitedSet.add(new Position(
                probe.getPosition().getX(),
                probe.getPosition().getY()
        ));

        
        for (char command : request.getCommands().toCharArray()) {

            Position old = new Position(
                    probe.getPosition().getX(),
                    probe.getPosition().getY()
            );

            switch (command) {
                case 'F' -> probe.moveForward();
                case 'B' -> probe.moveBackward();
                case 'L' -> probe.turnLeft();
                case 'R' -> probe.turnRight();
                default -> throw new InvalidCommandException("Invalid command: " + command);
            }

            
            if (!grid.isValid(probe.getPosition()) || grid.isObstacle(probe.getPosition())) {
                probe = new Probe(old, probe.getDirection()); 
                continue;
            }

          
            visitedSet.add(new Position(
                    probe.getPosition().getX(),
                    probe.getPosition().getY()
            ));
        }

      
        List<Position> visitedList = new ArrayList<>(visitedSet);

        
        CommandResponse response = new CommandResponse();
        response.setFinalX(probe.getPosition().getX());
        response.setFinalY(probe.getPosition().getY());
        response.setDirection(probe.getDirection().name());
        response.setVisited(visitedList);

        return response;
    }
}