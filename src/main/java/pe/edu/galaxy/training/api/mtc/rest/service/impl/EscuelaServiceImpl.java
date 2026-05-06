package pe.edu.galaxy.training.api.mtc.rest.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.EscuelaPatchDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.EscuelaRequestDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.EscuelaResponseDto;
import pe.edu.galaxy.training.api.mtc.rest.entity.DistritoEntity;
import pe.edu.galaxy.training.api.mtc.rest.entity.EscuelaEntity;
import pe.edu.galaxy.training.api.mtc.rest.entity.EstadoEntity;
import pe.edu.galaxy.training.api.mtc.rest.exceptions.NotFoundException;
import pe.edu.galaxy.training.api.mtc.rest.repository.DistritoRepository;
import pe.edu.galaxy.training.api.mtc.rest.repository.EscuelaRepository;
import pe.edu.galaxy.training.api.mtc.rest.repository.EstadoRepository;
import pe.edu.galaxy.training.api.mtc.rest.service.EscuelaService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class EscuelaServiceImpl implements EscuelaService {

    private final EscuelaRepository escuelaRepository;
    private final DistritoRepository distritoRepository;
    private final EstadoRepository estadoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<EscuelaResponseDto> findAll() {
        return escuelaRepository.findAllConDetalle().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EscuelaResponseDto findById(Long id) {
        return escuelaRepository.findByIdConDetalle(id)
                .map(this::toDto)
                .orElseThrow(() -> new NotFoundException("Escuela no encontrada con id: " + id));
    }

    @Override
    public EscuelaResponseDto save(EscuelaRequestDto dto) {
        DistritoEntity distrito = distritoRepository.findById(dto.getDistCod())
                .orElseThrow(() -> new NotFoundException("Distrito no encontrado: " + dto.getDistCod()));
        EstadoEntity estado = estadoRepository.findById(dto.getEstCod())
                .orElseThrow(() -> new NotFoundException("Estado no encontrado: " + dto.getEstCod()));

        EscuelaEntity entity = new EscuelaEntity();
        entity.setNumCentro(dto.getNumCentro());
        entity.setNomCentro(dto.getNomCentro());
        entity.setDirDomicilio(dto.getDirDomicilio());
        entity.setTelefono(dto.getTelefono());
        entity.setEmail(dto.getEmail());
        entity.setDistrito(distrito);
        entity.setEstado(estado);

        EscuelaEntity saved = escuelaRepository.save(entity);
        return toDto(saved);
    }

    @Override
    public EscuelaResponseDto update(Long id, EscuelaRequestDto dto) {
        EscuelaEntity entity = escuelaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Escuela no encontrada con id: " + id));
        DistritoEntity distrito = distritoRepository.findById(dto.getDistCod())
                .orElseThrow(() -> new NotFoundException("Distrito no encontrado: " + dto.getDistCod()));
        EstadoEntity estado = estadoRepository.findById(dto.getEstCod())
                .orElseThrow(() -> new NotFoundException("Estado no encontrado: " + dto.getEstCod()));

        entity.setNumCentro(dto.getNumCentro());
        entity.setNomCentro(dto.getNomCentro());
        entity.setDirDomicilio(dto.getDirDomicilio());
        entity.setTelefono(dto.getTelefono());
        entity.setEmail(dto.getEmail());
        entity.setDistrito(distrito);
        entity.setEstado(estado);

        return toDto(escuelaRepository.save(entity));
    }

    @Override
    public EscuelaResponseDto patch(Long id, EscuelaPatchDto dto) {
        EscuelaEntity entity = escuelaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Escuela no encontrada con id: " + id));

        if (dto.getDirDomicilio() != null) entity.setDirDomicilio(dto.getDirDomicilio());
        if (dto.getTelefono()    != null) entity.setTelefono(dto.getTelefono());
        if (dto.getEmail()       != null) entity.setEmail(dto.getEmail());
        if (dto.getEstCod()      != null) {
            EstadoEntity estado = estadoRepository.findById(dto.getEstCod())
                    .orElseThrow(() -> new NotFoundException("Estado no encontrado: " + dto.getEstCod()));
            entity.setEstado(estado);
        }
        return toDto(escuelaRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        EscuelaEntity entity = escuelaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Escuela no encontrada con id: " + id));
        entity.setActivo(false);
        escuelaRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EscuelaResponseDto> findPaginado(int page, int size, String field, String order) {
        Sort sort = Sort.by(Sort.Direction.fromString(order), field);
        PageRequest pageable = PageRequest.of(page, size, sort);
        return escuelaRepository.findAllPaginado(pageable).map(this::toDto);
    }

    private EscuelaResponseDto toDto(EscuelaEntity e) {
        EscuelaResponseDto dto = new EscuelaResponseDto();
        dto.setEscId(e.getEscId());
        dto.setNumCentro(e.getNumCentro());
        dto.setNomCentro(e.getNomCentro());
        dto.setDirDomicilio(e.getDirDomicilio());
        dto.setTelefono(e.getTelefono());
        dto.setEmail(e.getEmail());
        dto.setFecCreacion(e.getFecCreacion());
        dto.setUsrCreacion(e.getUsrCreacion());
        dto.setFecModificacion(e.getFecModificacion());
        dto.setUsrModificacion(e.getUsrModificacion());
        if (e.getEstado() != null) {
            dto.setEstCod(e.getEstado().getEstCod());
            dto.setEstDescripcion(e.getEstado().getDescripcion());
        }
        if (e.getDistrito() != null) {
            dto.setDistCod(e.getDistrito().getDistCod());
            dto.setDistNombre(e.getDistrito().getNombre());
            if (e.getDistrito().getProvincia() != null) {
                dto.setProvCod(e.getDistrito().getProvincia().getProvCod());
                dto.setProvNombre(e.getDistrito().getProvincia().getNombre());
                if (e.getDistrito().getProvincia().getDepartamento() != null) {
                    dto.setDepCod(e.getDistrito().getProvincia().getDepartamento().getDepCod());
                    dto.setDepNombre(e.getDistrito().getProvincia().getDepartamento().getNombre());
                }
            }
        }
        return dto;
    }
}
