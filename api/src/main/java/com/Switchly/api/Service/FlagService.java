package com.Switchly.api.Service;

import com.Switchly.api.dto.FlagResponse;
import com.Switchly.api.Exception.ConflictException;
import com.Switchly.api.Exception.NotFoundException;
import com.Switchly.api.Model.Environment;
import com.Switchly.api.Model.Flag;
import com.Switchly.api.Model.FlagEnvironmentState;
import com.Switchly.api.Model.Project;
import com.Switchly.api.Repository.FlagEnvironmentStateRepository;
import com.Switchly.api.Repository.FlagRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class FlagService {

    private final ProjectService projectService;
    private final FlagRepository flagRepository;
    private final FlagEnvironmentStateRepository stateRepository;

    public FlagService(ProjectService projectService,
                       FlagRepository flagRepository,
                       FlagEnvironmentStateRepository stateRepository) {
        this.projectService = projectService;
        this.flagRepository = flagRepository;
        this.stateRepository = stateRepository;
    }

    public FlagResponse create(UUID projectId, String key, String name) {
        Project project = projectService.getById(projectId);  // 404 if it doesn't exist

        if (flagRepository.existsByProjectIdAndKey(projectId, key)) {
            throw new ConflictException("A flag with key '" + key + "' already exists in this project");
        }

        Flag flag = flagRepository.save(new Flag(UUID.randomUUID(), project.getOrganizationId(), project.getId(), key, name));

        // One switch per environment, all OFF. A new flag is never accidentally live.
        for (Environment environment : projectService.getEnvironments(projectId)) {
            stateRepository.save(new FlagEnvironmentState(
                    UUID.randomUUID(), flag.getOrganizationId(), flag.getId(), environment.getId(), false));
        }
        return toResponse(flag);
    }

    public FlagResponse getById(UUID id) {
        return toResponse(findFlag(id));
    }

    public List<FlagResponse> getAllForProject(UUID projectId) {
        projectService.getById(projectId);  // 404 if it doesn't exist
        List<FlagResponse> responses = new ArrayList<>();
        for (Flag flag : flagRepository.findByProjectId(projectId)) {
            responses.add(toResponse(flag));
        }
        return responses;
    }

    public FlagResponse setEnabled(UUID flagId, UUID environmentId, boolean enabled) {
        Flag flag = findFlag(flagId);  // 404 if the flag doesn't exist
        FlagEnvironmentState state = stateRepository.findByFlagIdAndEnvironmentId(flagId, environmentId)
                .orElseThrow(() -> new NotFoundException("Environment " + environmentId + " not found for flag " + flagId));

        state.setEnabled(enabled);
        stateRepository.save(state);
        return toResponse(flag);
    }

    private Flag findFlag(UUID id) {
        return flagRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Flag " + id + " not found"));
    }

    // Builds what the API returns: the flag, plus its switch in every environment (dev, staging, prod).
    private FlagResponse toResponse(Flag flag) {
        List<FlagEnvironmentState> states = stateRepository.findByFlagId(flag.getId());
        List<FlagResponse.EnvironmentState> environments = new ArrayList<>();

        for (Environment environment : projectService.getEnvironments(flag.getProjectId())) {
            for (FlagEnvironmentState state : states) {
                if (state.getEnvironmentId().equals(environment.getId())) {
                    environments.add(new FlagResponse.EnvironmentState(environment.getId(), environment.getKey(), state.isEnabled()));
                }
            }
        }
        return new FlagResponse(flag.getId(), flag.getProjectId(), flag.getKey(), flag.getName(), environments);
    }
}