package com.guesthouse.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendBookingConfirmation(String toEmail, String guestName,
                                         String bookingId, String roomType,
                                         String fromDate, String toDate) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("demoo19070689477393@gmail.com");
            message.setTo(toEmail);
            message.setSubject("🏨 Guest House Booking Confirmation - " + bookingId);
            message.setText(
                "Dear " + guestName + ",\n\n" +
                "Your booking has been confirmed! Here are your details:\n\n" +
                "━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
                "  BOOKING ID   : " + bookingId + "\n" +
                "  ROOM TYPE    : " + roomType + "\n" +
                "  CHECK-IN     : " + fromDate + "\n" +
                "  CHECK-OUT    : " + toDate + "\n" +
                "━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n" +
                "Please keep your Booking ID safe for future reference.\n\n" +
                "For any queries please contact the Guest House Management.\n\n" +
                "Thank you,\n" +
                "Guest House Management System"
            );
            mailSender.send(message);
        } catch (Exception e) {
            System.out.println("Email sending failed: " + e.getMessage());
        }
    }
}