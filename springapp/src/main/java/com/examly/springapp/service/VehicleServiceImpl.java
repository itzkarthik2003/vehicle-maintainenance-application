package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.examly.springapp.dto.VehicleMaintenanceDTO;
import com.examly.springapp.model.VehicleMaintenance;
import com.examly.springapp.repository.VehicleServiceRepo;

@Service
public class VehicleServiceImpl implements VehicleService {

    private static final Logger logger = LoggerFactory.getLogger(VehicleServiceImpl.class);
    private final VehicleServiceRepo vehicleServiceRepo;

    public VehicleServiceImpl(VehicleServiceRepo vehicleServiceRepo) {
        this.vehicleServiceRepo = vehicleServiceRepo;
    }

    @Override
    public VehicleMaintenanceDTO addService(VehicleMaintenance service) {

        logger.info("Adding new service: {}", service);

        VehicleMaintenance vehicleMaintenance = vehicleServiceRepo.save(service);

        logger.info("Service saved successfully with ID: {}", vehicleMaintenance.getServiceId());
        return new VehicleMaintenanceDTO(vehicleMaintenance.getServiceId(),
                vehicleMaintenance.getServiceName(),
                vehicleMaintenance.getServicePrice(),
                vehicleMaintenance.getTypeOfVehicle(),vehicleMaintenance.isAvailable());
    }

    @Override
    public VehicleMaintenanceDTO updateService(long serviceId, VehicleMaintenance service) {

        logger.info("Attempting to update service with ID: {}", serviceId);

        VehicleMaintenance oldService = vehicleServiceRepo.findById(serviceId).orElse(null);

        if (oldService != null) {
            service.setServiceId(serviceId);
            VehicleMaintenance vehicleMaintenance = vehicleServiceRepo.save(service);
            logger.info("Service updated successfully: {}", vehicleMaintenance);
            return new VehicleMaintenanceDTO(vehicleMaintenance.getServiceId(),
                    vehicleMaintenance.getServiceName(),
                    vehicleMaintenance.getServicePrice(),
                    vehicleMaintenance.getTypeOfVehicle(),vehicleMaintenance.isAvailable());
        } else {
            logger.warn("Service with ID {} not found for update", serviceId);
            return null;
        }
    }

    @Override
    public boolean deleteService(long serviceId) {

        logger.info("Attempting to delete service with ID: {}", serviceId);

        VehicleMaintenance selectedService = vehicleServiceRepo.findById(serviceId).orElse(null);

        if (selectedService != null) {
            vehicleServiceRepo.deleteById(serviceId);
            logger.info("Service with ID {} deleted successfully", serviceId);
            return true;
        } else {
            logger.warn("Service with ID {} not found for deletion", serviceId);
            return false;
        }
    }

    @Override
    public List<VehicleMaintenanceDTO> getAllServices() {

        logger.info("Fetching all services");
        List<VehicleMaintenance> list = vehicleServiceRepo.findByIsAvailable(true);
        List<VehicleMaintenanceDTO> newList = new ArrayList<>();

        for (VehicleMaintenance vehicleMaintenance : list) {
            newList.add(new VehicleMaintenanceDTO(vehicleMaintenance.getServiceId(),
                    vehicleMaintenance.getServiceName(),
                    vehicleMaintenance.getServicePrice(),
                    vehicleMaintenance.getTypeOfVehicle(),vehicleMaintenance.isAvailable()));
        }
        logger.info("Total services fetched: {}", newList.size());
        return newList;
    }

    @Override
    public VehicleMaintenanceDTO getServiceById(long serviceId) {

        logger.info("Fetching service by ID: {}", serviceId);

        VehicleMaintenance vehicleMaintenance = vehicleServiceRepo.findById(serviceId).orElse(null);

        if (vehicleMaintenance != null) {
            logger.info("Service found: {}", vehicleMaintenance);
            return new VehicleMaintenanceDTO(vehicleMaintenance.getServiceId(),
                    vehicleMaintenance.getServiceName(),
                    vehicleMaintenance.getServicePrice(),
                    vehicleMaintenance.getTypeOfVehicle(),vehicleMaintenance.isAvailable());
        } else {
            logger.warn("Service with ID {} not found", serviceId);
            return null;
        }
    }

    @Override
    public List<VehicleMaintenanceDTO> findServiceName(String serviceName) {

        logger.info("Searching services with name: {}", serviceName);

        List<VehicleMaintenance> list = vehicleServiceRepo.findAll();
        List<VehicleMaintenanceDTO> newList = new ArrayList<>();

        for (VehicleMaintenance vehicleMaintenance : list) {
            if (vehicleMaintenance.getServiceName().equalsIgnoreCase(serviceName)) {
                newList.add(new VehicleMaintenanceDTO(vehicleMaintenance.getServiceId(),
                        vehicleMaintenance.getServiceName(),
                        vehicleMaintenance.getServicePrice(),
                        vehicleMaintenance.getTypeOfVehicle(),vehicleMaintenance.isAvailable()));
            }
        }
        logger.info("Found {} services matching name '{}'", newList.size(), serviceName);
        return newList;
    }

    public boolean deActivateService(long id) {
        VehicleMaintenance service=vehicleServiceRepo.findById(id).orElse(null);
        if(service!=null)
        {
            service.setAvailable(!service.isAvailable());
            vehicleServiceRepo.save(service);
            return true;
        }
        return false;
    }
}