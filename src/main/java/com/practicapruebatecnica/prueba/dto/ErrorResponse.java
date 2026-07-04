package com.practicapruebatecnica.prueba.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime fecha,
        String mensaje
) {}