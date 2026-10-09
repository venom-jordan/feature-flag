package com.Switchly.api.Service;

import com.Switchly.api.Exception.NotFoundException;
import com.Switchly.api.Model.Organization;
import com.Switchly.api.Repository.OrganizationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static com.Switchly.api.Repository.OrganizationRepository.*;


@Service
public class OrganizationService {
    private final OrganizationRepository organizationRepository;

    OrganizationService(OrganizationRepository organizationRepository){
        this.organizationRepository=organizationRepository;
    }

    public Organization create(String name){
        Organization organization=new Organization(UUID.randomUUID(),name);
        return organizationRepository.save(organization);
    }

    public Organization getOrganizationById(UUID id){
        return organizationRepository.findOrganizationById(id).orElseThrow(()->new NotFoundException("Organization" + id+ "not found"));
    }

    public List<Organization> getAll(){
        return organizationRepository.findAll();
    }
}
