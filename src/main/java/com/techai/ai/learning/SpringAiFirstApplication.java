package com.techai.ai.learning;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class SpringAiFirstApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAiFirstApplication.class, args);
	}

    @PostConstruct
    void checkKey() {
        log.info("OPENAI KEY PRESENT = {}",
                (System.getenv("MY_OPENAI_API_KEY") != null));
        log.info("Key Value: {}", System.getenv("MY_OPENAI_API_KEY"));
    }


}
