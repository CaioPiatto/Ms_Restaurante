package com.github.CaioPiatto.ms.restaurante.controller;

import com.github.CaioPiatto.ms.restaurante.entities.Reserva;
import com.github.CaioPiatto.ms.restaurante.repository.ReservaRepository;
import com.github.CaioPiatto.ms.restaurante.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    private ReservaService service;

    @PostMapping("/{restauranteID}")
    @ResponseStatus(HttpStatus.CREATED)
    public Reserva agendar(@PathVariable Long restauranteId, @Valid @RequestBody Reserva reserva) {
        return service.salvar(restauranteId, reserva);
    }

}
