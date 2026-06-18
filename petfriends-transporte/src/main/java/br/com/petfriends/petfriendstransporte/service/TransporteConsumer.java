package br.com.petfriends.petfriendstransporte.service;

import br.com.petfriends.petfriendstransporte.dto.PedidoEntregaEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class TransporteConsumer {

    @RabbitListener(queues = "pedidos.transporte")
    public void receberPedido(PedidoEntregaEvent evento) {

        System.out.println(
                "Entrega criada para pedido "
                        + evento.getPedidoId()
        );
    }
}