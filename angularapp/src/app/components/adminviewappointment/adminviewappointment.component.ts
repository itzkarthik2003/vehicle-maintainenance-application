import { Component, OnInit } from '@angular/core';
import { Appointment } from 'src/app/models/appointment.model';
import { AppointmentService } from 'src/app/services/appointment.service';
import * as bootstrap from 'bootstrap';

@Component({
	selector: 'app-adminviewappointment',
	templateUrl: './adminviewappointment.component.html',
	styleUrls: ['./adminviewappointment.component.css']
})
export class AdminviewappointmentComponent implements OnInit {

	userAppointments: Appointment[] = [];
	selectedAppointmentId: number;

	constructor(private service: AppointmentService) {
		this.ngOnInit();
	}

	ngOnInit(): void {

		this.service.listAllAppointments().subscribe(
			(appointments) => {
				this.userAppointments = appointments.filter((appointment) => appointment.status !== 'Cancelled');
			}
		)
	}

	deleteAppointment(id: number) {
		this.selectedAppointmentId = id;
		const modalElement = document.getElementById('deleteConfirmModal');
		if (modalElement) {
			const modal = new bootstrap.Modal(modalElement);
			modal.show();
		}
	}

	onChange(appointment: Appointment) {
		this.service.updateAppointment(appointment.appointmentId, appointment).subscribe(
			() => {
				this.ngOnInit();
			}, (error) => {
				console.error(error);
			}
		)
	}

	confirmDelete(): void {
		if (this.selectedAppointmentId !== null) {
			this.service.deleteAppointment(this.selectedAppointmentId).subscribe(() => {
				this.ngOnInit();
			});
			this.selectedAppointmentId = null;
		}
	}

}