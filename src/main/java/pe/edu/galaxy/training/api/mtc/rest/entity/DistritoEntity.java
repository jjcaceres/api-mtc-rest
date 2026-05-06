package pe.edu.galaxy.training.api.mtc.rest.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TB_DISTRITO")
public class DistritoEntity {

    @Id
    @Column(name = "DIST_COD", length = 6)
    private String distCod;

    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PROV_COD", nullable = false)
    private ProvinciaEntity provincia;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado;
}
