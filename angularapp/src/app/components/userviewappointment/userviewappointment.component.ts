import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { Appointment } from 'src/app/models/appointment.model';
import { AppointmentService } from 'src/app/services/appointment.service';

@Component({
	selector: 'app-userviewappointment',
	templateUrl: './userviewappointment.component.html',
	styleUrls: ['./userviewappointment.component.css']
})
export class UserviewappointmentComponent implements OnInit {

	appointments: Appointment[] = [];
	filteredAppointments: Appointment[] = [];
	selectedStatus: string = "All";
	userId: number = +sessionStorage.getItem("userId");

	constructor(private service: AppointmentService) {
		this.ngOnInit();
	}

	ngOnInit(): void {
		this.service.getAllAppointments(this.userId).subscribe(
			(appointment) => {
				this.appointments = appointment;
			}
		)
	}

	filterAppointments() {
		if (!this.selectedStatus || this.selectedStatus == 'All') {
			return this.appointments;
		}
		return this.appointments.filter(
			(appointment) => appointment.status == (this.selectedStatus)
		);
	}
}
