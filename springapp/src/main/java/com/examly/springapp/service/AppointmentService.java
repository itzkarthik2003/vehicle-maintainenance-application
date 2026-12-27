package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;
import com.examly.springapp.model.Appointment;

public interface AppointmentService {

	Appointment addAppointment(Appointment appointment); // to add appointment

	boolean deleteAppointment(long appointmentId); // to delete appointment by appointment ID

	Optional<Appointment> getAppointmentById(long appointmentId); // to fetch appointment by appointment ID

	List<Appointment> getAllAppointments(); // to fetch all appointments in the DB

	List<Appointment> getAppointmentsByUserId(long userId); // to get appointments for a particular user

	Appointment updateAppointment(long appointmentId, Appointment appointment); // to update appointment
}
