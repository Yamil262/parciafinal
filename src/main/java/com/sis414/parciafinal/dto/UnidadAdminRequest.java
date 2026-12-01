package com.sis414.parciafinal.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Datos de entrada para crear o modificar: unidad administrativa.
 * Los campos que forman la clave solo se usan al crear; al modificar se toman de la URL.
 */
public record UnidadAdminRequest(
        @Size(max = 5) String unidad,
        @NotBlank @Size(max = 120) String descrip,
        @Size(max = 20) String ciudad,
        @Schema(description = "Estado de la unidad (ESTADOUNI). Solo se admite 1", allowableValues = {"1"}, defaultValue = "1", example = "1")
        @Min(value = 1, message = "estadoUni solo puede ser 1") @Max(value = 1, message = "estadoUni solo puede ser 1") Integer estadoUni
) {
}
