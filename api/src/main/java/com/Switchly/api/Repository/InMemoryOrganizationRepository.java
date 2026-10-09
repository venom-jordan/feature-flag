package com.Switchly.api.Repository;


import com.Switchly.api.Model.Organization;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryOrganizationRepository implements OrganizationRepository{
    private final Map<UUID, Organization> store=new ConcurrentHashMap<>();

    @Override
    public Organization save(Organization organization){
        store.put(organization.getId(),organization);
        return organization;
    }

    @Override
    public Optional<Organization> findOrganizationById(UUID id){
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Organization> findAll(){
        return new ArrayList<>(store.values());
    }
}
