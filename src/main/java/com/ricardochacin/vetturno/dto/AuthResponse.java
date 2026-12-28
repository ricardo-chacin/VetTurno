package com.ricardochacin.vetturno.dto;

public record AuthResponse(
        String token,
        String tipo
) {
}