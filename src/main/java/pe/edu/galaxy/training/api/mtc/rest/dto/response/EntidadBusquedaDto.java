package pe.edu.galaxy.training.api.mtc.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntidadBusquedaDto {
    private Long id;
    private String numCentro;
    private String nomCentro;
    private String direccion;
    private String telefono;
    private String email;
    private String depNombre;
    private String provNombre;
    private String distNombre;
    private String estDescripcion;
}
