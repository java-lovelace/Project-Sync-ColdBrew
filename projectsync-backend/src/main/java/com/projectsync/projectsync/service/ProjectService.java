package com.projectsync.projectsync.service;

import com.projectsync.projectsync.dao.ProjectRepository;
import com.projectsync.projectsync.model.Project;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Le indica a Spring que esta clase es un Servicio y que debe gestionarla
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    public List<Project> getAllProjects() {
        // Llama al metodo findAll() que heredamos del JpaRepository
        return projectRepository.findAll();
    }

    public Optional<Project> getProjectById(Long id) {
        // Llama al metodo findById() que heredamos del JpaRepository
        return projectRepository.findById(id);
    }

    public Project createProject(Project project) {
        // Llama al metodo save() que heredamos del JpaRepository
        return projectRepository.save(project);
    }

    public Optional<Project> updateProject(Long id, Project projectDetails) {
        // Primero, buscamos el proyecto por su ID.
        return projectRepository.findById(id).map(existingProject -> {
            // Si el proyecto existe, actualizamos sus campos con los nuevos datos
            existingProject.setName(projectDetails.getName());
            existingProject.setStatus(projectDetails.getStatus());
            existingProject.setDescription(projectDetails.getDescription());
            existingProject.setResponsiblePerson(projectDetails.getResponsiblePerson());
            // Guardamos el proyecto actualizado en la base de datos
            return projectRepository.save(existingProject);
        });
    }

    public boolean deleteProject(Long id) {
        // Verificamos si el proyecto existe antes de intentar borrarlo
        return projectRepository.findById(id).map(project -> {
            projectRepository.delete(project);
            return true; // El proyecto existía y fue borrado
        }).orElse(false); // El proyecto no existía
    }
}
