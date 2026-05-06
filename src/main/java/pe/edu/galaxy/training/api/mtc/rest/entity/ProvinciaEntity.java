package pe.edu.galaxy.training.api.mtc.rest.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TB_PROVINCIA")
public class ProvinciaEntity {

    @Id
    @Column(name = "PROV_COD", length = 4)
    private String provCod;

    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DEP_COD", nullable = false)
    private DepartamentoEntity departamento;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado;
}
