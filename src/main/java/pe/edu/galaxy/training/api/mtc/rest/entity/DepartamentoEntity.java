package pe.edu.galaxy.training.api.mtc.rest.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TB_DEPARTAMENTO")
public class DepartamentoEntity {

    @Id
    @Column(name = "DEP_COD", length = 2)
    private String depCod;

    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombre;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado;
}
