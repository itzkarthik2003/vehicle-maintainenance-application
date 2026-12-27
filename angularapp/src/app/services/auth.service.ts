import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { User } from '../models/user.model';
import { apiUrl } from 'src/app.constant';
import { Login } from '../models/login.model';
import { Router } from '@angular/router';
import { jwtDecode } from 'jwt-decode';

@Injectable({
	providedIn: 'root'
})
export class AuthService {

	constructor(private client: HttpClient, private router: Router) { }

	register(user: User): Observable<any> {
		return this.client.post(`${apiUrl}/register`, user);
	}

	login(login: Login): Observable<any> {
		return this.client.post(`${apiUrl}/login`, login);
	}

	getRole() {
		return sessionStorage.getItem('role');
	}

	getToken() {
		return sessionStorage.getItem('token');
	}

	logout() {
		sessionStorage.clear();
		this.router.navigate(['/login']);
	}

	isLoggedIn() {
		const token = sessionStorage.getItem('token');
		return !!token;
	}

	decodeToken(token: string): any {
		try {
			return jwtDecode(token);
		} catch (error) {
			console.error('Invalid token:', error);
			return null;
		}
	}
}