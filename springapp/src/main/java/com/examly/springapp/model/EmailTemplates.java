package com.examly.springapp.model;
import org.springframework.stereotype.Component;

@Component
public class EmailTemplates {

    // Common appointment details block
    public static String getDetails(Appointment appointment) {
        return String.format("""
            
                📅 Appointment Date     : %s
                🛠️ Service Name         : %s
                💰 Service Price        : Rs. %s
                📍 Location             : %s

            """,
            appointment.getAppointmentDate(),
            appointment.getService().getServiceName(),
            appointment.getService().getServicePrice(),
            appointment.getLocation()
        );
    }

    public String getPendingMessage(Appointment appointment) {
        return """
            Your booking has been allocated! Please wait until our team gives the approval!!

            Your details are:
            """ + getDetails(appointment) + """

            Regards,
            Autocare Services
            """;
    }

    public String getApprovedMessage(Appointment appointment) {
        return """
            Your appointment has been successfully booked! Here are the details of your service:

            """ + getDetails(appointment) + """

            We hope everything goes smoothly and meet your expectations. Your satisfaction means the world to us! 🌟

            If you have any feedback or need further assistance, our support team is just a message away.

            Thank you for choosing Autocare Services. Drive safe and see you again soon! 🚗✨

            Warm regards,  
            Autocare Services
            """;
    }

    public String getRejectedMessage(Appointment appointment) {
        return """
            We regret to inform you that your appointment has been rejected. Please find the details of your booking below:

            """ + getDetails(appointment) + """

            We apologize for any inconvenience caused. If you have any questions or need assistance with rescheduling, feel free to contact our support team.

            Regards 
            Autocare Services
            """;
    }

    public String getCancelledMessage(Appointment appointment) {
        return """
            We regret to inform you that your appointment has been cancelled. Please find the details of your booking below:

            """ + getDetails(appointment) + """

            We apologize for any inconvenience caused. If you have any questions or need assistance with rescheduling, feel free to contact our support team.

            Regards 
            Autocare Services
            """;
    }
    public String getCompletedMessage(Appointment appointment) {
        return """            
            🎉 Great News! Your appointment has been successfully completed. Here are the details of your service:

            """ + getDetails(appointment) + """

            We hope everything went smoothly and met your expectations. Your satisfaction means the world to us! 🌟

            If you have any feedback or need further assistance, our support team is just a message away.

            Thank you for choosing Autocare Services. Drive safe and see you again soon! 🚗✨

            Warm regards,  
            Autocare Services
            """;
    }
}




