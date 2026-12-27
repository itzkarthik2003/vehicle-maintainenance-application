import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from 'src/app/services/auth.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

declare var bootstrap: any;

@Component({
	selector: 'app-login',
	templateUrl: './login.component.html',
	styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {

	form: FormGroup;

	constructor(private router: Router, private service: AuthService, private fb: FormBuilder) { }

	ngOnInit(): void {
		this.form = this.fb.group({
			password: ['', [Validators.required]],
			username: ['', [Validators.required]]
		});
	}

	login() {
		this.service.login(this.form.value).subscribe((result) => {
			const token = result.token;
			const role = result.role;
			if (token) {
				sessionStorage.setItem('token', token);
				sessionStorage.setItem('role', role);
				sessionStorage.setItem('userId', result.userId);
				sessionStorage.setItem('username', result.username);
				const modalElement = document.getElementById('loginSuccessModal');
				if (modalElement) {
					const modal = new bootstrap.Modal(modalElement);
					modal.show();
				}
			}
		},
			(error) => {
				const modalElement = document.getElementById('dangerModal');
				if (modalElement) {
					const modal = new bootstrap.Modal(modalElement);
					modal.show();
				}
			})
	}

	goToHome() {
		const modalElement = document.getElementById('loginSuccessModal');
		if (modalElement) {
			const modalInstance = bootstrap.Modal.getInstance(modalElement);
			modalInstance?.hide();
		}

		setTimeout(() => {
			this.router.navigate(['/home']);
		}, 300);
	}
}