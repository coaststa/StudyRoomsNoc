package gr.kostas.studyroomsnoc.web.rest.model;

public record SendEmailRequest(
        String address,
        String subject,
        String text
) {
}
