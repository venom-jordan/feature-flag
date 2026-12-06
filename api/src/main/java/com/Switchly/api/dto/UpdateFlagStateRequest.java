package com.Switchly.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateFlagStateRequest(@NotNull boolean enabled) {
}
