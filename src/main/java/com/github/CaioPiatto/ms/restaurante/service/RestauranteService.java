package com.github.CaioPiatto.ms.restaurante.service;

import com.github.CaioPiatto.ms.restaurante.entities.Restaurante;
import com.github.CaioPiatto.ms.restaurante.repository.RestauranteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestauranteService {
    @Autowired
    private RestauranteRepository repository;

    public Restaurante salvar(Restaurante restaurante) {
        return repository.save(restaurante);
    }

    public List<Restaurante> listarTodos() {
        return repository.findAll();
    }
}