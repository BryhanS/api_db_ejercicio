package com.example.api.bd.repository;

import com.example.api.bd.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AlumnoRepository extends JpaRepository<Alumno, UUID> {
}
