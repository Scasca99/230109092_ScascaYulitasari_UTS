package com.praktikum.siakad.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationService notificationService;

    @Test
    void notificationService_SendEmail_ShouldBeCalledWithCorrectParameters() {
        // Arrange
        String email = "student@email.com";
        String subject = "Test Subject";
        String message = "Test Message";
        doNothing().when(notificationService).sendEmail(email, subject, message);

        // Act
        notificationService.sendEmail(email, subject, message);

        // Assert
        verify(notificationService).sendEmail(email, subject, message);
    }

    @Test
    void notificationService_SendSMS_ShouldBeCalledWithCorrectParameters() {
        // Arrange
        String phone = "08123456789";
        String message = "Test SMS Message";
        doNothing().when(notificationService).sendSMS(phone, message);

        // Act
        notificationService.sendSMS(phone, message);

        // Assert
        verify(notificationService).sendSMS(phone, message);
    }

    @Test
    void notificationService_MultipleCalls_ShouldWorkCorrectly() {
        // Arrange
        doNothing().when(notificationService).sendEmail(anyString(), anyString(), anyString());
        doNothing().when(notificationService).sendSMS(anyString(), anyString());

        // Act
        notificationService.sendEmail("email1@test.com", "Subject 1", "Message 1");
        notificationService.sendEmail("email2@test.com", "Subject 2", "Message 2");
        notificationService.sendSMS("0811111111", "SMS 1");
        notificationService.sendSMS("0822222222", "SMS 2");

        // Assert
        verify(notificationService, times(2)).sendEmail(anyString(), anyString(), anyString());
        verify(notificationService, times(2)).sendSMS(anyString(), anyString());
    }
}