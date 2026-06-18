package br.com.petfriends.petfriendsalmoxarifado.domain.valueobject;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Localizacao {

    private String corredor;
    private String prateleira;
    private String setor;
}