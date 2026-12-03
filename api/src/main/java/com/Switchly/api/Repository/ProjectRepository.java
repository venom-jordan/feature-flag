package com.Switchly.api.Repository;

import com.Switchly.api.Model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProjectRepository extends JpaRepository<Project,UUID> {
    List<Project> findByOrganizationId(UUID organizationId);
}
