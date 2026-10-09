package com.Switchly.api.Repository;

import com.Switchly.api.Model.Organization;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrganizationRepository {
     Organization save(Organization organization);

    Optional<Organization> findOrganizationById(UUID id);

    List<Organization> findAll();
}
