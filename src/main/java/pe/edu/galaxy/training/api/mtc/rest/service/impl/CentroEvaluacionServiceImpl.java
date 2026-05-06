package pe.edu.galaxy.training.api.mtc.rest.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroEvaluacionPatchDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroEvaluacionRequestDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.CentroEvaluacionResponseDto;
import pe.edu.galaxy.training.api.mtc.rest.entity.CentroEvaluacionEntity;
import pe.edu.galaxy.training.api.mtc.rest.entity.DistritoEntity;
import pe.edu.galaxy.training.api.mtc.rest.entity.EstadoEntity;
import pe.edu.galaxy.training.api.mtc.rest.exceptions.NotFoundException;
import pe.edu.galaxy.training.api.mtc.rest.repository.CentroEvaluacionRepository;
import pe.edu.galaxy.training.api.mtc.rest.repository.DistritoRepository;
import pe.edu.galaxy.training.api.mtc.rest.repository.EstadoRepository;
import pe.edu.galaxy.training.api.mtc.rest.service.CentroEvaluacionService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class CentroEvaluacionServiceImpl implements CentroEvaluacionService {

    private final CentroEvaluacionRepository centroEvaluacionRepository;
    private final DistritoRepository distritoRepository;
    private final EstadoRepository estadoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CentroEvaluacionResponseDto> findAll() {
        return centroEvaluacionRepository.findAllConDetalle().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CentroEvaluacionResponseDto findById(Long id) {
        return centroEvaluacionRepository.findByIdConDetalle(id)
                .map(this::toDto)
                .orElseThrow(() -> new NotFoundException("Centro de evaluación no encontrado con id: " + id));
    }

    @Override
    public CentroEvaluacionResponseDto save(CentroEvaluacionRequestDto dto) {
        DistritoEntity distrito = distritoRepository.findById(dto.getDistCod())
                .orElseThrow(() -> new NotFoundException("Distrito no encontrado: " + dto.getDistCod()));
        EstadoEntity estado = estadoRepository.findById(dto.getEstCod())
                .orElseThrow(() -> new NotFoundException("Estado no encontrado: " + dto.getEstCod()));

        CentroEvaluacionEntity entity = new CentroEvaluacionEntity();
        entity.setNumCentro(dto.getNumCentro());
        entity.setNomCentro(dto.getNomCentro());
        entity.setDirLocal(dto.getDirLocal());
        entity.setTelefono(dto.getTelefono());
        entity.setEmail(dto.getEmail());
        entity.setDistrito(distrito);
        entity.setEstado(estado);

        return toDto(centroEvaluacionRepository.save(entity));
    }

    @Override
    public CentroEvaluacionResponseDto update(Long id, CentroEvaluacionRequestDto dto) {
        CentroEvaluacionEntity entity = centroEvaluacionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Centro de evaluación no encontrado con id: " + id));
        DistritoEntity distrito = distritoRepository.findById(dto.getDistCod())
                .orElseThrow(() -> new NotFoundException("Distrito no encontrado: " + dto.getDistCod()));
        EstadoEntity estado = estadoRepository.findById(dto.getEstCod())
                .orElseThrow(() -> new NotFoundException("Estado no encontrado: " + dto.getEstCod()));

        entity.setNumCentro(dto.getNumCentro());
        entity.setNomCentro(dto.getNomCentro());
        entity.setDirLocal(dto.getDirLocal());
        entity.setTelefono(dto.getTelefono());
        entity.setEmail(dto.getEmail());
        entity.setDistrito(distrito);
        entity.setEstado(estado);

        return toDto(centroEvaluacionRepository.save(entity));
    }

    @Override
    public CentroEvaluacionResponseDto patch(Long id, CentroEvaluacionPatchDto dto) {
        CentroEvaluacionEntity entity = centroEvaluacionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Centro de evaluación no encontrado con id: " + id));

        if (dto.getDirLocal() != null) entity.setDirLocal(dto.getDirLocal());
        if (dto.getTelefono() != null) entity.setTelefono(dto.getTelefono());
        if (dto.getEmail()    != null) entity.setEmail(dto.getEmail());
        if (dto.getEstCod()   != null) {
            EstadoEntity estado = estadoRepository.findById(dto.getEstCod())
                    .orElseThrow(() -> new NotFoundException("Estado no encontrado: " + dto.getEstCod()));
            entity.setEstado(estado);
        }
        return toDto(centroEvaluacionRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        CentroEvaluacionEntity entity = centroEvaluacionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Centro de evaluación no encontrado con id: " + id));
        entity.setActivo(false);
        centroEvaluacionRepository.save(entity);
    }

    private CentroEvaluacionResponseDto toDto(CentroEvaluacionEntity e) {
        CentroEvaluacionResponseDto dto = new CentroEvaluacionResponseDto();
        dto.setCeId(e.getCeId());
        dto.setNumCentro(e.getNumCentro());
        dto.setNomCentro(e.getNomCentro());
        dto.setDirLocal(e.getDirLocal());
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
