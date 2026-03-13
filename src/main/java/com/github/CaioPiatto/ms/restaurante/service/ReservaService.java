package com.github.CaioPiatto.ms.restaurante.service;

import com.github.CaioPiatto.ms.restaurante.entities.Reserva;
import com.github.CaioPiatto.ms.restaurante.entities.Restaurante;
import com.github.CaioPiatto.ms.restaurante.repository.ReservaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReservaService {
    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private ReservaRepository restauranteRepository;

    public Reserva salvar(Long restauranteId, Reserva reserva) {
        Restaurante restaurante = restauranteRepository.findById(restauranteId)
                .orElseThrow(() -> new RuntimeException("Restaurante não encontrado")).getRestaurante();
        reserva.setRestaurante(restaurante);
        return reservaRepository.save(reserva);
    }
}
