package com.carcatalog.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationListener {

    private static final Logger logger = LoggerFactory.getLogger(NotificationListener.class);

    // RabbitMQ'daki kuyruğu sürekli dinleyen sihirli anotasyon
    @RabbitListener(queues = "car_created_queue")
    public void handleCarCreatedEvent(String message) {
        logger.info("=========================================");
        logger.info("🔔 BİLDİRİM SERVİSİ MESAJI YAKALADI!");
        logger.info("Gelen Mesaj: {}", message);
        logger.info("Mail atma veya Push Notification işlemleri burada yapılıyor...");
        logger.info("=========================================");
    }
}