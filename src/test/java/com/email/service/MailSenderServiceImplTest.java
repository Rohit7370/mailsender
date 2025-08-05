package com.email.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class MailSenderServiceImplTest {

    @Autowired
    private MailSenderService mailSenderService;

    @Test
    void sendEmail() {
        mailSenderService.sendEmail("amansoni.in@gmail.com", "SpringBoot Mail Sender App", "This message is sent using Springboot Application");
        System.out.println("email sent successfully...!!");
    }

    @Test
    void SendEmail() {
        String[] to={"tech.rohitkumarchouhan@gmail.com","rohitkumardhn45@gmail.com","anamsoni.in@gmail.com"};
        mailSenderService.sendEmail(to,"Hello Welcome...!!","In this mail I am trying to send same email to multiple users at a time...!!");
        System.out.println("mail sent to multiple users...!!");
    }

    @Test
    void sendEmailWithHtml() {
        String html="" +
                "<h1 style='color : red; border : 2px solid blue;'>Wlcome to my HTML page...!!</h1>"+
                "";
        mailSenderService.sendEmailWithHtml("tech.rohitkumarchouhan@gmail.com","Sending HTML Content",html);

        System.out.println("html content sent...!!"+"<h1 style='color : red; border : 2px solid blue;'>Wlcome to my HTML page...!!</h1>");
    }
}