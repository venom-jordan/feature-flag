package com.Switchly.api.Service;

import com.Switchly.api.Exception.NotFoundException;
import com.Switchly.api.Model.Environment;
import com.Switchly.api.Model.Organization;
import com.Switchly.api.Model.Project;
import com.Switchly.api.Repository.EnvironmentRepository;
import com.Switchly.api.Repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class ProjectService {

    private static final List<String> DEFAULT_ENVIRONMENTS = List.of("dev", "staging", "prod");

    private final OrganizationService organizationService;
    private final ProjectRepository projectRepository;
    private final EnvironmentRepository environmentRepository;

    public ProjectService(OrganizationService organizationService,
                          ProjectRepository projectRepository,
                          EnvironmentRepository environmentRepository) {
        this.organizationService = organizationService;
        this.projectRepository = projectRepository;
        this.environmentRepository = environmentRepository;
    }

    public Project create(UUID organizationId, String name) {
        Organization organization = organizationService.getById(organizationId);  // 404 if it doesn't exist
        Project project = projectRepository.save(new Project(UUID.randomUUID(), organization.getId(), name));

        for (String key : DEFAULT_ENVIRONMENTS) {
            environmentRepository.save(new Environment(UUID.randomUUID(), project.getOrganizationId(), project.getId(), key));
        }
        return project;
    }

    public Project getById(UUID id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Project " + id + " not found"));
    }

    public List<Project> getAllForOrganization(UUID organizationId) {
        organizationService.getById(organizationId);  // 404 if it doesn't exist
        return projectRepository.findByOrganizationId(organizationId);
    }

    public List<Environment> getEnvironments(UUID projectId) {
        getById(projectId);  // 404 if it doesn't exist
        return environmentRepository.findByProjectId(projectId).stream()
                .sorted(Comparator.comparing(environment -> DEFAULT_ENVIRONMENTS.indexOf(environment.getKey())))
                .toList();
    }
}