package com.accesodatos.heteroevaluable5.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Envio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigo;
    private LocalDate fechaCreacion;

    @OneToOne(cascade = CascadeType.REMOVE, orphanRemoval = true)
    private Solicitud solicitud;
}
