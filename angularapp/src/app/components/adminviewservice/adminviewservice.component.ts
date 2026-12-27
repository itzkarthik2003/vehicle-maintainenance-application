import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { VehicleMaintenance } from 'src/app/models/vehicle-maintenance.model';
import { VehicleService } from 'src/app/services/vehicle.service';

@Component({
	selector: 'app-adminviewservice',
	templateUrl: './adminviewservice.component.html',
	styleUrls: ['./adminviewservice.component.css']
})
export class AdminviewserviceComponent implements OnInit {

	services: VehicleMaintenance[] = []
	filteredServices: VehicleMaintenance[] = []
	searchTerm = "";

	isEditVisible: boolean = false
	showUpdateSuccess: boolean = false
	showDeleteSuccess: boolean = false
	showDeleteConfirm: boolean = false
	id: number
	serviceForm: FormGroup

	constructor(private service: VehicleService, private route: Router, private fb: FormBuilder) { }

	ngOnInit(): void {
		this.loadServices()
		this.serviceForm = this.fb.group(
			{
				serviceName: ['', Validators.required],
				servicePrice: ['', Validators.required],
				typeOfVehicle: ['', Validators.required]
			}
		)

	}

	loadServices() {
		this.searchTerm = ""
		this.service.getAllServices().subscribe(
			(data) => {
				this.services = data;
				this.filteredServices = data;
			}
		)
	}

	searchService() {
		if (this.searchTerm == "")
			this.filteredServices = this.services
		else
			this.filteredServices = this.services.filter(x => x.serviceName.toLowerCase().includes(this.searchTerm.toLowerCase()))
	}

	showAll() {
		this.searchTerm = "";
		this.searchService();
	}

	deleteService(serviceId: number) {
		this.service.deleteService(serviceId).subscribe(
			(data) => {
				this.loadServices()
			}
		)
	}

	closeModal() {
		this.isEditVisible = false
	}

	closeSuccess() {
		this.showUpdateSuccess = false
		this.showDeleteSuccess = false

	}

	editService(id: number) {
		this.isEditVisible = true
		this.id = id
		this.service.getServiceById(id).subscribe(
			(data) => {
				this.serviceForm.setValue({ serviceName: data.serviceName, servicePrice: data.servicePrice, typeOfVehicle: data.typeOfVehicle })
			}
		)
	}

	removeService(id: number) {
		this.id = id
		this.showDeleteConfirm = true
	}

	confirmDelete() {
		this.showDeleteConfirm = false
		this.showDeleteSuccess = true
		this.deleteService(this.id);
	}

	cancelDelete() {
		this.showDeleteConfirm = false
	}

	updateService() {

		let updatedService: VehicleMaintenance = this.serviceForm.value as VehicleMaintenance;
		updatedService.serviceId = this.id;
		updatedService.available = true
		this.service.updateService(updatedService.serviceId, updatedService).subscribe(
			(data) => {
				this.loadServices();
				this.isEditVisible = false
				this.showUpdateSuccess = true
			}
		);
	}
}