package pe.edu.galaxy.training.api.mtc.rest.service.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.EntidadBusquedaDto;
import pe.edu.galaxy.training.api.mtc.rest.service.BusquedaService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@Transactional(readOnly = true)
public class BusquedaServiceImpl implements BusquedaService {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<EntidadBusquedaDto> buscarEscuelas(String depCod, String provCod, String distCod) {
        return buscar("ESCUELA", depCod, provCod, distCod);
    }

    @Override
    public List<EntidadBusquedaDto> buscarCentrosMedicos(String depCod, String provCod, String distCod) {
        return buscar("CENTRO_MEDICO", depCod, provCod, distCod);
    }

    @Override
    public List<EntidadBusquedaDto> buscarCentrosEvaluacion(String depCod, String provCod, String distCod) {
        return buscar("CENTRO_EVAL", depCod, provCod, distCod);
    }

    @SuppressWarnings("unchecked")
    private List<EntidadBusquedaDto> buscar(String tipo, String depCod, String provCod, String distCod) {
        StoredProcedureQuery query = entityManager
                .createNamedStoredProcedureQuery("USP_BUSCAR_ENTIDADES");
        query.setParameter("p_tipo_entidad", tipo);
        query.setParameter("p_dep_cod", depCod);
        query.setParameter("p_prov_cod", provCod);
        query.setParameter("p_dist_cod", distCod);
        query.execute();
        return mapear((List<Object[]>) query.getResultList());
    }

    private List<EntidadBusquedaDto> mapear(List<Object[]> rows) {
        List<EntidadBusquedaDto> result = new ArrayList<>();
        for (Object[] row : rows) {
            EntidadBusquedaDto dto = new EntidadBusquedaDto();
            dto.setId(row[0] instanceof BigDecimal bd ? bd.longValue() : ((Number) row[0]).longValue());
            dto.setNumCentro((String) row[1]);
            dto.setNomCentro((String) row[2]);
            dto.setDireccion((String) row[3]);
            dto.setTelefono((String) row[4]);
            dto.setEmail((String) row[5]);
            dto.setDepNombre((String) row[6]);
            dto.setProvNombre((String) row[7]);
            dto.setDistNombre((String) row[8]);
            dto.setEstDescripcion((String) row[9]);
            result.add(dto);
        }
        return result;
    }
}
