import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { apiUrl } from '../../app.constant';
import { VehicleMaintenance } from '../models/vehicle-maintenance.model';

@Injectable({
	providedIn: 'root'
})
export class VehicleService {

	constructor(private client: HttpClient) { }
	
	getAllServices(): Observable<any> {
		return this.client.get(`${apiUrl}/services`);
	}

	addService(service: VehicleMaintenance): Observable<any> {
		return this.client.post(`${apiUrl}/services`, service)
	}

	updateService(serviceId: number, updatedService: VehicleMaintenance): Observable<any> {
		return this.client.put(`${apiUrl}/services/${serviceId}`, updatedService);
	}

	getServiceByName(serviceName: string): Observable<any> {
		return this.client.get(`${apiUrl}/services/name?serviceName=${serviceName}`)
	}

	deleteService(serviceId: number): Observable<any> {
		return this.client.delete(`${apiUrl}/services/deactivate/${serviceId}`);
	}

	getServiceById(serviceId: number): Observable<any> {
		return this.client.get(`${apiUrl}/services/${serviceId}`);
	}
}
