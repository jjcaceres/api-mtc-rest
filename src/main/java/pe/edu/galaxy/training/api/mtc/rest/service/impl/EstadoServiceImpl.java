package pe.edu.galaxy.training.api.mtc.rest.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.EstadoResponseDto;
import pe.edu.galaxy.training.api.mtc.rest.exceptions.NotFoundException;
import pe.edu.galaxy.training.api.mtc.rest.repository.EstadoRepository;
import pe.edu.galaxy.training.api.mtc.rest.service.EstadoService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EstadoServiceImpl implements EstadoService {

    private final EstadoRepository estadoRepository;

    @Override
    public List<EstadoResponseDto> findAll() {
        return estadoRepository.findAll().stream()
                .map(e -> {
                    EstadoResponseDto dto = new EstadoResponseDto();
                    dto.setEstCod(e.getEstCod());
                    dto.setDescripcion(e.getDescripcion());
                    return dto;
                })
                .toList();
    }

    @Override
    public EstadoResponseDto findById(String estCod) {
        return estadoRepository.findById(estCod)
                .map(e -> {
                    EstadoResponseDto dto = new EstadoResponseDto();
                    dto.setEstCod(e.getEstCod());
                    dto.setDescripcion(e.getDescripcion());
                    return dto;
                })
                .orElseThrow(() -> new NotFoundException("Estado no encontrado: " + estCod));
    }
}
