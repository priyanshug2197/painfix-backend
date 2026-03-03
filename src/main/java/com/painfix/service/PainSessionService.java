package com.painfix.service;

import com.painfix.model.PainSession;
import com.painfix.repository.PainSessionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PainSessionService {
    private final PainSessionRepository repo;

    public PainSessionService(PainSessionRepository repo) {
        this.repo = repo;
    }

    public PainSession save(PainSession session) {
        return repo.save(session);
    }

    public List<PainSession> getAll() {
        return repo.findAll();
    }
}
