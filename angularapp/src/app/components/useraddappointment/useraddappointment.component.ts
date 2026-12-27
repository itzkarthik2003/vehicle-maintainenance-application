import { Component, OnInit } from '@angular/core';
import { Appointment } from 'src/app/models/appointment.model';
import { VehicleMaintenance } from 'src/app/models/vehicle-maintenance.model';
import { AppointmentService } from 'src/app/services/appointment.service';
import { VehicleService } from 'src/app/services/vehicle.service';
import * as bootstrap from 'bootstrap';

@Component({
	selector: 'app-useraddappointment',
	templateUrl: './useraddappointment.component.html',
	styleUrls: ['./useraddappointment.component.css']
})
export class UseraddappointmentComponent implements OnInit {

	services: VehicleMaintenance[] = [];
	appointments: Appointment[] = [{ appointmentDate: '', location: '' }];
	userId: number = +sessionStorage.getItem("userId");
	today: string;
	maxDate: string;

	searchTerm: string = '';
	sortOption: string = '';

	currentPage: number = 1;
	itemsPerPage: number = 3;

	constructor(private service: VehicleService, private appService: AppointmentService) { }

	ngOnInit(): void {
		const now = new Date();
		this.today = now.toISOString().split('T')[0];

		const max = new Date();
		max.setDate(max.getDate() + 30);
		this.maxDate = max.toISOString().split('T')[0];

		this.service.getAllServices().subscribe((serviceList) => {
			this.services = serviceList;
			this.appointments = this.services.map(() => ({ appointmentDate: '', location: '' }));
		});
	}

	get filteredServices(): VehicleMaintenance[] {
		let filtered = this.services.filter(service =>
			service.serviceName.toLowerCase().includes(this.searchTerm.toLowerCase()) ||
			service.typeOfVehicle.toLowerCase().includes(this.searchTerm.toLowerCase())
		);

		switch (this.sortOption) {
			case 'priceAsc':
				filtered.sort((a, b) => a.servicePrice - b.servicePrice);
				break;
			case 'priceDesc':
				filtered.sort((a, b) => b.servicePrice - a.servicePrice);
				break;
			case 'nameAsc':
				filtered.sort((a, b) => a.serviceName.localeCompare(b.serviceName));
				break;
			case 'nameDesc':
				filtered.sort((a, b) => b.serviceName.localeCompare(a.serviceName));
				break;
		}

		return filtered;
	}

	get paginatedServices(): VehicleMaintenance[] {
		const startIndex = (this.currentPage - 1) * this.itemsPerPage;
		return this.filteredServices.slice(startIndex, startIndex + this.itemsPerPage);
	}

	get paginatedAppointments(): Appointment[] {
		const startIndex = (this.currentPage - 1) * this.itemsPerPage;
		return this.appointments.slice(startIndex, startIndex + this.itemsPerPage);
	}

	get totalPages(): number {
		return Math.ceil(this.filteredServices.length / this.itemsPerPage);
	}

	changePage(page: number): void {
		this.currentPage = page;
	}

	addAppointment(appointment: Appointment, service: VehicleMaintenance): void {
		if (appointment) {
			appointment.status = 'Pending';
			appointment.service = { serviceId: service.id };
			appointment.user = { userId: this.userId };

			this.appService.addAppointment(appointment).subscribe(
				() => {
					const modalElement = document.getElementById('successModal');
					if (modalElement) {
						const modal = new bootstrap.Modal(modalElement);
						modal.show();
					}
				},
				(error) => {
					console.error('Error submitting appointment:', error);
				}
			);
		}
	}
}