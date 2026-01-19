package gr.kostas.studyroomsnoc.core;

public interface EmailService {
    void send(String email,String subject,String content);
}
