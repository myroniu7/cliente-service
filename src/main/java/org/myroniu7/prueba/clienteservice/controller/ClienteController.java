package org.myroniu7.prueba.clienteservice.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.myroniu7.prueba.clienteservice.model.Cliente;
import org.myroniu7.prueba.clienteservice.model.DocumentoRequest;
import org.myroniu7.prueba.clienteservice.model.ErrorResponse;
import org.myroniu7.prueba.clienteservice.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "API para consulta de información de clientes")
public class ClienteController {
    
    @Autowired
    private ClienteService clienteService;
    
    @PostMapping("/consultar")
    @Operation(summary = "Consultar información básica de un cliente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Cliente encontrado", 
                    content = @Content(schema = @Schema(implementation = Cliente.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<?> consultarCliente(@Valid @RequestBody DocumentoRequest request) {
        try {
            log.debug("Iniciando consulta de cliente: {}", request);
            
            Cliente cliente = clienteService.consultarCliente(
                request.getTipoDocumento(), 
                request.getNumeroDocumento()
            );
            
            if (cliente != null) {
                log.info("Consulta exitosa para documento: {}", request.getNumeroDocumento());
                return ResponseEntity.ok(cliente);
            } else {
                log.warn("Cliente no encontrado: {} {}", request.getTipoDocumento(), request.getNumeroDocumento());
                ErrorResponse error = new ErrorResponse(404, "Not Found", 
                    "Cliente no encontrado con los datos proporcionados", "/api/clientes/consultar");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            
        } catch (Exception e) {
            log.error("Error interno al consultar cliente: {}", e.getMessage(), e);
            ErrorResponse error = new ErrorResponse(500, "Internal Server Error", 
                "Error interno del servidor", "/api/clientes/consultar");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
    
    // Manejo de excepciones de validación
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        
        String errorMessage = "Datos de entrada inválidos: " + errors.toString();
        log.warn(errorMessage);
        
        ErrorResponse error = new ErrorResponse(400, "Bad Request", errorMessage, "/api/clientes/consultar");
        return ResponseEntity.badRequest().body(error);
    }
}