package pe.edu.galaxy.training.api.mtc.rest.service;

import org.springframework.data.domain.Page;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroMedicoPatchDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroMedicoRequestDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.CentroMedicoResponseDto;

import java.util.List;

public interface CentroMedicoService {

    List<CentroMedicoResponseDto> findAll();

    CentroMedicoResponseDto findById(Long id);

    CentroMedicoResponseDto save(CentroMedicoRequestDto dto);

    CentroMedicoResponseDto update(Long id, CentroMedicoRequestDto dto);

    CentroMedicoResponseDto patch(Long id, CentroMedicoPatchDto dto);

    void delete(Long id);

    Page<CentroMedicoResponseDto> findPaginado(int page, int size, String field, String order);
}
