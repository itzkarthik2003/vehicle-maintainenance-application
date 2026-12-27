import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Appointment } from '../models/appointment.model';
import { apiUrl } from 'src/app.constant';

@Injectable({
	providedIn: 'root'
})
export class AppointmentService {

	constructor(private client: HttpClient) { }

	getAllAppointments(userId: number): Observable<any> {
		return this.client.get(`${apiUrl}/appointment/${userId}`);
	}

	addAppointment(appointment: Appointment): Observable<any> {
		return this.client.post(`${apiUrl}/appointment`, appointment);
	}

	listAllAppointments(): Observable<any> {
		return this.client.get(`${apiUrl}/appointment`);
	}

	deleteAppointment(id: number): Observable<any> {
		return this.client.delete(`${apiUrl}/appointment/${id}`);
	}

	updateAppointment(id: number, appointment: Appointment): Observable<any> {
		return this.client.put(`${apiUrl}/appointment/${id}`, appointment);
	}
}
