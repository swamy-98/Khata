package com.probe_control.probe.service;

import com.probe_control.probe.dto.CommandRequest;
import com.probe_control.probe.dto.CommandResponse;
import com.probe_control.probe.exception.InvalidCommandException;
import com.probe_control.probe.model.Position;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProbeServiceTest {

    private ProbeService probeService = new ProbeService();


    @Test
    void shouldMoveForward_whenFacingNorth() {
        CommandRequest request = new CommandRequest();
        request.setX(0);
        request.setY(0);
        request.setDirection("NORTH");
        request.setCommands("F");
        request.setGridWidth(5);
        request.setGridHeight(5);

        CommandResponse response = probeService.execute(request);

        assertEquals(0, response.getFinalX());
        assertEquals(1, response.getFinalY());
    }

   
    @Test
    void shouldMoveBackward_whenFacingNorth() {
        CommandRequest request = new CommandRequest();
        request.setX(2);
        request.setY(2);
        request.setDirection("NORTH");
        request.setCommands("B");
        request.setGridWidth(5);
        request.setGridHeight(5);

        CommandResponse response = probeService.execute(request);

        assertEquals(2, response.getFinalX());
        assertEquals(1, response.getFinalY());
    }

  
    @Test
    void shouldTurnLeft_fromNorth() {
        CommandRequest request = new CommandRequest();
        request.setX(0);
        request.setY(0);
        request.setDirection("NORTH");
        request.setCommands("L");
        request.setGridWidth(5);
        request.setGridHeight(5);

        CommandResponse response = probeService.execute(request);

        assertEquals("WEST", response.getDirection());
    }


    @Test
    void shouldTurnRight_fromNorth() {
        CommandRequest request = new CommandRequest();
        request.setX(0);
        request.setY(0);
        request.setDirection("NORTH");
        request.setCommands("R");
        request.setGridWidth(5);
        request.setGridHeight(5);

        CommandResponse response = probeService.execute(request);

        assertEquals("EAST", response.getDirection());
    }

   
    @Test
    void shouldNotCrossBoundary() {
        CommandRequest request = new CommandRequest();
        request.setX(0);
        request.setY(0);
        request.setDirection("SOUTH");
        request.setCommands("F");
        request.setGridWidth(5);
        request.setGridHeight(5);

        CommandResponse response = probeService.execute(request);

        assertEquals(0, response.getFinalX());
        assertEquals(0, response.getFinalY());
    }


    @Test
    void shouldStopAtObstacle() {
        CommandRequest request = new CommandRequest();
        request.setX(1);
        request.setY(1);
        request.setDirection("NORTH");
        request.setCommands("F");
        request.setGridWidth(5);
        request.setGridHeight(5);

        List<Position> obstacles = new ArrayList<>();
        obstacles.add(new Position(1, 2));
        request.setObstacles(obstacles);

        CommandResponse response = probeService.execute(request);

        assertEquals(1, response.getFinalX());
        assertEquals(1, response.getFinalY());
    }

   
    @Test
    void shouldHandleMultipleCommands() {
        CommandRequest request = new CommandRequest();
        request.setX(1);
        request.setY(1);
        request.setDirection("EAST");
        request.setCommands("FLFRB");
        request.setGridWidth(5);
        request.setGridHeight(5);

        CommandResponse response = probeService.execute(request);

        assertEquals(1, response.getFinalX());
        assertEquals(2, response.getFinalY());
        assertEquals("EAST", response.getDirection());
    }

 
    @Test
    void shouldTrackVisitedPositions() {
        CommandRequest request = new CommandRequest();
        request.setX(0);
        request.setY(0);
        request.setDirection("EAST");
        request.setCommands("FF");
        request.setGridWidth(5);
        request.setGridHeight(5);

        CommandResponse response = probeService.execute(request);

        assertEquals(3, response.getVisited().size()); // (0,0), (1,0), (2,0)
    }

   
    @Test
    void shouldHandleInvalidDirection() {

        CommandRequest request = new CommandRequest();
        request.setX(0);
        request.setY(0);
        request.setDirection("UP"); // invalid
        request.setCommands("F");
        request.setGridWidth(5);
        request.setGridHeight(5);

        assertThrows(InvalidCommandException.class, () -> {
            probeService.execute(request);
        });
    }
}