package pe.edu.galaxy.training.api.mtc.rest.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CentroEvaluacionRequestDto {

    @NotEmpty(message = "numCentro es obligatorio")
    @Size(max = 11, message = "numCentro máximo 11 caracteres")
    private String numCentro;

    @NotEmpty(message = "nomCentro es obligatorio")
    @Size(max = 300, message = "nomCentro máximo 300 caracteres")
    private String nomCentro;

    @Size(max = 400, message = "dirLocal máximo 400 caracteres")
    private String dirLocal;

    @Size(max = 20, message = "telefono máximo 20 caracteres")
    private String telefono;

    @Email(message = "email no tiene formato válido")
    @Size(max = 100, message = "email máximo 100 caracteres")
    private String email;

    @NotEmpty(message = "distCod es obligatorio")
    @Size(max = 6, message = "distCod máximo 6 caracteres")
    private String distCod;

    @NotEmpty(message = "estCod es obligatorio")
    @Size(max = 2, message = "estCod máximo 2 caracteres")
    private String estCod;
}
