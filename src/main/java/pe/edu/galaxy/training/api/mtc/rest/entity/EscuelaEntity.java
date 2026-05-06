package pe.edu.galaxy.training.api.mtc.rest.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@NamedStoredProcedureQuery(
    name = "USP_BUSCAR_ENTIDADES",
    procedureName = "USP_BUSCAR_ENTIDADES",
    parameters = {
        @StoredProcedureParameter(mode = ParameterMode.IN,         name = "p_tipo_entidad", type = String.class),
        @StoredProcedureParameter(mode = ParameterMode.IN,         name = "p_dep_cod",      type = String.class),
        @StoredProcedureParameter(mode = ParameterMode.IN,         name = "p_prov_cod",     type = String.class),
        @StoredProcedureParameter(mode = ParameterMode.IN,         name = "p_dist_cod",     type = String.class),
        @StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "p_cursor",       type = void.class)
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Entity
@Table(name = "TB_ESCUELA")
public class EscuelaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqEscuela")
    @SequenceGenerator(sequenceName = "SEQ_ESCUELA", allocationSize = 1, name = "seqEscuela")
    @Column(name = "ESC_ID")
    private Long escId;

    @Column(name = "NUM_CENTRO", nullable = false, length = 11)
    private String numCentro;

    @Column(name = "NOM_CENTRO", nullable = false, length = 300)
    private String nomCentro;

    @Column(name = "DIR_DOMICILIO", length = 400)
    private String dirDomicilio;

    @Column(name = "TELEFONO", length = 20)
    private String telefono;

    @Column(name = "EMAIL", length = 100)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DIST_COD", nullable = false)
    private DistritoEntity distrito;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EST_COD", nullable = false)
    private EstadoEntity estado;

    @Column(name = "ACTIVO", nullable = false)
    private boolean activo = true;

    @CreatedDate
    @Column(name = "FEC_CREACION")
    private LocalDate fecCreacion;

    @CreatedBy
    @Column(name = "USR_CREACION", length = 50)
    private String usrCreacion;

    @LastModifiedDate
    @Column(name = "FEC_MODIFICACION")
    private LocalDate fecModificacion;

    @LastModifiedBy
    @Column(name = "USR_MODIFICACION", length = 50)
    private String usrModificacion;
}
