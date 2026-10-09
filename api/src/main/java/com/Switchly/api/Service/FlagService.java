package com.Switchly.api.Service;


import com.Switchly.api.Exception.ConflictException;
import com.Switchly.api.Exception.NotFoundException;
import com.Switchly.api.Model.Flag;
import com.Switchly.api.Model.Project;
import com.Switchly.api.Repository.FlagRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class FlagService {
    private final ProjectService projectService;
    private final FlagRepository flagRepository;

    public FlagService(ProjectService projectService, FlagRepository flagRepository){
        this.projectService=projectService;
        this.flagRepository=flagRepository;
    }
    public Flag create(UUID projectId,String key,String name){
        Project project=projectService.getByProjectId(projectId);

        if(flagRepository.existsByProjectIdandKey(projectId,key)){
            throw new ConflictException( "flag with project id "+projectId +"and key"+key+"already exists");
        }

        Flag flag=new Flag(UUID.randomUUID(),project.getOrganizationId(),project.getId(),key,name,false);
        return flagRepository.save(flag);
    }

    public Flag getFlagById(UUID flagId){
        return flagRepository.getFlagById(flagId).orElseThrow(()->new NotFoundException("flag with flag id"+flagId+"not found "));

    }

    public List<Flag> findAllFlagsForProjectId(UUID projectId){
        projectService.getByProjectId(projectId);
         return flagRepository.getAllFlagForProjectId(projectId);
    }

    public Flag setEnabled(UUID flagId,boolean enabled){
        Flag flag=getFlagById(flagId);
        flag.setEnabled(enabled);
        return flagRepository.save(flag);
    }

    public void deleteFlagById(UUID flagId){
        flagRepository.getFlagById(flagId).orElseThrow(()->new NotFoundException("flag not found for id"+flagId));
        flagRepository.deleteFlagById(flagId);
    }




    
}
