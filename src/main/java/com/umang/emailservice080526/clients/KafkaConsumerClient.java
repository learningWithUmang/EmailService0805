package com.umang.emailservice080526.clients;

import com.umang.emailservice080526.dtos.EmailDTO;
import com.umang.emailservice080526.utils.EmailUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import java.util.Properties;

@Component
public class KafkaConsumerClient {

    @Autowired
    private ObjectMapper objectMapper;


    @KafkaListener(topics = "USER_SIGNUP", groupId = "email-service-group")
    public void sendEmail(String message) {
        System.out.println("Received message from Kafka topic USER_SIGNUP: " + message);
         EmailDTO emailDTO = objectMapper.readValue(message, EmailDTO.class);


        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com"); //SMTP Host
        props.put("mail.smtp.port", "587"); //TLS Port
        props.put("mail.smtp.auth", "true"); //enable authentication
        props.put("mail.smtp.starttls.enable", "true"); //enable STARTTLS

        //create Authenticator object to pass in Session.getInstance argument
        Authenticator auth = new Authenticator() {
            //override the getPasswordAuthentication method
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(emailDTO.getFrom(), "password");
            }
        };
        Session session = Session.getInstance(props, auth);

        EmailUtil.sendEmail(session, emailDTO.getTo(), emailDTO.getSubject(),
                emailDTO.getBody());

    }
}


/*
email service there are 100 servers
 */