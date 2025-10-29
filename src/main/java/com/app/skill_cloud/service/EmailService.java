package com.app.skill_cloud.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Autowired
    private JavaMailSender mailSender;

    public void sendTemporaryPasswordEmail(String toEmail, String name, String employeeId, String tempPassword) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setFrom(fromEmail);
            helper.setTo(toEmail);
            helper.setSubject("Your Employee Account Credentials");

            // HTML email content
            String htmlContent = "<!DOCTYPE html>"
                    + "<html>"
                    + "<head>"
                    + "<style>"
                    + "body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }"
                    + ".container { max-width: 600px; margin: 0 auto; padding: 20px; border: 1px solid #ddd; border-radius: 5px; }"
                    + ".header { background-color: #f8f9fa; padding: 15px; text-align: center; border-radius: 5px 5px 0 0; }"
                    + ".content { padding: 20px; }"
                    + ".credentials { background-color: #e9ecef; padding: 15px; border-radius: 5px; margin: 15px 0; }"
                    + ".warning { color: #dc3545; font-weight: bold; }"
                    + ".footer { margin-top: 20px; padding-top: 20px; border-top: 1px solid #ddd; font-size: 12px; color: #6c757d; }"
                    + "</style>"
                    + "</head>"
                    + "<body>"
                    + "<div class='container'>"
                    + "<div class='header'><h2>Welcome to Our Company</h2></div>"
                    + "<div class='content'>"
                    + "<p>Dear " + name + ",</p>"
                    + "<p>Your employee account has been successfully created. Here are your login credentials:</p>"
                    + "<div class='credentials'>"
                    + "<p><strong>Employee ID:</strong> " + employeeId + "</p>"
                    + "<p><strong>Temporary Password:</strong> " + tempPassword + "</p>"
                    + "</div>"
                    + "<p class='warning'>You must change your password on your first login for security reasons.</p>"
                    + "<p>To login, please visit: <a href=\"http://127.0.0.1:5500/html/login.html\">http://127.0.0.1:5500/html/login.html</a></p>"
                    + "</div>"
                    + "<div class='footer'>"
                    + "<p>This is an automated message. Please do not reply to this email.</p>"
                    + "<p>If you didn't request this account, please contact IT support immediately.</p>"
                    + "</div>"
                    + "</div>"
                    + "</body>"
                    + "</html>";

            helper.setText(htmlContent, true);
            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Failed to send email: " + e.getMessage());
        }
    }
}