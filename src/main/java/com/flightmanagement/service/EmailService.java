package com.flightmanagement.service;

import com.flightmanagement.model.Booking;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    @Autowired(required = false)
    private JavaMailSender mailSender;

    @Value("${spring.mail.username:}")
    private String fromEmail;

    public void sendBookingConfirmation(Booking booking) {
        if (mailSender == null || fromEmail == null || fromEmail.isBlank() || fromEmail.contains("your-email")) {
            log.info("Email not configured — skipping confirmation email for booking #{}", booking.getId());
            return;
        }

        try {
            String toEmail = booking.getUser().getEmail();
            String passengerName = booking.getUser().getName();
            String flightNumber = booking.getFlight().getFlightNumber();
            String source = booking.getFlight().getSource();
            String destination = booking.getFlight().getDestination();
            String date = String.valueOf(booking.getFlight().getFlightDate());

            SimpleMailMessage message = new SimpleMailMessage();
            String senderEmail = fromEmail.endsWith("@smtp-brevo.com") ? "mehtanyvaan1307@gmail.com" : fromEmail;
            message.setFrom(senderEmail);
            message.setTo(toEmail);
            message.setSubject("AeroGlide Booking Confirmed — #" + booking.getId() + " (" + flightNumber + ")");
            message.setText(
                    "Hi " + passengerName + ",\n\n" +
                    "Your flight booking is CONFIRMED!\n\n" +
                    "Booking ID: #" + booking.getId() + "\n" +
                    "Flight: " + flightNumber + " (" + booking.getFlight().getFlightName() + ")\n" +
                    "Route: " + source + " -> " + destination + "\n" +
                    "Date: " + date + "\n" +
                    "Seats: " + booking.getSeatsBooked() + "\n" +
                    "Total Paid: INR " + booking.getTotalAmount() + "\n\n" +
                    "Thank you for flying with AeroGlide Airlines!"
            );

            mailSender.send(message);
            log.info("Booking confirmation email sent to {}", toEmail);
        } catch (Exception e) {
            log.warn("Failed to send confirmation email for booking #{}: {}", booking.getId(), e.getMessage());
        }
    }
}
