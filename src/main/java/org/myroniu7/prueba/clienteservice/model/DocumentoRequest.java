package org.myroniu7.prueba.clienteservice.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DocumentoRequest {
    
    @NotBlank(message = "El tipo de documento es obligatorio")
    @Pattern(regexp = "[CP]", message = "El tipo de documento debe ser 'C' (Cédula) o 'P' (Pasaporte)")
    private String tipoDocumento;
    
    @NotBlank(message = "El número de documento es obligatorio")
    private String numeroDocumento;
}