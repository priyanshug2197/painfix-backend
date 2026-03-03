package com.painfix.repository;

import com.painfix.model.PainSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PainSessionRepository extends JpaRepository<PainSession, Long> {
}
