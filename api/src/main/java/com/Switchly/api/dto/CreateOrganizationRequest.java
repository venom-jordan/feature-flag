package com.Switchly.api.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateOrganizationRequest (@NotBlank String name){
}
