package com.probe_control.probe.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.probe_control.probe.dto.CommandRequest;
import com.probe_control.probe.dto.CommandResponse;
import com.probe_control.probe.service.ProbeService;

@RestController
@RequestMapping("/api/probe")
public class ProbeController {

    @Autowired
    private ProbeService probeService;

    @PostMapping("/move")
    public ResponseEntity<CommandResponse> move(@RequestBody CommandRequest request) {
        return ResponseEntity.ok(probeService.execute(request));
    }
}