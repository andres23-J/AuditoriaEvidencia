package com.auditoria.Auditoriaevi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.auditoria.Auditoriaevi.model.Auditoria;

public interface AuditoriaRepository extends JpaRepository<Auditoria, Long> {
}