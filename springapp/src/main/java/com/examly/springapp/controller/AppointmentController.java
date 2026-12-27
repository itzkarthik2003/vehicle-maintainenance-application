package com.examly.springapp.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.exceptions.ErrorResponse;
import com.examly.springapp.model.Appointment;
import com.examly.springapp.service.AppointmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {

	private static final Logger logger = LoggerFactory.getLogger(AppointmentController.class);
	private final AppointmentService appointmentService;

	public AppointmentController(AppointmentService appointmentService) {
		this.appointmentService = appointmentService;
	}

	@PostMapping
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<Appointment> addAppointment(@Valid @RequestBody Appointment appointment) {

		logger.info("Added Appointment");
		appointmentService.addAppointment(appointment);
		return ResponseEntity.status(201).body(appointment);
	}

	@GetMapping("/{userId}")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<List<Appointment>> getAppointmentByUserID(@PathVariable long userId) {

		List<Appointment> userAppointments = appointmentService.getAppointmentsByUserId(userId);
		logger.info("Getting user appointments");
		return ResponseEntity.status(200).body(userAppointments);
	}

	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<Appointment>> getAllAppointments() {

		logger.info("Called all appointments");
		List<Appointment> userAppointments = appointmentService.getAllAppointments();

		logger.info("Return list : {}", userAppointments);
		return ResponseEntity.status(200).body(userAppointments);
	}

	@PutMapping("/{appointmentId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Appointment> updateAppointment(@PathVariable Long appointmentId,
			@RequestBody Appointment appointment) {

		appointmentService.updateAppointment(appointmentId, appointment);
		logger.info("Appointment Updated");
		return ResponseEntity.status(200).body(appointment);
	}

	@DeleteMapping("/{appointmentId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ErrorResponse> deleteAppointment(@PathVariable long appointmentId) {

		boolean result = appointmentService.deleteAppointment(appointmentId);

		if (result) {
			logger.info("Booking Deleted Successfully");
			return ResponseEntity.status(204).body(new ErrorResponse("Booking Deleted Successfully"));
		} else {
			logger.info("Booking with the ID {} not found", appointmentId);
			return ResponseEntity.status(404)
					.body(new ErrorResponse("Booking with the ID " + appointmentId + " not found"));
		}
	}
}
