package com.github.CaioPiatto.ms.restaurante.repository;

import com.github.CaioPiatto.ms.restaurante.entities.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}
