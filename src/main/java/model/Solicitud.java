package com.accesodatos.heteroevaluable5.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String solicitanteDni;
    private String solicitanteNombre;
    private String solicitanteTelefono;

    private String origenDireccion;
    private String origenCiudad;
    private String origenContacto;
    private String origenTelefono;

    private String destinoDireccion;
    private String destinoCiudad;
    private String destinoContacto;
    private String destinoTelefono;

    private String tipoMercancia;
    private double peso;
    private int numeroBultos;
    private double anchura;
    private double longitud;
    private double altura;
}
