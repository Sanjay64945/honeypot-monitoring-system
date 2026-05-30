package com.honeypot.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.honeypot.model.AttackLog;
import com.honeypot.repository.AttackLogRepository;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class AttackController {

    @Autowired
    AttackLogRepository repository;

    // Common method
    public void saveAttack(String url,
                           HttpServletRequest request) {

        AttackLog log = new AttackLog();

        log.setUsername("Unknown");
        log.setPassword("Unknown");

        log.setAttackType("Suspicious URL Access : " + url);

        log.setIpAddress(request.getRemoteAddr());

        log.setDeviceInfo(
                request.getHeader("User-Agent"));

        log.setLoginTime(
                LocalDateTime.now().toString());

        log.setCountry("India");
        log.setCity("Chennai");

        repository.save(log);

        System.out.println(
                "Suspicious URL Access Detected");
    }

    @GetMapping("/admin")
    public String admin(HttpServletRequest request) {

        saveAttack("/admin", request);

        return "login";
    }

    @GetMapping("/phpmyadmin")
    public String phpmyadmin(
            HttpServletRequest request) {

        saveAttack("/phpmyadmin", request);

        return "login";
    }

    @GetMapping("/config")
    public String config(
            HttpServletRequest request) {

        saveAttack("/config", request);

        return "login";
    }

    @GetMapping("/wp-admin")
    public String wpadmin(
            HttpServletRequest request) {

        saveAttack("/wp-admin", request);

        return "login";
    }
}