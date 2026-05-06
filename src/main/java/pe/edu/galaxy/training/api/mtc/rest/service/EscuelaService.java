package pe.edu.galaxy.training.api.mtc.rest.service;

import org.springframework.data.domain.Page;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.EscuelaPatchDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.EscuelaRequestDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.EscuelaResponseDto;

import java.util.List;

public interface EscuelaService {

    List<EscuelaResponseDto> findAll();

    EscuelaResponseDto findById(Long id);

    EscuelaResponseDto save(EscuelaRequestDto dto);

    EscuelaResponseDto update(Long id, EscuelaRequestDto dto);

    EscuelaResponseDto patch(Long id, EscuelaPatchDto dto);

    void delete(Long id);

    Page<EscuelaResponseDto> findPaginado(int page, int size, String field, String order);
}
