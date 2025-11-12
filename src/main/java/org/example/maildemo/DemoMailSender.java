package org.example.maildemo;

import jakarta.mail.internet.MimeMessage;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class DemoMailSender {
    @Autowired
    JavaMailSender mailSender;

    public void sendSimpleMail(final String to,
                               final String subject,
                               final String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);

        mailSender.send(message);
    }

    @SneakyThrows
    public void sendHtmlMail(final String to,
                             final String subject,
                             final String text,
                             final MultipartFile attachment) {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, true);
        messageHelper.setTo(to);
        messageHelper.setSubject(subject);
        messageHelper.setText(String.format("<h1>%s</h1>", text), true);
        var byteArrayResource = new ByteArrayResource(attachment.getBytes());
        messageHelper.addAttachment(attachment.getOriginalFilename(), byteArrayResource);
        mailSender.send(mimeMessage);
    }

    @SneakyThrows
    public void sendHtmlMailFromTemplate(final String to,
                                         final String subject,
                                         final MultipartFile template) {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, true);
        messageHelper.setTo(to);
        messageHelper.setSubject(subject);

        var text = new String(template.getBytes());
        messageHelper.setText(text, true);

        mailSender.send(mimeMessage);
    }
}
