package com.github.CaioPiatto.ms.restaurante.controller;

import com.github.CaioPiatto.ms.restaurante.DTO.RestauranteDTO;
import com.github.CaioPiatto.ms.restaurante.entities.Restaurante;
import com.github.CaioPiatto.ms.restaurante.service.RestauranteService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/restaurantes")
public class RestauranteController {
    @Autowired
    private RestauranteService service;

    @PostMapping
    public ResponseEntity<Restaurante> criar(@RequestBody @Valid RestauranteDTO dto) {
        Restaurante restaurante = new Restaurante();
        BeanUtils.copyProperties(dto, restaurante);
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(restaurante));
    }

    @GetMapping
    public List<Restaurante> listar() {
        return service.listarTodos();
    }
}
