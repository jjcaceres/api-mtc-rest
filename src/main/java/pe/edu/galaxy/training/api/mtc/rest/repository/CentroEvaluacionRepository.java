package pe.edu.galaxy.training.api.mtc.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.edu.galaxy.training.api.mtc.rest.entity.CentroEvaluacionEntity;

import java.util.List;
import java.util.Optional;

public interface CentroEvaluacionRepository extends JpaRepository<CentroEvaluacionEntity, Long> {

    @Query("SELECT c FROM CentroEvaluacionEntity c JOIN FETCH c.distrito d JOIN FETCH d.provincia p JOIN FETCH p.departamento JOIN FETCH c.estado ORDER BY c.nomCentro")
    List<CentroEvaluacionEntity> findAllConDetalle();

    @Query("SELECT c FROM CentroEvaluacionEntity c JOIN FETCH c.distrito d JOIN FETCH d.provincia p JOIN FETCH p.departamento JOIN FETCH c.estado WHERE c.ceId = :id")
    Optional<CentroEvaluacionEntity> findByIdConDetalle(Long id);
}
