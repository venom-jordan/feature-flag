package com.Switchly.api.Repository;

import com.Switchly.api.Model.Flag;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FlagRepository {
    Flag save(Flag flag);

    Optional<Flag> getFlagById(UUID id);

    List<Flag> getAllFlagForProjectId(UUID projectId);

    boolean existsByProjectIdandKey(UUID projectId,String key);

    void deleteFlagById(UUID id);

}
