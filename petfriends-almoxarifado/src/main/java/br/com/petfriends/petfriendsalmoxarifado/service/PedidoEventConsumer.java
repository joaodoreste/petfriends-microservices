package br.com.petfriends.petfriendsalmoxarifado.service;

import br.com.petfriends.petfriendsalmoxarifado.dto.PedidoCriadoEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class PedidoEventConsumer {

    @RabbitListener(queues = "pedidos.almoxarifado")
    public void receberPedido(PedidoCriadoEvent evento) {

        System.out.println(
                "Pedido recebido para separação: "
                        + evento.getPedidoId()
        );
    }
}