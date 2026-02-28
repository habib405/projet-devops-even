package com.projet.ProjetCI.CD.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CheckInRequest {
    @NotNull private UUID registrationId;
}
