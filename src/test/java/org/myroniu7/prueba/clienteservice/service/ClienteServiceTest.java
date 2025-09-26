package org.myroniu7.prueba.clienteservice.service;

import lombok.extern.slf4j.Slf4j;
import org.myroniu7.prueba.clienteservice.model.Cliente;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest
class ClienteServiceTest {
    
    @Autowired
    private ClienteService clienteService;
    
    @Test
    void testConsultarClienteExistente() {
        log.info("Ejecutando test: Cliente existente");
        Cliente cliente = clienteService.consultarCliente("C", "23445322");
        
        assertNotNull(cliente);
        assertEquals("Juan", cliente.getPrimerNombre());
        assertEquals("Pérez", cliente.getPrimerApellido());
        assertEquals("Bogotá", cliente.getCiudadResidencia());
    }
    
    @Test
    void testConsultarClienteNoExistente() {
        log.info("Ejecutando test: Cliente no existente");
        Cliente cliente = clienteService.consultarCliente("C", "99999999");
        
        assertNull(cliente);
    }
    
    @Test
    void testConsultarClienteTipoInvalido() {
        log.info("Ejecutando test: Tipo de documento inválido");
        Cliente cliente = clienteService.consultarCliente("X", "23445322");
        
        assertNull(cliente);
    }
    
    @Test
    void testConsultarClientePasaporte() {
        log.info("Ejecutando test: Cliente con pasaporte");
        Cliente cliente = clienteService.consultarCliente("P", "AB123456");
        
        assertNull(cliente);
    }
}