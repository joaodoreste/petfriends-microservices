package br.com.petfriends.petfriendsalmoxarifado.domain.entity;

import br.com.petfriends.petfriendsalmoxarifado.domain.valueobject.Localizacao;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "estoques")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String produto;

    private Integer quantidade;

    @Embedded
    private Localizacao localizacao;
}

