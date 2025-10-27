package com.projectsync.projectsync.dao;

import com.projectsync.projectsync.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Esta anotación le dice a Spring que esta es una interfaz de repositorio
public interface ProjectRepository extends JpaRepository<Project, Long> {
    // No necesitamos escribir ningún metodo aquí para el CRUD básico
    // Spring Data JPA crea la implementación por nosotros en tiempo de ejecucion

}
