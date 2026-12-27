package com.examly.springapp.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Appointment {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long appointmentId;

	@NotBlank(message = "Location should not be empty!")
	private String location;

	@ManyToOne
	@JoinColumn(name = "serviceId")
	private VehicleMaintenance service;

	@NotNull
	private LocalDate appointmentDate;

	private String status;

	@ManyToOne
	@JoinColumn(name = "userId")
	private User user;

	public Appointment(long appointmentId, @NotBlank(message = "Location should not be empty!") String location,
			VehicleMaintenance service, @NotNull LocalDate appointmentDate, String status, User user) {
		this.appointmentId = appointmentId;
		this.location = location;
		this.service = service;
		this.appointmentDate = appointmentDate;
		this.status = status;
		this.user = user;
	}

	public Appointment() {
	}

	public long getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(long appointmentId) {
		this.appointmentId = appointmentId;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public VehicleMaintenance getService() {
		return service;
	}

	public void setService(VehicleMaintenance service) {
		this.service = service;
	}

	public LocalDate getAppointmentDate() {
		return appointmentDate;
	}

	public void setAppointmentDate(LocalDate appointmentDate) {
		this.appointmentDate = appointmentDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}
