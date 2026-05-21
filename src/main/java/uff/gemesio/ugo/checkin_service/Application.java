package uff.gemesio.ugo.checkin_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import uff.gemesio.ugo.checkin_service.config.KafkaTopicProperties;

@EnableConfigurationProperties(KafkaTopicProperties.class)
@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
