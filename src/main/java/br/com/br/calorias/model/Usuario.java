package br.com.br.calorias.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode  //Compara dois objetos do mesmo tipo
@Entity
@Table(name = "tb_usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuario_id")
    private Long usuarioId;

    private String nome;
    private String email;
    private String senha;

}
