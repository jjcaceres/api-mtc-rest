package pe.edu.galaxy.training.api.mtc.rest.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TB_ROL")
public class RolEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqRol")
    @SequenceGenerator(sequenceName = "SEQ_ROL", allocationSize = 1, name = "seqRol")
    @Column(name = "ROL_ID")
    private Long rolId;

    @Column(name = "NOMBRE", nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(name = "DESCRIPCION", length = 200)
    private String descripcion;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado;
}
