package br.com.petfriends.petfriendsalmoxarifado.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public Queue pedidosQueue() {
        return new Queue("pedidos.almoxarifado");
    }
}

