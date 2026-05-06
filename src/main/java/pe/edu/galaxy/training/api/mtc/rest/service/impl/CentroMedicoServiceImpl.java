package pe.edu.galaxy.training.api.mtc.rest.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroMedicoPatchDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroMedicoRequestDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.CentroMedicoResponseDto;
import pe.edu.galaxy.training.api.mtc.rest.entity.CentroMedicoEntity;
import pe.edu.galaxy.training.api.mtc.rest.entity.DistritoEntity;
import pe.edu.galaxy.training.api.mtc.rest.entity.EstadoEntity;
import pe.edu.galaxy.training.api.mtc.rest.exceptions.NotFoundException;
import pe.edu.galaxy.training.api.mtc.rest.repository.CentroMedicoRepository;
import pe.edu.galaxy.training.api.mtc.rest.repository.DistritoRepository;
import pe.edu.galaxy.training.api.mtc.rest.repository.EstadoRepository;
import pe.edu.galaxy.training.api.mtc.rest.service.CentroMedicoService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class CentroMedicoServiceImpl implements CentroMedicoService {

    private final CentroMedicoRepository centroMedicoRepository;
    private final DistritoRepository distritoRepository;
    private final EstadoRepository estadoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CentroMedicoResponseDto> findAll() {
        return centroMedicoRepository.findAllConDetalle().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CentroMedicoResponseDto findById(Long id) {
        return centroMedicoRepository.findByIdConDetalle(id)
                .map(this::toDto)
                .orElseThrow(() -> new NotFoundException("Centro médico no encontrado con id: " + id));
    }

    @Override
    public CentroMedicoResponseDto save(CentroMedicoRequestDto dto) {
        DistritoEntity distrito = distritoRepository.findById(dto.getDistCod())
                .orElseThrow(() -> new NotFoundException("Distrito no encontrado: " + dto.getDistCod()));
        EstadoEntity estado = estadoRepository.findById(dto.getEstCod())
                .orElseThrow(() -> new NotFoundException("Estado no encontrado: " + dto.getEstCod()));

        CentroMedicoEntity entity = new CentroMedicoEntity();
        entity.setNumCentro(dto.getNumCentro());
        entity.setNomCentro(dto.getNomCentro());
        entity.setDirDomicilio(dto.getDirDomicilio());
        entity.setTelefono(dto.getTelefono());
        entity.setEmail(dto.getEmail());
        entity.setDistrito(distrito);
        entity.setEstado(estado);

        return toDto(centroMedicoRepository.save(entity));
    }

    @Override
    public CentroMedicoResponseDto update(Long id, CentroMedicoRequestDto dto) {
        CentroMedicoEntity entity = centroMedicoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Centro médico no encontrado con id: " + id));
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

        return toDto(centroMedicoRepository.save(entity));
    }

    @Override
    public CentroMedicoResponseDto patch(Long id, CentroMedicoPatchDto dto) {
        CentroMedicoEntity entity = centroMedicoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Centro médico no encontrado con id: " + id));

        if (dto.getDirDomicilio() != null) entity.setDirDomicilio(dto.getDirDomicilio());
        if (dto.getTelefono()    != null) entity.setTelefono(dto.getTelefono());
        if (dto.getEmail()       != null) entity.setEmail(dto.getEmail());
        if (dto.getEstCod()      != null) {
            EstadoEntity estado = estadoRepository.findById(dto.getEstCod())
                    .orElseThrow(() -> new NotFoundException("Estado no encontrado: " + dto.getEstCod()));
            entity.setEstado(estado);
        }
        return toDto(centroMedicoRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        CentroMedicoEntity entity = centroMedicoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Centro médico no encontrado con id: " + id));
        entity.setActivo(false);
        centroMedicoRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CentroMedicoResponseDto> findPaginado(int page, int size, String field, String order) {
        Sort sort = Sort.by(Sort.Direction.fromString(order), field);
        PageRequest pageable = PageRequest.of(page, size, sort);
        return centroMedicoRepository.findAllPaginado(pageable).map(this::toDto);
    }

    private CentroMedicoResponseDto toDto(CentroMedicoEntity e) {
        CentroMedicoResponseDto dto = new CentroMedicoResponseDto();
        dto.setCmId(e.getCmId());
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
