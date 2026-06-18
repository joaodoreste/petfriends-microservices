package br.com.petfriends.petfriendstransporte.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public Queue entregasQueue() {
        return new Queue("pedidos.transporte");
    }
}