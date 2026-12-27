package com.examly.springapp.controller;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.dto.VehicleMaintenanceDTO;
import com.examly.springapp.exceptions.ErrorResponse;
import com.examly.springapp.model.VehicleMaintenance;

import com.examly.springapp.service.VehicleServiceImpl;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/services")
public class VehicleServiceController {

    private final Logger logger = LoggerFactory.getLogger(VehicleServiceController.class);
    private final VehicleServiceImpl vehicleServiceImpl;

    public VehicleServiceController(VehicleServiceImpl vehicleServiceImpl) {
        this.vehicleServiceImpl = vehicleServiceImpl;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> addService(@Valid @RequestBody VehicleMaintenance vehicleMaintenance) {

        logger.info("Received request to add a new vehicle service");
        VehicleMaintenanceDTO result = vehicleServiceImpl.addService(vehicleMaintenance);

        if (result != null) {
            logger.info("Vehicle service added: {}", result);
            return ResponseEntity.status(201).body(result);
        } else {
            logger.info("Failed to add vehicle service");
            return ResponseEntity.status(400).body(new ErrorResponse("Service not added."));
        }
    }

    @GetMapping("/service")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<?> viewServiceByServiceName(@RequestParam String serviceName) {

        String decodedServiceName = URLDecoder.decode(serviceName, StandardCharsets.UTF_8);
        logger.info("Received request to retrieve service by name: {}", decodedServiceName);

        List<VehicleMaintenanceDTO> vehicleServiceList = vehicleServiceImpl.findServiceName(decodedServiceName);

        if (vehicleServiceList.isEmpty()) {
            logger.info("No services found with name: {}", decodedServiceName);
            return ResponseEntity.status(404)
                    .body(new ErrorResponse("No Service Found with The Given Name " + decodedServiceName));
        } else {
            logger.info("Found {} services for name: {}", vehicleServiceList.size(), decodedServiceName);
            return ResponseEntity.status(200).body(vehicleServiceList);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateServiceById(@Valid @PathVariable long id,
            @Valid @RequestBody VehicleMaintenance newVehicleMaintenance) {

        logger.info("Received request to update service with ID: {}", id);
        VehicleMaintenanceDTO result = vehicleServiceImpl.updateService(id, newVehicleMaintenance);

        if (result != null) {
            logger.info("Vehicle service updated: {}", result);
            return ResponseEntity.status(200).body(result);
        } else {
            logger.info("No service found with ID: {}", id);
            return ResponseEntity.status(404).body(new ErrorResponse("No Service Found With The Given ID " + id));
        }
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<?> viewAllServices() {

        logger.info("Received request to fetch all vehicle services");
        List<VehicleMaintenanceDTO> vehicleServiceList = vehicleServiceImpl.getAllServices();
        
        logger.info("Retrieved {} vehicle services", vehicleServiceList.size());
        return ResponseEntity.status(200).body(vehicleServiceList);
    }
    

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteServiceById(@PathVariable("id") long id) {

        logger.info("Received request to delete service with ID: {}", id);
        boolean result = vehicleServiceImpl.deleteService(id);

        if (result) {
            logger.info("Vehicle service deleted with ID: {}", id);
            return ResponseEntity.status(204).body(new ErrorResponse("Service deleted successfully."));
        } else {
            logger.info("No service found for deletion with ID: {}", id);
            return ResponseEntity.status(404).body(new ErrorResponse("No Service Found With The Given ID " + id));
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<?> getServiceById(@PathVariable("id") long id) {

        logger.info("Received request to fetch service with ID: {}", id);
        VehicleMaintenanceDTO result = vehicleServiceImpl.getServiceById(id);

        if (result != null) {
            logger.info("Vehicle service retrieved: {}", result);
            return ResponseEntity.status(200).body(result);
        } else {
            logger.info("No service found with ID: {}", id);
            return ResponseEntity.status(404).body(new ErrorResponse("No Service Found With The Given ID " + id));
        }
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/deactivate/{id}")
    public ResponseEntity<?> deActivateService(@PathVariable("id") long id) {

        logger.info("Received request to deActivate service with ID: {}", id);
        boolean result = vehicleServiceImpl.deActivateService(id);

        if (result) {
            logger.info("Vehicle service deActivate with ID: {}", id);
            return ResponseEntity.status(204).body(new ErrorResponse("Service deActivated successfully."));
        } else {
            logger.info("No service found for deActivate with ID: {}", id);
            return ResponseEntity.status(404).body(new ErrorResponse("No Service Found With The Given ID " + id));
        }
    }

}