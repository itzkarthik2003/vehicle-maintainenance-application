import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { User } from '../models/user.model';
import { apiUrl } from 'src/app.constant';

@Injectable({
	providedIn: 'root'
})
export class UserdetailsService {

	constructor(private client: HttpClient) { }

	getAllUsers(): Observable<any> {
		return this.client.get(`${apiUrl}/user`);
	}

	deleteUser(userId: number): Observable<any> {
		return this.client.delete(`${apiUrl}/${userId}`);
	}

	getUserByName(name: string): Observable<any> {
		return this.client.get(`${apiUrl}/name/${name}`);
	}

	updateUser(user: User): Observable<any> {
		return this.client.put(`${apiUrl}/user/view/profile`, user);
	}

	getUserById(userId: number): Observable<any> {
		return this.client.get(`${apiUrl}/user/${userId}`);
	}

	deactivateUser(userId: number): Observable<any> {
		return this.client.delete(`${apiUrl}/user/deactivate/${userId}`);
	}
}


