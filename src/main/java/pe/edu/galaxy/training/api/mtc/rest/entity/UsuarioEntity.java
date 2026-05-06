package pe.edu.galaxy.training.api.mtc.rest.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TB_USUARIO")
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqUsuario")
    @SequenceGenerator(sequenceName = "SEQ_USUARIO", allocationSize = 1, name = "seqUsuario")
    @Column(name = "USR_ID")
    private Long usrId;

    @Column(name = "USERNAME", nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "PASSWORD_HASH", nullable = false, length = 256)
    private String passwordHash;

    @Column(name = "EMAIL", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "NOMBRE_COMPLETO", length = 200)
    private String nombreCompleto;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estado;

    @Column(name = "FEC_CREACION", nullable = false)
    private LocalDate fecCreacion;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "TB_USUARIO_ROL",
        joinColumns = @JoinColumn(name = "USR_ID"),
        inverseJoinColumns = @JoinColumn(name = "ROL_ID")
    )
    private List<RolEntity> roles;
}
