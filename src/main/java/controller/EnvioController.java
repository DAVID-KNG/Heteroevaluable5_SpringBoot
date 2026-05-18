package com.accesodatos.heteroevaluable5.controller;

import com.accesodatos.heteroevaluable5.model.Envio;
import com.accesodatos.heteroevaluable5.model.Solicitud;
import com.accesodatos.heteroevaluable5.dto.DestinoDTO;
import com.accesodatos.heteroevaluable5.service.EnvioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/envios")
public class EnvioController {

    private final EnvioService envioService;

    public EnvioController(EnvioService envioService) {
        this.envioService = envioService;
    }

    // GET con filtros
    @GetMapping("/get/todos")
    public List<Envio> getEnvios(
            @RequestParam(required = false) String dni,
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String telefonoOrigen,
            @RequestParam(required = false) String telefonoDestino,
            @RequestParam(required = false) String fechaInicio,
            @RequestParam(required = false) String fechaFin
    ) {

        return envioService.filtrar(
                dni,
                nombre,
                telefonoOrigen,
                telefonoDestino,
                fechaInicio,
                fechaFin
        );
    }

    // POST
    @PostMapping
    public String crearEnvio(@RequestBody Solicitud solicitud) {
        return envioService.crearEnvioDesdeSolicitud(solicitud);
    }

    // PUT actualizar destinatario
    @PutMapping("/{codigo}")
    public Envio actualizarDestino(
            @PathVariable String codigo,
            @RequestBody DestinoDTO dto
    ) {

        return envioService.actualizarDestinatario(
                codigo,
                dto.getDestinoDireccion(),
                dto.getDestinoCiudad(),
                dto.getDestinoContacto(),
                dto.getDestinoTelefono()
        );
    }

    // DELETE por codigo
    @DeleteMapping("/{codigo}")
    public void borrarEnvio(@PathVariable String codigo) {
        envioService.deleteByCodigo(codigo);
    }
}
