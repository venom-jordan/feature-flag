package com.Switchly.api.Repository;

import com.Switchly.api.Model.Project;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProjectRepository {
    Project save(Project project);

    Optional<Project> findProjectById(UUID id);

    List<Project> findProjectByOrganizationId(UUID id);
}
