package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.examly.springapp.exceptions.AppointmentNotFoundException;
import com.examly.springapp.exceptions.ServiceNotFoundException;
import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.model.Appointment;
import com.examly.springapp.model.EmailSender;
import com.examly.springapp.model.EmailTemplates;
import com.examly.springapp.model.User;
import com.examly.springapp.model.VehicleMaintenance;
import com.examly.springapp.repository.AppointmentRepo;
import com.examly.springapp.repository.UserRepo;
import com.examly.springapp.repository.VehicleServiceRepo;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentServiceImpl.class);
    private final AppointmentRepo appointmentRepo;
    private final UserRepo userRepo;
    private final VehicleServiceRepo vehicleServiceRepo;
    private final MailService mailService;

    private final EmailTemplates templates;

    public AppointmentServiceImpl(AppointmentRepo appointmentRepo, UserRepo userRepo,
                                   VehicleServiceRepo vehicleServiceRepo, MailService mailService,EmailTemplates templates) {

        this.appointmentRepo = appointmentRepo;
        this.userRepo = userRepo;
        this.vehicleServiceRepo = vehicleServiceRepo;
        this.mailService = mailService;
        this.templates = templates;
    }

    public void sendEmail(String messageBlock,Appointment appointment)
    {
        User user = appointment.getUser();
        VehicleMaintenance service = appointment.getService();
        String email = user.getEmail();
        messageBlock = String.format(messageBlock, appointment.getAppointmentDate(),service.getServiceName(),service.getServicePrice(),appointment.getLocation());
        EmailSender senderObj = new EmailSender(email,"Regarding Booking Status",messageBlock);
        mailService.sendMessageToUser(senderObj);
    }

    public Appointment addAppointment(Appointment appointment) {

        logger.info("Attempting to add new appointment: {}", appointment);

        User appUser = appointment.getUser();

        if (appUser == null || !userRepo.existsById(appUser.getUserId())) {
            logger.error("User not found for appointment: {}", appointment);
            throw new UserNotFoundException("User attribute not found");
        }

        VehicleMaintenance appService = appointment.getService();

        if (appService == null || !vehicleServiceRepo.existsById(appService.getServiceId())) {
            logger.error("Service not found for appointment: {}", appointment);
            throw new ServiceNotFoundException("Service does not exist!!");
        }

        appUser = userRepo.findById(appUser.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found."));
        appService = vehicleServiceRepo.findById(appService.getServiceId())
                .orElseThrow(() -> new ServiceNotFoundException("Service does not exist!!"));

        appointment.setUser(appUser);
        appointment.setService(appService);

        String messageBlock = templates.getPendingMessage(appointment);
        sendEmail(messageBlock,appointment);

        logger.info("Saving appointment: {}", appointment);
        return appointmentRepo.save(appointment);
    }

    public boolean deleteAppointment(long appointmentId) {

        logger.info("Attempting to delete appointment with ID: {}", appointmentId);

        if (appointmentRepo.existsById(appointmentId)) {

            Appointment appointment = appointmentRepo.findById(appointmentId)
                                        .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found."));

            appointment.setStatus("Cancelled");
               String messageBlock = templates.getCancelledMessage(appointment);
                sendEmail(messageBlock,appointment);

                            
                appointmentRepo.save(appointment);

            logger.info("Appointment ID {} marked as cancelled", appointmentId);
            return true;
        } else {
            
            logger.warn("Appointment ID {} not found for deletion", appointmentId);
            return false;
        }
    }

    public Optional<Appointment> getAppointmentById(long appointmentId) {

        logger.info("Fetching appointment by ID: {}", appointmentId);
        return appointmentRepo.findById(appointmentId);
    }

    public List<Appointment> getAllAppointments() {

        logger.info("Fetching all appointments");
        return appointmentRepo.findAll();
    }

    public List<Appointment> getAppointmentsByUserId(long userId) {

        logger.info("Fetching appointments for user ID: {}", userId);
        return appointmentRepo.findByUser_UserId(userId);
    }

    @Override
    public Appointment updateAppointment(long appointmentId, Appointment appointment) {

        logger.info("Updating appointment with ID: {}", appointmentId);

        Appointment existingAppointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(
                        () -> new AppointmentNotFoundException("Appointment with ID " + appointmentId + " not found"));

        existingAppointment.setStatus(appointment.getStatus());
        String messageBlock = "";
        if(appointment.getStatus().equals("Approved"))
        {
            messageBlock = templates.getApprovedMessage(existingAppointment);
        }
        else if(appointment.getStatus().equals("Rejected"))
        {
            messageBlock = templates.getRejectedMessage(existingAppointment);
        }
        else if(appointment.getStatus().equals("Completed"))
        {
            messageBlock = templates.getCompletedMessage(existingAppointment);

        }
        sendEmail(messageBlock, existingAppointment);
        logger.info("Saving updated appointment: {}", appointment);
        appointmentRepo.save(existingAppointment);

        return appointment;
    }
}