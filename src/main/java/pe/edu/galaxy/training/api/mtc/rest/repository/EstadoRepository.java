package pe.edu.galaxy.training.api.mtc.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.galaxy.training.api.mtc.rest.entity.EstadoEntity;

public interface EstadoRepository extends JpaRepository<EstadoEntity, String> {
}
