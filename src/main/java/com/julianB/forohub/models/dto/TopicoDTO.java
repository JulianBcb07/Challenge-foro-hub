package com.julianB.forohub.models.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record TopicoDTO(

        @NotBlank(message = "Este campo no debe estar vacio")
        String titulo,

        @NotBlank(message = "Este campo no debe estar vacio")
        String mensaje,

        @NotBlank(message = "Este campo no debe estar vacio")
        String autor,

        @NotBlank(message = "Este campo no debe estar vacio")
        String curso,

        @Future
        LocalDateTime fechaCreacion

) {
}
