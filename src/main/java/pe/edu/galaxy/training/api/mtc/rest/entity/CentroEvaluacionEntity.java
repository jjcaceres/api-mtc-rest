package pe.edu.galaxy.training.api.mtc.rest.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Entity
@Table(name = "TB_CENTRO_EVALUACION")
public class CentroEvaluacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqCentroEvaluacion")
    @SequenceGenerator(sequenceName = "SEQ_CENTRO_EVALUACION", allocationSize = 1, name = "seqCentroEvaluacion")
    @Column(name = "CE_ID")
    private Long ceId;

    @Column(name = "NUM_CENTRO", nullable = false, length = 11)
    private String numCentro;

    @Column(name = "NOM_CENTRO", nullable = false, length = 300)
    private String nomCentro;

    @Column(name = "DIR_LOCAL", length = 400)
    private String dirLocal;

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
