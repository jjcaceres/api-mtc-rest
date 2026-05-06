package pe.edu.galaxy.training.api.mtc.rest.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TB_ESTADO")
public class EstadoEntity {

    @Id
    @Column(name = "EST_COD", length = 2)
    private String estCod;

    @Column(name = "DESCRIPCION", nullable = false, length = 30, unique = true)
    private String descripcion;
}
