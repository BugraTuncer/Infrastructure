package com.carcatalog.notification.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public Queue carCreatedQueue() {
        return new Queue("car_created_queue", true);
    }
}
