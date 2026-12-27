package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.dto.VehicleMaintenanceDTO;
import com.examly.springapp.model.VehicleMaintenance;

public interface VehicleService {

	public VehicleMaintenanceDTO addService(VehicleMaintenance service);

	public VehicleMaintenanceDTO updateService(long serviceId, VehicleMaintenance service);

	public boolean deleteService(long serviceId);
	
	public boolean deActivateService(long serviceId);

	public List<VehicleMaintenanceDTO> getAllServices();

	public VehicleMaintenanceDTO getServiceById(long serviceId);

	public List<VehicleMaintenanceDTO> findServiceName(String serviceName);

}