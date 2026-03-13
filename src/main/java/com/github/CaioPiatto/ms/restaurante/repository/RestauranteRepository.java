package com.github.CaioPiatto.ms.restaurante.repository;

import com.github.CaioPiatto.ms.restaurante.entities.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RestauranteRepository extends JpaRepository<Restaurante, Long> {
}
