package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

@Entity
public class VehicleMaintenance {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long serviceId;

	@NotNull(message = "cannot be null")
	private String serviceName;

	@NotNull(message = "cannot be null")
	private String servicePrice;

	@NotNull(message = "cannot be null")
	private String typeOfVehicle;

	private boolean isAvailable;

	public VehicleMaintenance() {
	}

	public VehicleMaintenance(long serviceId,String serviceName,
			 String servicePrice,
			 String typeOfVehicle, boolean isAvailable) {
		this.serviceId = serviceId;
		this.serviceName = serviceName;
		this.servicePrice = servicePrice;
		this.typeOfVehicle = typeOfVehicle;
		this.isAvailable = isAvailable;
	}

	public long getServiceId() {
		return serviceId;
	}

	public void setServiceId(long serviceId) {
		this.serviceId = serviceId;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getServicePrice() {
		return servicePrice;
	}

	public void setServicePrice(String servicePrice) {
		this.servicePrice = servicePrice;
	}

	public String getTypeOfVehicle() {
		return typeOfVehicle;
	}

	public void setTypeOfVehicle(String typeOfVehicle) {
		this.typeOfVehicle = typeOfVehicle;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

}