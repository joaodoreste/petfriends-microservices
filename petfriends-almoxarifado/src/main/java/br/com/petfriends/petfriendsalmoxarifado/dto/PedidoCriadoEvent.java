package br.com.petfriends.petfriendsalmoxarifado.dto;

import lombok.Data;

@Data
public class PedidoCriadoEvent {

    private Long pedidoId;
    private String produto;
    private Integer quantidade;
    private Long clienteId;
}