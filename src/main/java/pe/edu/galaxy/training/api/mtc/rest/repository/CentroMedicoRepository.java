package pe.edu.galaxy.training.api.mtc.rest.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.edu.galaxy.training.api.mtc.rest.entity.CentroMedicoEntity;

import java.util.List;
import java.util.Optional;

public interface CentroMedicoRepository extends JpaRepository<CentroMedicoEntity, Long> {

    @Query("SELECT c FROM CentroMedicoEntity c JOIN FETCH c.distrito d JOIN FETCH d.provincia p JOIN FETCH p.departamento JOIN FETCH c.estado WHERE c.activo = true ORDER BY c.nomCentro")
    List<CentroMedicoEntity> findAllConDetalle();

    @Query("SELECT c FROM CentroMedicoEntity c JOIN FETCH c.distrito d JOIN FETCH d.provincia p JOIN FETCH p.departamento JOIN FETCH c.estado WHERE c.cmId = :id")
    Optional<CentroMedicoEntity> findByIdConDetalle(Long id);

    @Query("SELECT c FROM CentroMedicoEntity c")
    Page<CentroMedicoEntity> findAllPaginado(Pageable pageable);
}
