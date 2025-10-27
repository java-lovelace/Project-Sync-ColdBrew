package com.projectsync.projectsync.service;

import com.projectsync.projectsync.model.Project;
import com.projectsync.projectsync.dao.ProjectRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private ProjectService projectService;

    private Project project1;
    private Project project2;

    @BeforeEach
    void setUp() {
        project1 = new Project();
        project1.setId(1L);
        project1.setName("Test Project 1");
        project1.setResponsiblePerson("John Doe");

        project2 = new Project();
        project2.setId(2L);
        project2.setName("Test Project 2");
        project2.setResponsiblePerson("Jane Smith");
    }

    @Test
    void testGetAllProjects() {
        when(projectRepository.findAll()).thenReturn(Arrays.asList(project1, project2));

        var projects = projectService.getAllProjects();

        assertNotNull(projects);
        assertEquals(2, projects.size());
        verify(projectRepository, times(1)).findAll();
    }

    @Test
    void testGetProjectById_WhenFound() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(project1));

        var foundProject = projectService.getProjectById(1L);

        assertTrue(foundProject.isPresent());
        assertEquals("Test Project 1", foundProject.get().getName());
        verify(projectRepository, times(1)).findById(1L);
    }

    @Test
    void testGetProjectById_WhenNotFound() {
        when(projectRepository.findById(99L)).thenReturn(Optional.empty());

        var foundProject = projectService.getProjectById(99L);

        assertFalse(foundProject.isPresent());
        verify(projectRepository, times(1)).findById(99L);
    }

    @Test
    void testCreateProject() {
        when(projectRepository.save(any(Project.class))).thenReturn(project1);

        Project newProject = new Project();
        newProject.setName("Test Project 1");

        var createdProject = projectService.createProject(newProject);

        assertNotNull(createdProject);
        assertEquals(1L, createdProject.getId());
        verify(projectRepository, times(1)).save(any(Project.class));
    }

    @Test
    void testUpdateProject_WhenFound() {
        Project updatedDetails = new Project();
        updatedDetails.setName("Updated Name");

        when(projectRepository.findById(1L)).thenReturn(Optional.of(project1));
        when(projectRepository.save(any(Project.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var result = projectService.updateProject(1L, updatedDetails);

        assertTrue(result.isPresent());
        assertEquals("Updated Name", result.get().getName());
        verify(projectRepository, times(1)).findById(1L);
        verify(projectRepository, times(1)).save(any(Project.class));
    }

    @Test
    void testUpdateProject_WhenNotFound() {
        Project updatedDetails = new Project();
        updatedDetails.setName("Updated Name");

        when(projectRepository.findById(99L)).thenReturn(Optional.empty());

        var result = projectService.updateProject(99L, updatedDetails);

        assertFalse(result.isPresent());
        verify(projectRepository, times(1)).findById(99L);
        verify(projectRepository, never()).save(any(Project.class));
    }

    @Test
    void testDeleteProject_WhenFound() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(project1));
        doNothing().when(projectRepository).delete(project1);

        boolean result = projectService.deleteProject(1L);

        assertTrue(result);
        verify(projectRepository, times(1)).findById(1L);
        verify(projectRepository, times(1)).delete(project1);
    }

    @Test
    void testDeleteProject_WhenNotFound() {
        when(projectRepository.findById(99L)).thenReturn(Optional.empty());

        boolean result = projectService.deleteProject(99L);

        assertFalse(result);
        verify(projectRepository, times(1)).findById(99L);
        verify(projectRepository, never()).delete(any(Project.class));
    }
}
