package pe.edu.galaxy.training.api.mtc.rest.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.galaxy.training.api.mtc.rest.entity.EscuelaEntity;

import java.util.List;
import java.util.Optional;

public interface EscuelaRepository extends JpaRepository<EscuelaEntity, Long> {

    @Query("SELECT e FROM EscuelaEntity e JOIN FETCH e.distrito d JOIN FETCH d.provincia p JOIN FETCH p.departamento JOIN FETCH e.estado WHERE e.activo = true ORDER BY e.nomCentro")
    List<EscuelaEntity> findAllConDetalle();

    @Query("SELECT e FROM EscuelaEntity e JOIN FETCH e.distrito d JOIN FETCH d.provincia p JOIN FETCH p.departamento JOIN FETCH e.estado WHERE e.escId = :id")
    Optional<EscuelaEntity> findByIdConDetalle(Long id);

    @Query("SELECT e FROM EscuelaEntity e")
    Page<EscuelaEntity> findAllPaginado(Pageable pageable);


}
