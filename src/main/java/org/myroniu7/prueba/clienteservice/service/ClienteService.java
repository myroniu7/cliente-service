package org.myroniu7.prueba.clienteservice.service;

import lombok.extern.slf4j.Slf4j;
import org.myroniu7.prueba.clienteservice.model.Cliente;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ClienteService {
    
    // Cliente mockeado para cédula 23445322
    private static final String CEDULA_MOCK = "23445322";
    private static final Cliente CLIENTE_MOCK = new Cliente(
        "Juan", 
        "Carlos", 
        "Pérez", 
        "Gómez", 
        "3001234567", 
        "Calle 123 # 45-67", 
        "Bogotá"
    );
    
    public Cliente consultarCliente(String tipoDocumento, String numeroDocumento) {
        log.info("Consultando cliente - Tipo: {}, Número: {}", tipoDocumento, numeroDocumento);
        
        // Validar que sea cédula (C) y número específico
        if (!"C".equals(tipoDocumento) || !CEDULA_MOCK.equals(numeroDocumento)) {
            log.warn("Cliente no encontrado - Tipo: {}, Número: {}", tipoDocumento, numeroDocumento);
            return null;
        }
        
        log.info("Cliente encontrado: {} {}", CLIENTE_MOCK.getPrimerNombre(), CLIENTE_MOCK.getPrimerApellido());
        return CLIENTE_MOCK;
    }
}