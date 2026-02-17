package com.carcatalog.backend.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // "car_created_queue" adında bir mesaj kuyruğu tanımlıyoruz
    @Bean
    public Queue carCreatedQueue() {
        return new Queue("car_created_queue", true);
    }
}