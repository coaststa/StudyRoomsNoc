package gr.kostas.studyroomsnoc.web.rest;


import gr.kostas.studyroomsnoc.core.EmailService;
import gr.kostas.studyroomsnoc.core.impl.JMSEmailService;
import gr.kostas.studyroomsnoc.web.rest.model.SendEmailRequest;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value="/api/v1/email", produces = MediaType.APPLICATION_JSON_VALUE)
public class EmailResource {
    @Autowired
    private JMSEmailService emailService;
    private static final Logger LOGGER = LoggerFactory.getLogger(EmailResource.class);
    public EmailResource(JMSEmailService emailService) {
        if(emailService == null) throw new NullPointerException("emailService is null");
        this.emailService = emailService;
    }

    @PostMapping( consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> send(@RequestBody SendEmailRequest sendEmailRequest) {
        try{
            this.emailService.send(sendEmailRequest.address(),sendEmailRequest.subject(),sendEmailRequest.text());
            return ResponseEntity.ok("Email sent");
        }catch(Exception e){
            LOGGER.error("Failed to send email {}",sendEmailRequest,e);
            return ResponseEntity.status(500).body("Failed to send email");
        }
    }
}
