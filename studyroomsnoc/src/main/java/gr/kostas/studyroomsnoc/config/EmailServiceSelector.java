package gr.kostas.studyroomsnoc.config;

import gr.kostas.studyroomsnoc.core.EmailService;
import gr.kostas.studyroomsnoc.core.impl.JMSEmailService;
import gr.kostas.studyroomsnoc.core.impl.MockEmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.util.StringUtils;

public class EmailServiceSelector {
    private static final Logger LOGGER = LoggerFactory.getLogger(EmailServiceSelector.class);

    @Bean
    public EmailService emailService(final JMLProperties jmlProperties,
                                     final JMSEmailService jmsEmailService,
                                     final MockEmailService mockEmailService) {
        if (jmlProperties == null) throw new NullPointerException();
        if (jmsEmailService == null) throw new NullPointerException();
        if (mockEmailService == null) throw new NullPointerException();

        if (StringUtils.hasText(jmlProperties.getUsername()) && StringUtils.hasText(jmlProperties.getPassword())) {
            LOGGER.info("RouteeSmsService is the default implementation of SmsService");
            return jmsEmailService;
        } else {
            LOGGER.info("MockSmsService is the default implementation of SmsService");
            return mockEmailService;
        }
    }
}
