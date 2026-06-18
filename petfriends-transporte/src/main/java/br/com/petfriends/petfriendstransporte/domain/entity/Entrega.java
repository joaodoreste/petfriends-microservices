package br.com.petfriends.petfriendstransporte.domain.entity;

import br.com.petfriends.petfriendstransporte.domain.valueobject.EnderecoEntrega;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "entregas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Entrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long pedidoId;

    private String status;

    @Embedded
    private EnderecoEntrega enderecoEntrega;
}

