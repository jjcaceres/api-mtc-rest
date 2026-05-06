package pe.edu.galaxy.training.api.mtc.rest.service;

import pe.edu.galaxy.training.api.mtc.rest.dto.response.EntidadBusquedaDto;

import java.util.List;

public interface BusquedaService {

    List<EntidadBusquedaDto> buscarEscuelas(String depCod, String provCod, String distCod);

    List<EntidadBusquedaDto> buscarCentrosMedicos(String depCod, String provCod, String distCod);

    List<EntidadBusquedaDto> buscarCentrosEvaluacion(String depCod, String provCod, String distCod);
}
