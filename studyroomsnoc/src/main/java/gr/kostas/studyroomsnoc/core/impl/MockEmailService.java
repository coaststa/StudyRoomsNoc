package gr.kostas.studyroomsnoc.core.impl;

import gr.kostas.studyroomsnoc.core.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MockEmailService implements EmailService {
    private static final Logger LOGGER = LoggerFactory.getLogger(MockEmailService.class);
    @Override
    public void send(String email, String subject, String content) {
        LOGGER.info("Sending email to {} with content {}", email, content);
    }
}
