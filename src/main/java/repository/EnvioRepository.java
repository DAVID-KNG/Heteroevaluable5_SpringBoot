package com.accesodatos.heteroevaluable5.repository;

import com.accesodatos.heteroevaluable5.model.Envio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnvioRepository extends JpaRepository<Envio, Long> {

    Envio findByCodigo(String codigo);

    void deleteByCodigo(String codigo);
}