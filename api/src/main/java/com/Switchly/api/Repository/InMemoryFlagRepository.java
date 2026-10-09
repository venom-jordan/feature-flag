package com.Switchly.api.Repository;

import com.Switchly.api.Model.Flag;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;


@Repository
public class InMemoryFlagRepository implements FlagRepository{
    private Map<UUID, Flag> store =new ConcurrentHashMap<>();

    @Override
    public Flag save(Flag flag){
        store.put(flag.getId(),flag);
        return flag;
    }

    @Override
    public Optional<Flag> getFlagById(UUID flagId){
        return Optional.ofNullable(store.get(flagId));
    }

    @Override
    public List<Flag> getAllFlagForProjectId(UUID projectId){
        return store.values().stream().filter(flag -> flag.getProjectId().equals(projectId)) .toList();
    }

    @Override
    public boolean existsByProjectIdandKey(UUID projectId,String key){
       return  store.values().stream().anyMatch(flag->flag.getProjectId().equals(projectId)&&flag.getKey().equals(key));

    }

    @Override
    public void deleteFlagById(UUID id){
        store.remove(id);
    }

}
