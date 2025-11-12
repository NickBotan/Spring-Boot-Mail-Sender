package org.example.maildemo;

import jakarta.mail.MessagingException;
import org.example.maildemo.dto.EmailRequest;
import org.example.maildemo.dto.TemplateEmailRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;

@RestController
public class Controller {
    @Autowired
    DemoMailSender sender;

    @PostMapping("/send")
    public String send(@RequestBody EmailRequest request) {
        sender.sendSimpleMail(request.getReceiver(), request.getSubject(), request.getContent());
        return "Sent";
    }

    @PostMapping("/send/mime")
    public String sendMime(@RequestPart("request") EmailRequest request, @RequestPart("attachment") MultipartFile attachment) {
        sender.sendHtmlMail(request.getReceiver(), request.getSubject(), request.getContent(), attachment);
        return "Mime Sent";
    }

    @PostMapping("/send/template")
    public String sendTemplate(@RequestPart("request") TemplateEmailRequest request, @RequestPart("template") MultipartFile template) throws MessagingException, IOException {
        sender.sendHtmlMailFromTemplate(request.getReceiver(), request.getSubject(), template);
        return "Template Sent";
    }

}
