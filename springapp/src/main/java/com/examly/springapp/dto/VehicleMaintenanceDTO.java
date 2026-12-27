package com.examly.springapp.dto;

public class VehicleMaintenanceDTO {
    
    private Long id;
    private String serviceName;
    private String servicePrice;
    private String typeOfVehicle;
    private boolean isAvailable;
    

    public VehicleMaintenanceDTO() {
    }

    public VehicleMaintenanceDTO(Long id, String serviceName, String servicePrice, String typeOfVehicle,boolean isAvailable) {
        this.id = id;
        this.serviceName = serviceName;
        this.servicePrice = servicePrice;
        this.typeOfVehicle = typeOfVehicle;
        this.isAvailable=isAvailable;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
