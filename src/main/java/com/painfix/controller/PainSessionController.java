package com.painfix.controller;

import com.painfix.model.PainSession;
import com.painfix.service.PainSessionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pain-sessions")
public class PainSessionController {
    private final PainSessionService service;

    public PainSessionController(PainSessionService service) {
        this.service = service;
    }

    @PostMapping
    public PainSession create(@RequestBody PainSession session) {
        return service.save(session);
    }

    @GetMapping
    public List<PainSession> getAll() {
        return service.getAll();
    }
}
