package com.email.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class MailSenderServiceImpl implements MailSenderService{

    JavaMailSender mailSender;

    public MailSenderServiceImpl(JavaMailSender mailSender){
        this.mailSender=mailSender;
    }

    @Override
    public void sendEmail(String to, String subject, String message) {
        SimpleMailMessage smm=new SimpleMailMessage();
        smm.setTo(to);
        smm.setSubject(subject);
        smm.setText(message);
//      smm.setFrom("tech.rohitkumarchouhan@gmail.com");

        mailSender.send(smm);
        System.out.println("Mail sent via : tech.rohitkumarchouhan@gmail.com");
    }

    @Override
    public void sendEmail(String[] to, String subject, String message) {

        SimpleMailMessage smm=new SimpleMailMessage();
        smm.setTo(to);
        smm.setSubject(subject);
        smm.setText(message);

        mailSender.send(smm);

    }

    @Override
    public void sendEmailWithHtml(String to, String subject, String htmlContent) {

        MimeMessage miMessage=mailSender.createMimeMessage();

        try {
            MimeMessageHelper helper=new MimeMessageHelper(miMessage, true, "UTF-8");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent,true);

             mailSender.send(miMessage);

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void sendEmailWithFile(String to, String subject, String message, File file) {

    }
}
