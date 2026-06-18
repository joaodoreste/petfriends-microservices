package br.com.petfriends.petfriendstransporte.dto;

import lombok.Data;

@Data
public class PedidoEntregaEvent {

    private Long pedidoId;
    private String cliente;
    private String rua;
    private String cidade;
    private String cep;
}