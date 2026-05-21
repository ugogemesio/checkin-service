package uff.gemesio.ugo.checkin_service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "spring.kafka.topic")
public record KafkaTopicProperties(
        String checkinCreated,
        String checkoutCreated,
        String occupancyUpdated) {
}