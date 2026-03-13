package com.github.CaioPiatto.ms.restaurante.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")

@Entity
@Table(name = "tb_reserva")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "data_reserva",nullable = false)
    private LocalDate dataReserva;

    @NotBlank
    @Size(min = 3, max = 100)
    @Column(name = "nome_cliente", nullable = false, length = 100)
    private String nomeCliente;

    @NotNull
    @Min(1)
    @Column(name = "qtdPessoas", nullable = false)
    private Integer qtdPessoas;

    @ManyToOne
    @JoinColumn(name = "restaurante_id", nullable = false)
    private Restaurante restaurante;
}
