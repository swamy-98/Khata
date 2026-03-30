package com.probe_control.probe.service;

import org.springframework.stereotype.Service;

import com.probe_control.probe.dto.CommandRequest;
import com.probe_control.probe.dto.CommandResponse;
import com.probe_control.probe.exception.InvalidCommandException;
import com.probe_control.probe.model.Direction;
import com.probe_control.probe.model.Position;
import com.probe_control.probe.model.Probe;
import com.probe_control.probe.util.Grid;

import java.util.ArrayList;
import java.util.List;

import java.util.*;

@Service
public class ProbeService {

    public CommandResponse execute(CommandRequest request) {

        if (request.getCommands() == null || request.getCommands().isEmpty()) {
            throw new InvalidCommandException("Commands cannot be empty");
        }

        Probe probe = new Probe(
                new Position(request.getX(), request.getY()),
                Direction.valueOf(request.getDirection().toUpperCase())
        );

        Grid grid = new Grid(
                request.getGridWidth(),
                request.getGridHeight(),
                request.getObstacles()
        );

        // ✅ Use LinkedHashSet (maintains order + removes duplicates)
        Set<Position> visitedSet = new LinkedHashSet<>();

        // Add initial position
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

            // ❌ If invalid move → rollback
            if (!grid.isValid(probe.getPosition()) || grid.isObstacle(probe.getPosition())) {
                probe = new Probe(old, probe.getDirection());
                continue;
            }

            // ✅ Add position (duplicates automatically ignored)
            visitedSet.add(new Position(
                    probe.getPosition().getX(),
                    probe.getPosition().getY()
            ));
        }

        // Convert Set → List for response
        List<Position> visitedList = new ArrayList<>(visitedSet);

        CommandResponse response = new CommandResponse();
        response.setFinalX(probe.getPosition().getX());
        response.setFinalY(probe.getPosition().getY());
        response.setDirection(probe.getDirection().name());
        response.setVisited(visitedList);

        return response;
    }
}