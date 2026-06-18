package br.com.petfriends.petfriendstransporte.domain.valueobject;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnderecoEntrega {

    private String rua;
    private String cidade;
    private String cep;
}

