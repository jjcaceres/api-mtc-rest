package pe.edu.galaxy.training.api.mtc.rest.dto.response;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CentroEvaluacionResponseDto {
    private Long ceId;
    private String numCentro;
    private String nomCentro;
    private String dirLocal;
    private String telefono;
    private String email;
    private String distCod;
    private String distNombre;
    private String provCod;
    private String provNombre;
    private String depCod;
    private String depNombre;
    private String estCod;
    private String estDescripcion;
    private LocalDate fecCreacion;
    private String usrCreacion;
    private LocalDate fecModificacion;
    private String usrModificacion;
}
