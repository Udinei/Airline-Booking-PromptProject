package com.airlines.catalog.service;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.ses.SesClient;
import software.amazon.awssdk.services.ses.model.*;

@Service
public class EmailService {
    
    public void sendReservationEmail(String toEmail, String bookingReference, String flightDetails) {
        try {
            SesClient sesClient = SesClient.builder()
                    .region(Region.US_EAST_1)
                    .build();
            
            String subject = "Flight Reservation Confirmation - " + bookingReference;
            String body = "Your flight reservation has been confirmed.\n\n" +
                         "Booking Reference: " + bookingReference + "\n" +
                         "Flight Details: " + flightDetails + "\n\n" +
                         "Thank you for choosing our airline!";
            
            SendEmailRequest emailRequest = SendEmailRequest.builder()
                    .destination(Destination.builder().toAddresses(toEmail).build())
                    .message(Message.builder()
                            .subject(Content.builder().data(subject).build())
                            .body(Body.builder()
                                    .text(Content.builder().data(body).build())
                                    .build())
                            .build())
                    .source("noreply@yourdomain.com") // Precisa ser um email verificado no SES
                    .build();
            
            SendEmailResponse response = sesClient.sendEmail(emailRequest);
            System.out.println("Email sent successfully. MessageId: " + response.messageId());
            
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
            e.printStackTrace();
        }
    }
}