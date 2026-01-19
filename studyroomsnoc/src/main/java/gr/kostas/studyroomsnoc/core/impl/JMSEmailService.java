package gr.kostas.studyroomsnoc.core.impl;

import gr.kostas.studyroomsnoc.core.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class JMSEmailService implements EmailService {
    @Autowired
    private JavaMailSender mailSender;

    private static final Logger LOGGER =  LoggerFactory.getLogger(JMSEmailService.class);
    @Override
    public void send(String email, String subject, String content) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("valogod391@gmail.com");
        message.setTo(email);
        message.setSubject(subject);
        message.setText(content);

        mailSender.send(message);


    }
}
