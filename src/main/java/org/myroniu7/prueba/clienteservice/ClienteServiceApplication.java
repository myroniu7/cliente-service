package org.myroniu7.prueba.clienteservice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class ClienteServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(ClienteServiceApplication.class, args);
        log.info("Cliente Service iniciado correctamente en puerto 8090");
    }
}