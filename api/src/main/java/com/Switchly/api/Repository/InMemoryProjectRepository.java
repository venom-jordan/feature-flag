package com.Switchly.api.Repository;


import com.Switchly.api.Model.Project;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryProjectRepository implements ProjectRepository{
    private final Map<UUID, Project> store =new ConcurrentHashMap<>();

    @Override
    public Project save(Project project){
        store.put(project.getId(),project);
        return project;
    }

    @Override
    public Optional<Project> findProjectById(UUID id){
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Project> findProjectByOrganizationId(UUID organizationId){
        return store.values().stream().filter(project -> project.getOrganizationId().equals(organizationId)).toList();
    }





}
