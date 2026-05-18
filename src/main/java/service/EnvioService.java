package com.accesodatos.heteroevaluable5.service;

import com.accesodatos.heteroevaluable5.model.Envio;
import com.accesodatos.heteroevaluable5.model.Solicitud;
import com.accesodatos.heteroevaluable5.repository.EnvioRepository;
import com.accesodatos.heteroevaluable5.repository.SolicitudRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class EnvioService {

    private final EnvioRepository envioRepository;
    private final SolicitudRepository solicitudRepository;

    public EnvioService(EnvioRepository envioRepository, SolicitudRepository solicitudRepository) {
        this.envioRepository = envioRepository;
        this.solicitudRepository = solicitudRepository;
    }

    // GET con filtros
    public List<Envio> filtrar(
            String dni,
            String nombre,
            String telOrigen,
            String telDestino,
            String fechaInicio,
            String fechaFin
    ) {

        List<Envio> lista = envioRepository.findAll();

        return lista.stream()
                .filter(e
                        -> dni == null
                || e.getSolicitud().getSolicitanteDni().equals(dni)
                )
                .filter(e
                        -> nombre == null
                || e.getSolicitud().getSolicitanteNombre().equals(nombre)
                )
                .filter(e
                        -> telOrigen == null
                || e.getSolicitud().getOrigenTelefono().equals(telOrigen)
                )
                .filter(e
                        -> telDestino == null
                || e.getSolicitud().getDestinoTelefono().equals(telDestino)
                )
                .filter(e -> {

                    if (fechaInicio == null || fechaFin == null) {
                        return true;
                    }

                    LocalDate inicio = LocalDate.parse(fechaInicio);

                    LocalDate fin = LocalDate.parse(fechaFin);

                    return !e.getFechaCreacion().isBefore(inicio)
                            && !e.getFechaCreacion().isAfter(fin);
                })
                .toList();
    }

    // POST
    public String crearEnvioDesdeSolicitud(Solicitud solicitud) {
        Solicitud s = solicitudRepository.save(solicitud);

        Envio envio = new Envio();
        envio.setCodigo(UUID.randomUUID().toString());
        envio.setFechaCreacion(LocalDate.now());
        envio.setSolicitud(s);

        envioRepository.save(envio);

        return envio.getCodigo();
    }

    // PUT actualizar destinatario
    public Envio actualizarDestinatario(String codigo, String nuevoDestino, String nuevaCiudad, String nuevoContacto, String nuevoTelefono) {
        Envio envio = envioRepository.findByCodigo(codigo);

        envio.getSolicitud().setDestinoDireccion(nuevoDestino);
        envio.getSolicitud().setDestinoCiudad(nuevaCiudad);
        envio.getSolicitud().setDestinoContacto(nuevoContacto);
        envio.getSolicitud().setDestinoTelefono(nuevoTelefono);

        return envioRepository.save(envio);
    }

    // DELETE por codigo
    @Transactional
    public void deleteByCodigo(String codigo) {
        Envio envio = envioRepository.findByCodigo(codigo);
        if (envio != null) {
            envioRepository.delete(envio);
        }
    }

    // GET todos
    public List<Envio> getAllEnvios() {
        return envioRepository.findAll();
    }
}
