package com.Switchly.api.Controller;


import com.Switchly.api.Model.Flag;
import com.Switchly.api.Service.FlagService;
import com.Switchly.api.dto.CreateFlagRequest;
import com.Switchly.api.dto.UpdateFlagStateRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class FlagController {
    FlagService flagService;

     public FlagController(FlagService flagService){
         this.flagService=flagService;
     }
     @PostMapping("/projects/{projectId}/flags")
     @ResponseStatus(HttpStatus.CREATED)
     public Flag create(@PathVariable UUID projectId, @Valid @RequestBody CreateFlagRequest request){
         return flagService.create(projectId,request.key(),request.name());
     }
     @GetMapping("/projects/{projectId}/flags")
     public List<Flag> getAllFlagsForProjectId(@PathVariable  UUID projectId){
        return flagService.findAllFlagsForProjectId(projectId);
     }

     @GetMapping("/flags/{flagId}")
    public Flag getFlagById(@PathVariable UUID flagId){
         return flagService.getFlagById(flagId);
     }

     @PutMapping("/flags/{flagId}/state")
    public Flag setState(@PathVariable UUID flagId,@Valid @RequestBody UpdateFlagStateRequest request){
         return flagService.setEnabled(flagId, request.state());
     }

     @DeleteMapping("/flags/{flagId}")
     @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFlagById(@PathVariable UUID flagId){
         flagService.deleteFlagById(flagId);
     }



}
