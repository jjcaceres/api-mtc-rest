package pe.edu.galaxy.training.api.mtc.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.edu.galaxy.training.api.mtc.rest.entity.DistritoEntity;

import java.util.List;

public interface DistritoRepository extends JpaRepository<DistritoEntity, String> {

    @Query("SELECT d FROM DistritoEntity d JOIN FETCH d.provincia p WHERE p.provCod = :provCod AND d.estado = '1' ORDER BY d.nombre")
    List<DistritoEntity> findByProvincia(String provCod);
}
