package com.honeypot.controller;

import java.time.LocalDateTime;

import com.honeypot.utils.GeoLocationService;
import java.util.Map;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.honeypot.model.AttackLog;
import com.honeypot.repository.AttackLogRepository;
import com.honeypot.service.EmailService;

import jakarta.servlet.http.HttpServletRequest;


@Controller
public class LoginController {
	private static int loginAttempts = 0;

    int count = 0;
    @Autowired
    EmailService emailService;

    @Autowired
    AttackLogRepository repository;

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/logs")
    public String viewLogs(Model model) {

        List<AttackLog> logs = repository.findAll();

        model.addAttribute("logs", logs);

        return "logs";
    }

    @PostMapping("/login")
    public String login(HttpServletRequest request) {
    	loginAttempts++;

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        System.out.println("Username : " + username);
        System.out.println("Password : " + password);

        String attackType = "Normal Login";
        String ipAddress = request.getRemoteAddr();

        String deviceInfo = request.getHeader("User-Agent");
        String screenResolution =
        		request.getParameter("screenResolution");

        		String timezone =
        		request.getParameter("timezone");

        		String language =
        		request.getParameter("language");


        String loginTime = LocalDateTime.now().toString();
        Map<String, String> location =
        		GeoLocationService.getLocation(request.getRemoteAddr());

        		String country = location.get("country");
        		String city = location.get("city");

        // SQL Injection Detection
        if (username.contains("'") || password.contains("'")) {

            attackType = "SQL Injection";

            System.out.println("SQL Injection Attempt Detected");
        }

        // Weak Password Detection
        if (password.equals("123") || password.equals("admin")) {

            attackType = "Weak Password Attempt";

            System.out.println("Weak Password Attempt");
        }

        // Brute Force Detection
        count++;

        if (count >= 3) {

            attackType = "Brute Force Attack";

            System.out.println("Brute Force Attack Detected");
        }
        if(loginAttempts >= 3) {

            attackType = "Brute Force Attack";

            System.out.println(
            "Brute Force Attack Detected");
        }
        if(!attackType.equals("Normal Login")) {

            emailService.sendAlert(
            attackType,
            ipAddress,
            country,
            city);
        }
        AttackLog log = null;
		log.setIpAddress(ipAddress);

        // Create AttackLog Object
        AttackLog log1 = new AttackLog();

        log1.setUsername(username);
        log1.setPassword(password);
        log1.setAttackType(attackType);
        log1.setIpAddress(request.getRemoteAddr());
        log1.setDeviceInfo(deviceInfo);
        log1.setLoginTime(loginTime);

log1.setCountry(country);
log1.setCity(city);
log1.setScreenResolution(screenResolution);
log1.setTimezone(timezone);
log1.setLanguage(language);


        // Save to MongoDB
        repository.save(log1);
      

        System.out.println("Attack Log Saved in MongoDB");

        return "login";
    }

	public static int getLoginAttempts() {
		return loginAttempts;
	}

	public static void setLoginAttempts(int loginAttempts) {
		LoginController.loginAttempts = loginAttempts;
	}
}