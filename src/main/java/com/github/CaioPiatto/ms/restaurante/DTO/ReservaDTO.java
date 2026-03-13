package com.github.CaioPiatto.ms.restaurante.DTO;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record ReservaDTO(
        @NotNull @FutureOrPresent LocalDate dataReserva,
        @NotBlank @Size(min = 3, max = 100) String nomeCliente,
        @NotNull @Min(1) Integer qtdPessoas,
        @NotNull Long restauranteId
) { }
