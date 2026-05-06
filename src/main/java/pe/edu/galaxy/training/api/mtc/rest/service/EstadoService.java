package pe.edu.galaxy.training.api.mtc.rest.service;

import pe.edu.galaxy.training.api.mtc.rest.dto.response.EstadoResponseDto;

import java.util.List;

public interface EstadoService {

    List<EstadoResponseDto> findAll();

    EstadoResponseDto findById(String estCod);
}
