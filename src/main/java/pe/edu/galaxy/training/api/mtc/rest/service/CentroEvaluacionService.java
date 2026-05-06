package pe.edu.galaxy.training.api.mtc.rest.service;

import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroEvaluacionPatchDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroEvaluacionRequestDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.CentroEvaluacionResponseDto;

import java.util.List;

public interface CentroEvaluacionService {

    List<CentroEvaluacionResponseDto> findAll();

    CentroEvaluacionResponseDto findById(Long id);

    CentroEvaluacionResponseDto save(CentroEvaluacionRequestDto dto);

    CentroEvaluacionResponseDto update(Long id, CentroEvaluacionRequestDto dto);

    CentroEvaluacionResponseDto patch(Long id, CentroEvaluacionPatchDto dto);

    void delete(Long id);
}
