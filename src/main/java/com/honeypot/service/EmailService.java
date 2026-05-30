package com.honeypot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendAlert(
    String attackType,
    String ip,
    String country,
    String city) {

        SimpleMailMessage message =
        new SimpleMailMessage();

        message.setTo("sanjayvk649@gmail.com");

        message.setSubject(
        "Cyber Attack Alert");

        message.setText(

        "Attack Type : " + attackType +
        "\nIP Address : " + ip +
        "\nCountry : " + country +
        "\nCity : " + city
        );

        mailSender.send(message);

        System.out.println(
        "Alert Email Sent");
    }
}
