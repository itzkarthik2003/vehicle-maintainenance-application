import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from 'src/app/services/auth.service';

declare var bootstrap: any;

@Component({
	selector: 'app-adminnavbar',
	templateUrl: './adminnavbar.component.html',
	styleUrls: ['./adminnavbar.component.css']
})
export class AdminnavbarComponent implements OnInit {

	username = sessionStorage.getItem('username');
	role = sessionStorage.getItem('role');

	constructor(private router: Router, private authService: AuthService) { }

	ngOnInit(): void {
	}

	showLogoutModal() {
		const modalElement = document.getElementById('logoutModal');
		if (modalElement) {
			const modal = new bootstrap.Modal(modalElement);
			modal.show();
		}
	}

	confirmLogout() {
		this.authService.logout();

		const modalElement = document.getElementById('logoutModal');
		if (modalElement) {
			const modalInstance = bootstrap.Modal.getInstance(modalElement);
			modalInstance?.hide();
		}

		setTimeout(() => {
			this.router.navigate(['/login']);
		}, 300);
	}
}




