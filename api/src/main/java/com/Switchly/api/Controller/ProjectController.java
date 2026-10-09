package com.Switchly.api.Controller;


import com.Switchly.api.Model.Project;
import com.Switchly.api.Service.ProjectService;
import com.Switchly.api.dto.CreateProjectRequest;
import jakarta.validation.Valid;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class ProjectController {
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService){
        this.projectService=projectService;
    }

    @PostMapping("/orgs/{orgId}/projects")
    @ResponseStatus(HttpStatus.CREATED)
    public Project create(@PathVariable UUID orgId, @Valid @RequestBody @NonNull CreateProjectRequest request){
        return projectService.create(orgId,request.name());
    }

    @GetMapping("/orgs/{orgId}/projects")
    public List<Project> getAllProjectForOrganization( @PathVariable UUID orgId){
        return projectService.getAllProjectForOrganization(orgId);
    }

    @GetMapping("/orgs/{orgId}/projects/{projectId}")
    public Project getProjectById( @PathVariable UUID projectId){

        return projectService.getByProjectId(projectId);
    }
}
