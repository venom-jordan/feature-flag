package com.Switchly.api.Service;

import com.Switchly.api.Exception.NotFoundException;
import com.Switchly.api.Model.Organization;
import com.Switchly.api.Model.Project;
import com.Switchly.api.Repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.UUID;


@Service
public class ProjectService {
    private final OrganizationService organizationService;
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository,OrganizationService organizationService){
        this.projectRepository=projectRepository;
        this.organizationService=organizationService;
    }

    public Project create(UUID organizationId, String name){
        Organization organization=organizationService.getOrganizationById(organizationId);
        Project project=new Project(UUID.randomUUID(),organization.getId(),name);
        return projectRepository.save(project);
    }

    public Project getByProjectId(UUID id){
        return projectRepository.findById(id).orElseThrow(()->new NotFoundException("project"+id+"not found"));

    }

    public List<Project> getAllProjectForOrganization(UUID id){
        return projectRepository.findByOrganizationId(id);
    }





}
