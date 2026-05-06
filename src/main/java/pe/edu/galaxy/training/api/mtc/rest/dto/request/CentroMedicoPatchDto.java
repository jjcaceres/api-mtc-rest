package pe.edu.galaxy.training.api.mtc.rest.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CentroMedicoPatchDto {

    @Size(max = 400, message = "dirDomicilio máximo 400 caracteres")
    private String dirDomicilio;

    @Size(max = 20, message = "telefono máximo 20 caracteres")
    private String telefono;

    @Email(message = "email no tiene formato válido")
    @Size(max = 100, message = "email máximo 100 caracteres")
    private String email;

    @Size(max = 2, message = "estCod máximo 2 caracteres")
    private String estCod;
}
