package com.umang.emailservice080526;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class EmailService080526Application {

    public static void main(String[] args) {
        SpringApplication.run(EmailService080526Application.class, args);
    }

}
